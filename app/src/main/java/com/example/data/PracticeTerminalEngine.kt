package com.example.data

data class TerminalLine(
    val text: String,
    val isCommand: Boolean = false,
    val isError: Boolean = false,
    val isSuccess: Boolean = false
)

data class TerminalResult(
    val outputLines: List<TerminalLine>,
    val shouldClear: Boolean = false,
    val completedLabId: String? = null
)

object PracticeTerminalEngine {

    private val blockedKeywords = listOf(
        "aircrack", "wifite", "hydra", "sqlmap", "ddos", "dos ", "exploit",
        "keylogger", "ransomware", "malware", "phish-kit", "crack password",
        "hack wifi", "hack account"
    )

    fun execute(rawInput: String): TerminalResult {
        val cmd = rawInput.trim()
        if (cmd.isEmpty()) {
            return TerminalResult(emptyList())
        }

        val lower = cmd.lowercase()
        if (lower == "clear" || lower == "cls") {
            return TerminalResult(emptyList(), shouldClear = true)
        }

        if (blockedKeywords.any { it in lower }) {
            return TerminalResult(
                outputLines = listOf(
                    TerminalLine(
                        "[SAFETY GUARD] यह कमांड/विषय अनधिकृत या हानिकारक श्रेणी में आता है।",
                        isError = true
                    ),
                    TerminalLine(
                        "HACKING MASTER 001 नियम: केवल सुरक्षित और अधिकृत Virtual Lab कमांड्स का अभ्यास करें। 'help' टाइप करें।",
                        isError = true
                    )
                )
            )
        }

        val (lines, labId) = when (lower) {
            "help" -> listOf(
                TerminalLine("=== HACKING MASTER 001 SAFE LAB COMMANDS ===", isSuccess = true),
                TerminalLine("Level 1 (Basics) : ver, sysinfo, tasklist, whoami, dir"),
                TerminalLine("Level 2 (Network): ipconfig, nslookup example.com, curl -I https://lab.local, netstat, ping 127.0.0.1"),
                TerminalLine("Level 3 (Linux)  : uname -a, pwd, ls -la, cat readme.txt, grep WARN auth.log"),
                TerminalLine("Level 4 (Ethical): scope --check, sha256sum app.apk, audit --headers, cve --check, cat security.txt"),
                TerminalLine("Level 5 (Web)    : defend --sqli, defend --xss, owasp --top10"),
                TerminalLine("Level 6 (Android): android --sandbox, apk --permissions, apk --structure, masvs --checklist"),
                TerminalLine("Level 7 (Defense): firewall --status, scan --hash, phish --analyze, forensics --timeline, audit --full"),
                TerminalLine("Utility          : clear / cls")
            ) to "lab_help"

            "ver", "sysinfo", "systeminfo" -> listOf(
                TerminalLine("OS Name        : CyberLab Linux / Windows 11 Hybrid Sandbox", isSuccess = true),
                TerminalLine("OS Version     : 24H2 (Safe Educational Build)"),
                TerminalLine("Security Patch : 2026-12-01 [UP TO DATE]"),
                TerminalLine("Secure Boot    : Enabled | Firewall: Active"),
                TerminalLine("[✔] हिंदी नोट: आपका सिस्टम वर्ज़न और सुरक्षा पैच अपडेटेड है!", isSuccess = true)
            ) to "lab_sysinfo"

            "tasklist" -> listOf(
                TerminalLine("Image Name                 PID   Status"),
                TerminalLine("---------------------------------------"),
                TerminalLine("System Idle Process          0   Running"),
                TerminalLine("MsMpEng.exe (Defender)    1420   Protected", isSuccess = true),
                TerminalLine("cyber_lab_shell.exe       2048   Sandbox"),
                TerminalLine("[✔] कोई संदिग्ध बैकग्राउंड प्रोसेस नहीं मिली।", isSuccess = true)
            ) to "lab_tasklist"

            "whoami", "id" -> listOf(
                TerminalLine("uid=1001(student_001) gid=1001(ethical_learners) groups=1001(sandbox)"),
                TerminalLine("[✔] आप एक सुरक्षित Non-Root Student अकाउंट में हैं।", isSuccess = true)
            ) to "lab_whoami"

            "dir" -> listOf(
                TerminalLine("Directory of C:\\Users\\Student\\CyberLab"),
                TerminalLine("12/10/2026  09:00 AM    <DIR>          Lessons"),
                TerminalLine("12/10/2026  09:05 AM               412 readme.txt"),
                TerminalLine("12/10/2026  09:10 AM               298 security.txt")
            ) to null

            "ipconfig", "ifconfig" -> listOf(
                TerminalLine("Ethernet adapter CyberLab-Adapter:", isSuccess = true),
                TerminalLine("   IPv4 Address. . . . . . . . : 192.168.56.101 (Private Lab IP)"),
                TerminalLine("   Subnet Mask . . . . . . . . : 255.255.255.0"),
                TerminalLine("   Default Gateway . . . . . . : 192.168.56.1"),
                TerminalLine("   Loopback Address. . . . . . : 127.0.0.1"),
                TerminalLine("[✔] 192.168.x.x एक सुरक्षित Private IP रेंज है।", isSuccess = true)
            ) to "lab_ipconfig"

            "nslookup example.com" -> listOf(
                TerminalLine("Server:  dns.lab.local (1.1.1.1)"),
                TerminalLine("Name:    example.com"),
                TerminalLine("Address: 93.184.216.34", isSuccess = true),
                TerminalLine("[✔] DNS ने सफलतापूर्वक डोमेन नाम को IP Address में बदल दिया!", isSuccess = true)
            ) to "lab_nslookup"

            "curl -i https://lab.local" -> listOf(
                TerminalLine("HTTP/2 200 OK", isSuccess = true),
                TerminalLine("strict-transport-security: max-age=31536000; includeSubDomains"),
                TerminalLine("content-security-policy: default-src 'self'"),
                TerminalLine("x-content-type-options: nosniff"),
                TerminalLine("set-cookie: session=xyz; HttpOnly; Secure; SameSite=Strict"),
                TerminalLine("[✔] सभी आधुनिक HTTPS और Cookie सुरक्षा हेडर मौजूद हैं!", isSuccess = true)
            ) to "lab_curl"

            "netstat" -> listOf(
                TerminalLine("Proto  Local Address          Foreign Address        State"),
                TerminalLine("TCP    127.0.0.1:443          0.0.0.0:0              LISTENING (HTTPS)", isSuccess = true),
                TerminalLine("TCP    192.168.56.101:51422   93.184.216.34:443      ESTABLISHED"),
                TerminalLine("[✔] केवल सुरक्षित Port 443 सक्रिय है।", isSuccess = true)
            ) to "lab_netstat"

            "ping 127.0.0.1" -> listOf(
                TerminalLine("PING 127.0.0.1 (127.0.0.1) 56(84) bytes of data."),
                TerminalLine("64 bytes from 127.0.0.1: icmp_seq=1 ttl=64 time=0.04 ms", isSuccess = true),
                TerminalLine("64 bytes from 127.0.0.1: icmp_seq=2 ttl=64 time=0.03 ms", isSuccess = true),
                TerminalLine("2 packets transmitted, 2 received, 0% packet loss", isSuccess = true)
            ) to "lab_ping"

            "uname -a" -> listOf(
                TerminalLine("Linux cyberlab-vm 6.8.0-ethical #1 SMP x86_64 GNU/Linux", isSuccess = true),
                TerminalLine("[✔] Linux Kernel 6.8 सैंडबॉक्स सक्रिय है।", isSuccess = true)
            ) to "lab_uname"

            "pwd" -> listOf(
                TerminalLine("/home/student_001/cyber_lab", isSuccess = true),
                TerminalLine("[✔] यह आपकी वर्तमान कार्यशील डायरेक्टरी (PWD) है।", isSuccess = true)
            ) to "lab_pwd"

            "ls", "ls -la" -> listOf(
                TerminalLine("total 24"),
                TerminalLine("drwxr-xr-x  2 student_001 learners 4096 Dec 10 09:00 ."),
                TerminalLine("-rw-r--r--  1 student_001 learners  320 Dec 10 09:01 readme.txt", isSuccess = true),
                TerminalLine("-rw-------  1 student_001 learners 1024 Dec 10 09:02 auth.log"),
                TerminalLine("-rw-r--r--  1 student_001 learners  256 Dec 10 09:03 security.txt"),
                TerminalLine("-rw-r--r--  1 student_001 learners 4096 Dec 10 09:04 app.apk")
            ) to "lab_ls"

            "cat readme.txt" -> listOf(
                TerminalLine("HACKING MASTER 001 - SAFE LAB GUIDE", isSuccess = true),
                TerminalLine("1. Hamesha likhit anumati (Authorization) ke saath test karein."),
                TerminalLine("2. 'grep WARN auth.log' se log inspection ka abhyas karein.")
            ) to "lab_ls"

            "cat security.txt" -> listOf(
                TerminalLine("Contact: mailto:security@lab.example.org", isSuccess = true),
                TerminalLine("Policy: https://lab.example.org/responsible-disclosure"),
                TerminalLine("Preferred-Languages: hi, en"),
                TerminalLine("[✔] Responsible Disclosure नीति सफलतापूर्वक पढ़ी गई!", isSuccess = true)
            ) to "lab_security_txt"

            "grep warn auth.log" -> listOf(
                TerminalLine("Dec 10 08:41:12 lab sshd: WARN Failed login attempt from 10.0.0.99", isError = true),
                TerminalLine("Dec 10 08:41:19 lab sshd: WARN Rate limiter activated for 10.0.0.99", isSuccess = true),
                TerminalLine("[✔] शानदार! आपने लॉग फाइल से संदिग्ध गतिविधि और ऑटो-बचाव खोज लिया।", isSuccess = true)
            ) to "lab_grep"

            "scope --check" -> listOf(
                TerminalLine("[SCOPE VERIFIED] Target: *.lab.local (Authorized Training Sandbox)", isSuccess = true),
                TerminalLine("[BLOCKED] External / Third-Party IPs are strictly out-of-scope."),
                TerminalLine("[✔] Ethical Scope जांच पूरी हुई।", isSuccess = true)
            ) to "lab_scope"

            "sha256sum app.apk" -> listOf(
                TerminalLine("8f4e2a9c1b7d...d41d8cd98f00b204  app.apk", isSuccess = true),
                TerminalLine("Status: Signature & SHA-256 Integrity MATCHED ✔", isSuccess = true)
            ) to "lab_sha256"

            "audit --headers" -> listOf(
                TerminalLine("[PASS] Strict-Transport-Security (HSTS) enabled", isSuccess = true),
                TerminalLine("[PASS] Content-Security-Policy (CSP) enabled", isSuccess = true),
                TerminalLine("[PASS] X-Frame-Options: DENY", isSuccess = true),
                TerminalLine("[✔] वेब सिक्योरिटी हेडर ऑडिट 100% सुरक्षित।", isSuccess = true)
            ) to "lab_audit_headers"

            "cve --check" -> listOf(
                TerminalLine("Checking lab packages against CVE advisory feed..."),
                TerminalLine("openssl 3.2.x -> PATCHED ✔", isSuccess = true),
                TerminalLine("kernel 6.8.x  -> PATCHED ✔", isSuccess = true),
                TerminalLine("[✔] कोई ज्ञात अनपैच्ड CVE कमजोरी नहीं मिली।", isSuccess = true)
            ) to "lab_cve_check"

            "defend --sqli" -> listOf(
                TerminalLine("❌ असुरक्षित: \"SELECT * FROM users WHERE id = '\" + userInput + \"'\""),
                TerminalLine("✅ सुरक्षित  : \"SELECT * FROM users WHERE id = ?\" (PreparedStatement)", isSuccess = true),
                TerminalLine("[✔] Parameterized Query इनपुट को कोड नहीं बनने देती!", isSuccess = true)
            ) to "lab_sqli_defend"

            "defend --xss" -> listOf(
                TerminalLine("Raw Input : <script>alert(1)</script>"),
                TerminalLine("Escaped   : &lt;script&gt;alert(1)&lt;/script&gt;", isSuccess = true),
                TerminalLine("CSP Rule  : script-src 'self'", isSuccess = true),
                TerminalLine("[✔] Output Encoding + CSP से XSS पूरी तरह रुक गया!", isSuccess = true)
            ) to "lab_xss_defend"

            "owasp --top10" -> listOf(
                TerminalLine("OWASP Top 10 Key Defenses:", isSuccess = true),
                TerminalLine("1. Broken Access Control -> Server-side ownership checks"),
                TerminalLine("2. Cryptographic Failures -> HTTPS/TLS + Argon2 password hashing"),
                TerminalLine("3. Injection -> Prepared Statements & strict schema validation")
            ) to "lab_owasp"

            "android --sandbox" -> listOf(
                TerminalLine("App A UID: u0_a142 | Data: /data/data/com.app.a (Isolated)", isSuccess = true),
                TerminalLine("App B UID: u0_a143 | Cross-app file access: DENIED ✔", isSuccess = true)
            ) to "lab_android_sec"

            "apk --permissions" -> listOf(
                TerminalLine("Manifest Permission Audit (com.aistudio.hackingmaster):", isSuccess = true),
                TerminalLine("  - android.permission.INTERNET (Required for AI/Cloud) ✔"),
                TerminalLine("  - android.permission.READ_CONTACTS (Not requested) ✔"),
                TerminalLine("[✔] Least Privilege सिद्धांत का पालन हो रहा है!", isSuccess = true)
            ) to "lab_perms"

            "apk --structure" -> listOf(
                TerminalLine("Archive: sample_app.apk", isSuccess = true),
                TerminalLine("  ├── AndroidManifest.xml (App metadata & permissions)"),
                TerminalLine("  ├── classes.dex         (Compiled Kotlin/JVM bytecode)"),
                TerminalLine("  ├── res/                (Layouts, strings, icons)"),
                TerminalLine("  └── META-INF/           (APK Digital Signature)")
            ) to "lab_apk_struct"

            "masvs --checklist" -> listOf(
                TerminalLine("OWASP MASVS Audit:", isSuccess = true),
                TerminalLine("[✔] MASVS-STORAGE: EncryptedSharedPreferences / Keystore"),
                TerminalLine("[✔] MASVS-NETWORK: TLS 1.3 enforced, cleartext disabled"),
                TerminalLine("[✔] MASVS-AUTH: Credential Manager + Server verification")
            ) to "lab_masvs"

            "firewall --status" -> listOf(
                TerminalLine("Firewall Status: ACTIVE (Default-Deny Inbound)", isSuccess = true),
                TerminalLine("Rule 1: ALLOW OUTBOUND TCP 443 (HTTPS)"),
                TerminalLine("Rule 2: DROP INBOUND UNSOLICITED PACKETS ✔", isSuccess = true)
            ) to "lab_firewall"

            "scan --hash" -> listOf(
                TerminalLine("Scanning sample_update.bin SHA-256 against threat intel..."),
                TerminalLine("Result: CLEAN (Known signed publisher) ✔", isSuccess = true)
            ) to "lab_malware_def"

            "phish --analyze" -> listOf(
                TerminalLine("URL 1: https://sbi-verify-otp-login.xyz -> [⚠ PHISHING RED FLAG: Lookalike Domain]", isError = true),
                TerminalLine("URL 2: https://www.onlinesbi.sbi        -> [✔ Verified Official Domain + TLS]", isSuccess = true)
            ) to "lab_phish_check"

            "forensics --timeline" -> listOf(
                TerminalLine("08:40:01 UTC - Image acquired & SHA-256 verified (Chain of Custody)", isSuccess = true),
                TerminalLine("08:41:12 UTC - 3 failed SSH logins detected & auto-blocked"),
                TerminalLine("08:42:00 UTC - No unauthorized file modification found ✔", isSuccess = true)
            ) to "lab_forensics"

            "audit --full" -> listOf(
                TerminalLine("Running Full Ethical Security Audit...", isSuccess = true),
                TerminalLine("[✔] OS & Patch Hygiene    : PASS"),
                TerminalLine("[✔] Network & TLS         : PASS"),
                TerminalLine("[✔] Auth & Least Privilege: PASS"),
                TerminalLine("[✔] Backup & Monitoring   : PASS"),
                TerminalLine("बधाई हो! आपका Graduation Security Audit 100% सफल रहा!", isSuccess = true)
            ) to "lab_audit_final"

            else -> listOf(
                TerminalLine("कमांड '$cmd' इस सुरक्षित लैब में उपलब्ध नहीं है।", isError = true),
                TerminalLine("उपलब्ध कमांड्स देखने के लिए 'help' टाइप करें।")
            ) to null
        }

        return TerminalResult(outputLines = lines, completedLabId = labId)
    }
}
