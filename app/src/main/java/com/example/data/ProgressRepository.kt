package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProgressRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Google से साइन इन आवश्यक है।")
    }

    fun observeProfile(userId: String): Flow<UserProfile?> = flow {
        require(userId.isNotBlank()) { "User ID must not be blank" }
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else {
                        null
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeQuizHistory(userId: String): Flow<List<QuizAttempt>> = flow {
        require(userId.isNotBlank()) { "User ID must not be blank" }
        val path = "users/$userId/quizHistory"
        emitAll(
            db.collection("users").document(userId).collection("quizHistory")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .limit(20)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        QuizAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeTutorMessages(userId: String): Flow<List<TutorMessage>> = flow {
        require(userId.isNotBlank()) { "User ID must not be blank" }
        val path = "users/$userId/tutorMessages"
        emitAll(
            db.collection("users").document(userId).collection("tutorMessages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .limit(60)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        TutorMessage::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, rawDisplayName: String?): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val docRef = db.collection("users").document(uid)
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = rawDisplayName?.trim()?.take(80)?.ifBlank { "Cyber Student" }
                    ?: "Cyber Student"
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "xp" to 0L,
                    "levelNumber" to 1L,
                    "streakDays" to 1L,
                    "completedLessonIds" to emptyList<String>(),
                    "completedLabIds" to emptyList<String>(),
                    "lastQuizScore" to 0L,
                    "lastQuizDate" to "",
                    "quizzesCompleted" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun completeLesson(
        userId: String,
        lessonId: String,
        xpReward: Int,
        currentProfile: UserProfile
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val alreadyDone = currentProfile.completedLessonIds.contains(lessonId)
            val updatedLessons = if (alreadyDone) {
                currentProfile.completedLessonIds
            } else {
                (currentProfile.completedLessonIds + lessonId).distinct().take(100)
            }
            val newXp = (currentProfile.xp + if (alreadyDone) 0L else xpReward.toLong())
                .coerceIn(0L, 1_000_000L)
            val newLevel = computeLevelFromXp(newXp).toLong()

            db.collection("users").document(uid).update(
                mapOf(
                    "xp" to newXp,
                    "levelNumber" to newLevel,
                    "completedLessonIds" to updatedLessons,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun completeLab(
        userId: String,
        labId: String,
        xpReward: Int,
        currentProfile: UserProfile
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val alreadyDone = currentProfile.completedLabIds.contains(labId)
            val updatedLabs = if (alreadyDone) {
                currentProfile.completedLabIds
            } else {
                (currentProfile.completedLabIds + labId).distinct().take(50)
            }
            val newXp = (currentProfile.xp + if (alreadyDone) 0L else xpReward.toLong())
                .coerceIn(0L, 1_000_000L)
            val newLevel = computeLevelFromXp(newXp).toLong()

            db.collection("users").document(uid).update(
                mapOf(
                    "xp" to newXp,
                    "levelNumber" to newLevel,
                    "completedLabIds" to updatedLabs,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordQuizResult(
        userId: String,
        topicTitle: String,
        levelNumber: Int,
        correctCount: Int,
        totalCount: Int,
        xpEarned: Int,
        currentProfile: UserProfile
    ): Result<Unit> {
        val attemptDocRef = db.collection("users").document(userId)
            .collection("quizHistory").document()
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val safeTotal = totalCount.coerceIn(1, 20)
            val safeCorrect = correctCount.coerceIn(0, safeTotal)
            val safeXp = xpEarned.coerceIn(0, 1000)
            val safeLevel = levelNumber.coerceIn(1, 7)
            val safeTitle = topicTitle.trim().take(120).ifBlank { "Daily Cyber Quiz" }

            val attemptPayload = mapOf(
                "userId" to uid,
                "topicTitle" to safeTitle,
                "levelNumber" to safeLevel.toLong(),
                "correctCount" to safeCorrect.toLong(),
                "totalCount" to safeTotal.toLong(),
                "xpEarned" to safeXp.toLong(),
                "createdAt" to FieldValue.serverTimestamp()
            )
            attemptDocRef.set(attemptPayload).await()

            val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
            val scorePercent = ((safeCorrect * 100) / safeTotal).coerceIn(0, 100)
            val newXp = (currentProfile.xp + safeXp.toLong()).coerceIn(0L, 1_000_000L)
            val newLevel = computeLevelFromXp(newXp).toLong()
            val newStreak = if (currentProfile.lastQuizDate != today) {
                (currentProfile.streakDays + 1L).coerceAtMost(3650L)
            } else {
                currentProfile.streakDays.coerceAtLeast(1L)
            }

            db.collection("users").document(uid).update(
                mapOf(
                    "xp" to newXp,
                    "levelNumber" to newLevel,
                    "streakDays" to newStreak,
                    "lastQuizScore" to scorePercent.toLong(),
                    "lastQuizDate" to today,
                    "quizzesCompleted" to (currentProfile.quizzesCompleted + 1L).coerceAtMost(10000L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, attemptDocRef.path)
            Result.failure(e)
        }
    }

    suspend fun saveTutorMessage(
        userId: String,
        role: String,
        content: String,
        lessonContext: String
    ): Result<Unit> {
        val docRef = db.collection("users").document(userId)
            .collection("tutorMessages").document()
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val safeRole = if (role == "model") "model" else "user"
            val safeContent = content.trim().take(12000).ifBlank { "..." }
            val safeContext = lessonContext.trim().take(120)

            val payload = mapOf(
                "userId" to uid,
                "role" to safeRole,
                "content" to safeContent,
                "lessonContext" to safeContext,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun clearTutorHistory(userId: String): Result<Unit> {
        val path = "users/$userId/tutorMessages"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val snap = db.collection("users").document(uid)
                .collection("tutorMessages").get().await()
            if (!snap.isEmpty) {
                val batch = db.batch()
                snap.documents.forEach { batch.delete(it.reference) }
                batch.commit().await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    companion object {
        fun computeLevelFromXp(xp: Long): Int = when {
            xp < 150 -> 1
            xp < 350 -> 2
            xp < 600 -> 3
            xp < 900 -> 4
            xp < 1250 -> 5
            xp < 1650 -> 6
            else -> 7
        }

        fun nextLevelXpThreshold(level: Int): Long = when (level) {
            1 -> 150L
            2 -> 350L
            3 -> 600L
            4 -> 900L
            5 -> 1250L
            6 -> 1650L
            else -> 2200L
        }
    }
}
