const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_01";
const BOB_UID = "bob_student_02";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write profiles, quizHistory, or tutorMessages", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("quizHistory").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("tutorMessages").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Hacker",
      xp: 0,
      levelNumber: 1,
      streakDays: 0,
      completedLessonIds: [],
      completedLabIds: [],
      lastQuizScore: 0,
      lastQuizDate: "",
      quizzesCompleted: 0,
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Authenticated owner can create and partially update UserProfile; rejects ghost fields & immutable tampering", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Aarav",
      xp: 0,
      levelNumber: 1,
      streakDays: 1,
      completedLessonIds: [],
      completedLabIds: [],
      lastQuizScore: 0,
      lastQuizDate: "",
      quizzesCompleted: 0,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update mirroring Kotlin ProgressRepository
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 50,
      completedLessonIds: ["L1_1"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field / Shadow update
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 100,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Cross-user isolation: Alice cannot read or modify Bob's profile, quizHistory, or tutorMessages", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const db = context.firestore();
    const ts = new Date(Date.now() - 10000);
    await db.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      xp: 120,
      levelNumber: 2,
      streakDays: 3,
      completedLessonIds: ["L1_1"],
      completedLabIds: ["lab_1"],
      lastQuizScore: 80,
      lastQuizDate: "2026-12-10",
      quizzesCompleted: 1,
      createdAt: ts,
      updatedAt: ts,
    });
    await db.collection("users").doc(BOB_UID).collection("quizHistory").doc("q1").set({
      userId: BOB_UID,
      topicTitle: "Computer Basics",
      levelNumber: 1,
      correctCount: 4,
      totalCount: 5,
      xpEarned: 80,
      createdAt: ts,
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).update({ xp: 999, updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("quizHistory").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("tutorMessages").get());
  await assertFails(aliceDb.collection("users").get());
});

test("Authenticated owner can create and list quizHistory and tutorMessages", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizHistory").doc("attempt_1").set({
      userId: ALICE_UID,
      topicTitle: "Computer Basics Lesson 1",
      levelNumber: 1,
      correctCount: 5,
      totalCount: 5,
      xpEarned: 50,
      createdAt: ts,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizHistory").get()
  );

  // Reject update on immutable quizHistory
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizHistory").doc("attempt_1").update({
      xpEarned: 900,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutorMessages").doc("msg_1").set({
      userId: ALICE_UID,
      role: "user",
      content: "Computer kya hota hai?",
      lessonContext: "Level 1: Computer Basics",
      createdAt: ts,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutorMessages").get()
  );

  // Reject extra id field or invalid role
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutorMessages").doc("msg_2").set({
      id: "msg_2",
      userId: ALICE_UID,
      role: "system",
      content: "Bad",
      lessonContext: "Level 1",
      createdAt: ts,
    })
  );
});
