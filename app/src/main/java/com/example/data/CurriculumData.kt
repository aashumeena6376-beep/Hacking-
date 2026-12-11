package com.example.data

data class QuizQuestion(
    val id: String,
    val questionHindi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationHindi: String
)

data class LessonItem(
    val id: String,
    val levelNumber: Int,
    val titleHindi: String,
    val subtitleEnglish: String,
    val durationMinutes: Int,
    val xpReward: Int,
    val conceptHindi: String,
    val stepByStepExampleHindi: String,
    val platformTipHindi: String,
    val labId: String,
    val labCommandHint: String,
    val labGoalHindi: String,
    val quiz: List<QuizQuestion>
)

data class CourseLevel(
    val levelNumber: Int,
    val titleEnglish: String,
    val titleHindi: String,
    val badgeLabel: String,
    val descriptionHindi: String,
    val lessons: List<LessonItem>
)

data class SafeLabChallenge(
    val id: String,
    val levelNumber: Int,
    val titleHindi: String,
    val scenarioHindi: String,
    val targetCommand: String,
    val xpReward: Int,
    val hintHindi: String
)

object CurriculumData {

    val levels: List<CourseLevel> = listOf(
        CourseLevel(
            levelNumber = 1,
            titleEnglish = "COMPUTER BASICS",
            titleHindi = "कंप्यूटर की मूल बातें",
            badgeLabel = "Level 1 • नींव",
            descriptionHindi = "कंप्यूटर, Windows 11, कीबोर्ड कमांड्स और हार्डवेयर-सॉफ्टवेयर की मजबूत समझ।",
            lessons = listOf(
                LessonItem(
                    id = "L1_1",
                    levelNumber = 1,
                    titleHindi = "Lesson 1: कंप्यूटर परिचय (Computer Introduction)",
                    subtitleEnglish = "Computer Basics • Start Here",
                    durationMinutes = 6,
                    xpReward = 50,
                    conceptHindi = "नमस्ते! मैं HACKING MASTER 001 हूँ। Ethical Hacking सीखने का पहला नियम है: 'जिस सिस्टम को सुरक्षित करना है, पहले उसे गहराई से समझो।' कंप्यूटर एक इलेक्ट्रॉनिक मशीन है जो Input (कीबोर्ड/टच) लेती है, CPU में Process करती है और Screen पर Output दिखाती है।\n\nचाहे आपका Android फोन हो या Windows 11 लैपटॉप—दोनों में एक Operating System (OS) होता है जो आपके और हार्डवेयर के बीच पुल (Bridge) का काम करता है।",
                    stepByStepExampleHindi = "Step 1: Windows 11 में Win + R दबाएं और 'cmd' लिखकर Enter करें।\nStep 2: अब 'systeminfo' या 'ver' कमांड चलाएं — इससे आपको अपने कंप्यूटर के OS वर्ज़न और सिस्टम की जानकारी दिखती है।\nStep 3: Android में Settings → About Phone में जाकर Android Version और Security Patch की तारीख देखें। यही सिस्टम ऑडिट की पहली सीढ़ी है!",
                    platformTipHindi = "Windows 11 + Android Tip: Security अपडेट हमेशा चालू रखें, क्योंकि पुराने OS में सुरक्षा कमजोरियाँ (Vulnerabilities) हो सकती हैं।",
                    labId = "lab_sysinfo",
                    labCommandHint = "ver",
                    labGoalHindi = "Practice Terminal में 'ver' या 'sysinfo' चलाकर सुरक्षित लैब मशीन का OS वर्ज़न चेक करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l1_1_1",
                            questionHindi = "कंप्यूटर में Input को Output में बदलने का मुख्य काम कौन करता है?",
                            options = listOf("CPU (प्रोसेसर)", "मॉनिटर", "प्रिंटर", "माउस पैड"),
                            correctIndex = 0,
                            explanationHindi = "CPU (Central Processing Unit) कंप्यूटर का दिमाग है जो सभी निर्देशों को प्रोसेस करता है।"
                        ),
                        QuizQuestion(
                            id = "q_l1_1_2",
                            questionHindi = "Windows 11 और Android किस श्रेणी में आते हैं?",
                            options = listOf("हार्डवेयर", "Operating System (OS)", "वेब ब्राउज़र", "केबल"),
                            correctIndex = 1,
                            explanationHindi = "Windows 11 और Android दोनों Operating System हैं जो हार्डवेयर और ऐप्स को मैनेज करते हैं।"
                        ),
                        QuizQuestion(
                            id = "q_l1_1_3",
                            questionHindi = "Ethical Hacking में सबसे पहला कदम क्या होना चाहिए?",
                            options = listOf("बिना अनुमति किसी का वाई-फाई जांचना", "सिस्टम और OS की मूल कार्यप्रणाली समझना", "रैंडम टूल्स डाउनलोड करना", "पासवर्ड शेयर करना"),
                            correctIndex = 1,
                            explanationHindi = "एक सच्चा Ethical Hacker पहले सिस्टम की बेसिक कार्यप्रणाली समझता है और हमेशा अनुमति के साथ सीखता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L1_2",
                    levelNumber = 1,
                    titleHindi = "Lesson 2: Windows 11 और सुरक्षा केंद्र",
                    subtitleEnglish = "Windows 11 Essentials",
                    durationMinutes = 7,
                    xpReward = 50,
                    conceptHindi = "Windows 11 आज के समय का आधुनिक डेस्कटॉप OS है। इसमें सुरक्षा के लिए Windows Security, Defender Firewall और Task Manager जैसे शक्तिशाली बिल्ट-इन टूल्स होते हैं। एक Cyber Security विशेषज्ञ को पता होना चाहिए कि बैकग्राउंड में कौन-सी Processes चल रही हैं।",
                    stepByStepExampleHindi = "Step 1: Ctrl + Shift + Esc दबाकर Task Manager खोलें।\nStep 2: 'Startup apps' टैब में देखें कि कंप्यूटर चालू होते ही कौन-से प्रोग्राम चलते हैं।\nStep 3: Windows Security खोलकर 'Virus & threat protection' का स्टेटस जांचें।",
                    platformTipHindi = "Windows 11 Tip: अनजान .exe फाइलें कभी रन न करें; पहले Windows Defender से स्कैन करें।",
                    labId = "lab_tasklist",
                    labCommandHint = "tasklist",
                    labGoalHindi = "Virtual Lab में 'tasklist' चलाकर देखें कि सिस्टम पर कौन-सी प्रक्रियाएं चल रही हैं।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l1_2_1",
                            questionHindi = "Windows 11 में Task Manager खोलने का सीधा शॉर्टकट क्या है?",
                            options = listOf("Ctrl + Shift + Esc", "Alt + F4", "Win + L", "Ctrl + Z"),
                            correctIndex = 0,
                            explanationHindi = "Ctrl + Shift + Esc सीधे Task Manager खोलता है जहाँ आप चलती हुई Processes देख सकते हैं।"
                        ),
                        QuizQuestion(
                            id = "q_l1_2_2",
                            questionHindi = "Windows 11 में इन-बिल्ट एंटीवायरस और सुरक्षा केंद्र का नाम क्या है?",
                            options = listOf("Notepad", "Windows Security (Defender)", "Paint", "Edge Cache"),
                            correctIndex = 1,
                            explanationHindi = "Windows Security / Microsoft Defender सिस्टम को मालवेयर और खतरों से बचाता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L1_3",
                    levelNumber = 1,
                    titleHindi = "Lesson 3: Keyboard और Commands",
                    subtitleEnglish = "Keyboard Shortcuts & CLI",
                    durationMinutes = 6,
                    xpReward = 50,
                    conceptHindi = "माउस से क्लिक करने (GUI) के बजाय Command Line (CLI) का उपयोग करने से आप सिस्टम को बहुत तेज़ी और सटीकता से नियंत्रित कर सकते हैं। Ethical Hacking और Security Auditing में 80% काम टर्मिनल कमांड्स से होता है।",
                    stepByStepExampleHindi = "Step 1: Win + L से स्क्रीन लॉक करना सीखें (सुरक्षा आदत)।\nStep 2: CMD में 'dir' लिखकर फोल्डर की फाइलें देखें।\nStep 3: 'cls' लिखकर स्क्रीन साफ करें और 'help' से उपलब्ध कमांड्स की लिस्ट देखें।",
                    platformTipHindi = "Safety Habit: जब भी अपनी डेस्क छोड़ें, Win + L दबाकर सिस्टम लॉक करें।",
                    labId = "lab_help",
                    labCommandHint = "help",
                    labGoalHindi = "Practice Terminal में 'help' टाइप करके सभी सुरक्षित कमांड्स की सूची देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l1_3_1",
                            questionHindi = "CLI (Command Line Interface) का मुख्य फायदा क्या है?",
                            options = listOf("सिस्टम को तेज़ और सटीक कमांड्स से चलाना", "गेम ग्राफिक्स बढ़ाना", "बैटरी चार्ज करना", "स्क्रीन की ब्राइटनेस बदलना"),
                            correctIndex = 0,
                            explanationHindi = "CLI से आप सीधे सिस्टम को तेज़, ऑटोमेटेड और सटीक निर्देश दे सकते हैं।"
                        ),
                        QuizQuestion(
                            id = "q_l1_3_2",
                            questionHindi = "Windows कंप्यूटर को तुरंत लॉक करने का शॉर्टकट क्या है?",
                            options = listOf("Win + L", "Win + E", "Ctrl + C", "Alt + Tab"),
                            correctIndex = 0,
                            explanationHindi = "Win + L दबाते ही आपकी स्क्रीन लॉक हो जाती है, जिससे अनधिकृत उपयोग रुकता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L1_4",
                    levelNumber = 1,
                    titleHindi = "Lesson 4: Hardware और Software",
                    subtitleEnglish = "CPU, RAM, Storage & OS",
                    durationMinutes = 7,
                    xpReward = 50,
                    conceptHindi = "Hardware वे भौतिक हिस्से हैं जिन्हें आप छू सकते हैं (CPU, RAM, SSD, Wi-Fi कार्ड)। Software वे प्रोग्राम और निर्देश हैं जो हार्डवेयर को बताते हैं कि क्या करना है। RAM (अस्थायी मेमोरी) में चालू प्रोग्राम रहते हैं, जबकि SSD/Storage में डेटा स्थायी रूप से सेव होता है।",
                    stepByStepExampleHindi = "Step 1: समझें कि जब कोई ऐप खुलता है, वह SSD से RAM में लोड होता है।\nStep 2: BIOS/UEFI वह पहला फर्मवेयर है जो कंप्यूटर बूट होते समय हार्डवेयर की जांच करता है।\nStep 3: Secure Boot फीचर बूट के समय नकली/खतरनाक OS लोड होने से रोकता है।",
                    platformTipHindi = "Hardware Security: हमेशा BIOS/UEFI में Secure Boot ऑन रखें।",
                    labId = "lab_whoami",
                    labCommandHint = "whoami",
                    labGoalHindi = "Terminal में 'whoami' चलाकर वर्तमान यूज़र अकाउंट की पहचान जांचें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l1_4_1",
                            questionHindi = "कंप्यूटर बंद होने पर किस मेमोरी का डेटा मिट जाता है?",
                            options = listOf("RAM", "SSD", "Hard Disk", "USB Pen Drive"),
                            correctIndex = 0,
                            explanationHindi = "RAM एक Volatile (अस्थायी) मेमोरी है; पावर बंद होते ही इसका डेटा साफ हो जाता है।"
                        ),
                        QuizQuestion(
                            id = "q_l1_4_2",
                            questionHindi = "बूट प्रक्रिया के दौरान अनधिकृत OS को रोकने वाला फीचर कौन-सा है?",
                            options = listOf("Secure Boot", "Dark Mode", "Bluetooth", "Screensaver"),
                            correctIndex = 0,
                            explanationHindi = "UEFI Secure Boot सुनिश्चित करता है कि केवल विश्वसनीय और Signed OS ही बूट हो।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 2,
            titleEnglish = "NETWORKING",
            titleHindi = "नेटवर्किंग और इंटरनेट",
            badgeLabel = "Level 2 • नेटवर्क",
            descriptionHindi = "IP Address, DNS, HTTP/HTTPS, Router और TCP/IP प्रोटोकॉल की पूरी समझ।",
            lessons = listOf(
                LessonItem(
                    id = "L2_1",
                    levelNumber = 2,
                    titleHindi = "Lesson 1: IP Address क्या है?",
                    subtitleEnglish = "IPv4, IPv6 & Local IP",
                    durationMinutes = 8,
                    xpReward = 60,
                    conceptHindi = "जैसे हर घर का एक डाक पता होता है, वैसे ही इंटरनेट या लोकल नेटवर्क में हर डिवाइस का एक IP (Internet Protocol) Address होता है। Public IP आपके राउटर को इंटरनेट पर पहचान दिलाता है, जबकि Private IP (जैसे 192.168.1.5) घर के वाई-फाई के अंदर डिवाइस को पहचानता है।",
                    stepByStepExampleHindi = "Step 1: Windows CMD में 'ipconfig' चलाएं।\nStep 2: 'IPv4 Address' (जैसे 192.168.1.15) और 'Default Gateway' (आपके राउटर का IP) देखें।\nStep 3: 127.0.0.1 हमेशा 'localhost' यानी आपके खुद के डिवाइस को दर्शाता है।",
                    platformTipHindi = "Privacy Tip: पब्लिक वाई-फाई पर अपना प्राइवेट डेटा भेजने से पहले हमेशा HTTPS और विश्वसनीय नेटवर्क जांचें।",
                    labId = "lab_ipconfig",
                    labCommandHint = "ipconfig",
                    labGoalHindi = "Practice Terminal में 'ipconfig' चलाकर लैब मशीन का IPv4 Address और Gateway पता लगाएं।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l2_1_1",
                            questionHindi = "127.0.0.1 किस विशेष पते को दर्शाता है?",
                            options = listOf("Google सर्वर", "Localhost (आपका अपना डिवाइस)", "राउटर का पासवर्ड", "MAC एड्रेस"),
                            correctIndex = 1,
                            explanationHindi = "127.0.0.1 को Loopback या Localhost कहा जाता है, जो हमेशा आपकी अपनी मशीन की ओर इशारा करता है।"
                        ),
                        QuizQuestion(
                            id = "q_l2_1_2",
                            questionHindi = "Windows में अपने नेटवर्क और IP की जानकारी देखने की कमांड क्या है?",
                            options = listOf("ipconfig", "mkdir", "notepad", "format"),
                            correctIndex = 0,
                            explanationHindi = "ipconfig कमांड से Windows में IPv4, Subnet Mask और Default Gateway की जानकारी मिलती है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L2_2",
                    levelNumber = 2,
                    titleHindi = "Lesson 2: DNS (Domain Name System)",
                    subtitleEnglish = "Internet Phonebook",
                    durationMinutes = 7,
                    xpReward = 60,
                    conceptHindi = "इंसानों के लिए 'example.com' याद रखना आसान है, लेकिन कंप्यूटर केवल IP Address समझते हैं। DNS इंटरनेट की फोनबुक की तरह काम करता है — यह डोमेन नाम (जैसे google.com) को उसके असली IP Address में बदलता है।",
                    stepByStepExampleHindi = "Step 1: टर्मिनल में 'nslookup example.com' चलाएं।\nStep 2: देखें कि DNS सर्वर कैसे नाम के बदले IP Address लौटाता है।\nStep 3: 'ping example.com' से कनेक्शन की गति (Latency) जांचें।",
                    platformTipHindi = "DNS Security: सुरक्षित DNS (जैसे 1.1.1.1 या DNS-over-HTTPS) फर्जी वेबसाइटों से सुरक्षा बढ़ाता है।",
                    labId = "lab_nslookup",
                    labCommandHint = "nslookup example.com",
                    labGoalHindi = "Terminal में 'nslookup example.com' चलाकर डोमेन का IP रेज़ोल्यूशन देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l2_2_1",
                            questionHindi = "DNS का मुख्य कार्य क्या है?",
                            options = listOf("फाइल डिलीट करना", "Domain Name को IP Address में बदलना", "Wi-Fi स्पीड बढ़ाना", "CPU ठंडा करना"),
                            correctIndex = 1,
                            explanationHindi = "DNS (Domain Name System) वेबसाइट के नाम को मशीन के समझने योग्य IP Address में बदलता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L2_3",
                    levelNumber = 2,
                    titleHindi = "Lesson 3: HTTP और HTTPS",
                    subtitleEnglish = "Web Encryption & TLS",
                    durationMinutes = 7,
                    xpReward = 60,
                    conceptHindi = "HTTP (Port 80) वेबसाइट से डेटा सादे टेक्स्ट (Plain Text) में भेजता है, जिसे बीच में कोई भी पढ़ सकता है। HTTPS (Port 443) SSL/TLS एन्क्रिप्शन का उपयोग करता है, जिससे आपका पासवर्ड और डेटा सुरक्षित कोड में बदल जाता है।",
                    stepByStepExampleHindi = "Step 1: ब्राउज़र के एड्रेस बार में ताला (Padlock) आइकन देखें।\nStep 2: कभी भी बिना HTTPS वाली साइट पर बैंकिंग या लॉगिन जानकारी न डालें।\nStep 3: डेवलपर्स को हमेशा HTTPS और HSTS लागू करना चाहिए।",
                    platformTipHindi = "Web Safety: लॉगिन पेज पर हमेशा 'https://' जांचें।",
                    labId = "lab_curl",
                    labCommandHint = "curl -I https://lab.local",
                    labGoalHindi = "Virtual Lab में 'curl -I https://lab.local' चलाकर सुरक्षित HTTP Headers जांचें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l2_3_1",
                            questionHindi = "HTTPS डिफ़ॉल्ट रूप से किस Port नंबर का उपयोग करता है?",
                            options = listOf("21", "80", "443", "22"),
                            correctIndex = 2,
                            explanationHindi = "HTTP Port 80 पर और सुरक्षित HTTPS (TLS एन्क्रिप्टेड) Port 443 पर काम करता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L2_4",
                    levelNumber = 2,
                    titleHindi = "Lesson 4: Router और Network (LAN/WAN)",
                    subtitleEnglish = "Gateways & Firewalls",
                    durationMinutes = 7,
                    xpReward = 60,
                    conceptHindi = "Router आपके घर के लोकल नेटवर्क (LAN) को बाहर के इंटरनेट (WAN) से जोड़ता है। इसके अंदर एक NAT और बेसिक Firewall होता है जो अनचाहे बाहरी ट्रैफिक को आपके डिवाइस तक आने से रोकता है।",
                    stepByStepExampleHindi = "Step 1: अपने घर के राउटर का डिफ़ॉल्ट Admin पासवर्ड हमेशा बदलें।\nStep 2: Wi-Fi पर WPA2 या WPA3 एन्क्रिप्शन का उपयोग करें (कभी WEP नहीं)।\nStep 3: अनचाहे Guest Wi-Fi और WPS को बंद रखें।",
                    platformTipHindi = "Home Defense: अपने खुद के राउटर में WPA3 + मजबूत पासवर्ड सेट करना सबसे जरूरी सुरक्षा कदम है।",
                    labId = "lab_netstat",
                    labCommandHint = "netstat",
                    labGoalHindi = "Lab Terminal में 'netstat' चलाकर सक्रिय नेटवर्क कनेक्शन और खुले पोर्ट देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l2_4_1",
                            questionHindi = "Wi-Fi सुरक्षा के लिए सबसे मजबूत आधुनिक मानक कौन-सा है?",
                            options = listOf("WEP", "Open Network", "WPA3 / WPA2-AES", "HTTP"),
                            correctIndex = 2,
                            explanationHindi = "WPA3 (और WPA2-AES) आधुनिक और सुरक्षित वायरलेस एन्क्रिप्शन मानक हैं।"
                        )
                    )
                ),
                LessonItem(
                    id = "L2_5",
                    levelNumber = 2,
                    titleHindi = "Lesson 5: TCP/IP Basics",
                    subtitleEnglish = "3-Way Handshake & Ports",
                    durationMinutes = 8,
                    xpReward = 60,
                    conceptHindi = "इंटरनेट पर डेटा छोटे-छोटे Packets में जाता है। TCP (Transmission Control Protocol) डेटा भेजने से पहले '3-Way Handshake' (SYN → SYN-ACK → ACK) करता है ताकि कोई पैकेट खो न जाए। Ports (0–65535) एक ही कंप्यूटर पर अलग-अलग सेवाओं (जैसे SSH=22, DNS=53, HTTPS=443) को पहचानते हैं।",
                    stepByStepExampleHindi = "Step 1: SYN: आपका ब्राउज़र सर्वर से पूछता है 'क्या आप जुड़ने के लिए तैयार हैं?'\nStep 2: SYN-ACK: सर्वर जवाब देता है 'हाँ, मैं तैयार हूँ!'\nStep 3: ACK: आपका ब्राउज़र कहता है 'ठीक है, डेटा शुरू करें।' इसे ही 3-Way Handshake कहते हैं।",
                    platformTipHindi = "Port Awareness: केवल जरूरी Ports खुले रखें; बेकार सेवाओं को बंद रखना Attack Surface कम करता है।",
                    labId = "lab_ping",
                    labCommandHint = "ping 127.0.0.1",
                    labGoalHindi = "Terminal में 'ping 127.0.0.1' चलाकर लोकल पैकेट राउंड-ट्रिप टाइम टेस्ट करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l2_5_1",
                            questionHindi = "TCP कनेक्शन स्थापित करने के लिए 3-Way Handshake का सही क्रम क्या है?",
                            options = listOf("ACK → SYN → FIN", "SYN → SYN-ACK → ACK", "GET → POST → OK", "DNS → HTTP → IP"),
                            correctIndex = 1,
                            explanationHindi = "TCP कनेक्शन हमेशा SYN, फिर SYN-ACK, और अंत में ACK पैकेट से स्थापित होता है।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 3,
            titleEnglish = "LINUX",
            titleHindi = "लिनक्स और टर्मिनल मास्टरी",
            badgeLabel = "Level 3 • लिनक्स",
            descriptionHindi = "Linux परिचय, Terminal Commands, Kali Linux की भूमिका और File Permissions।",
            lessons = listOf(
                LessonItem(
                    id = "L3_1",
                    levelNumber = 3,
                    titleHindi = "Lesson 1: Linux Introduction",
                    subtitleEnglish = "Open Source Kernel & Distros",
                    durationMinutes = 7,
                    xpReward = 70,
                    conceptHindi = "Linux एक Open-Source ऑपरेटिंग सिस्टम कर्नेल है। दुनिया के 90% से ज्यादा क्लाउड सर्वर और खुद आपका Android फोन भी Linux Kernel पर आधारित है! यह बेहद स्थिर, तेज़ और सुरक्षित होता है।",
                    stepByStepExampleHindi = "Step 1: जानें कि Ubuntu, Debian, Fedora और Kali सभी Linux के अलग-अलग रूप (Distributions) हैं।\nStep 2: Linux में हर चीज़ (फाइल, फोल्डर, हार्डवेयर) एक फाइल के रूप में व्यवस्थित होती है।\nStep 3: 'uname -a' कमांड से कर्नेल और सिस्टम आर्किटेक्चर देखा जाता है।",
                    platformTipHindi = "Android Fact: Android भी अंदर से Linux Kernel का ही उपयोग करता है!",
                    labId = "lab_uname",
                    labCommandHint = "uname -a",
                    labGoalHindi = "Practice Terminal में 'uname -a' चलाकर सुरक्षित Linux लैब का कर्नेल विवरण देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l3_1_1",
                            questionHindi = "Android ऑपरेटिंग सिस्टम किस कर्नेल पर आधारित है?",
                            options = listOf("Windows NT", "Linux Kernel", "macOS", "MS-DOS"),
                            correctIndex = 1,
                            explanationHindi = "Android की नींव संशोधित Linux Kernel पर टिकी है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L3_2",
                    levelNumber = 3,
                    titleHindi = "Lesson 2: Linux Terminal Commands",
                    subtitleEnglish = "pwd, ls, cd, cat",
                    durationMinutes = 8,
                    xpReward = 70,
                    conceptHindi = "Linux टर्मिनल में नेविगेट करने के लिए कुछ गोल्डन कमांड्स हर स्टूडेंट को याद होनी चाहिए: 'pwd' (आप अभी किस फोल्डर में हैं), 'ls' (फोल्डर की फाइलें दिखाओ), 'cd' (फोल्डर बदलो), और 'cat' (फाइल के अंदर का टेक्स्ट पढ़ो)।",
                    stepByStepExampleHindi = "Step 1: 'pwd' चलाकर वर्तमान पथ (/home/student) देखें।\nStep 2: 'ls -la' से छिपी हुई (Hidden) फाइलें और परमिशन देखें।\nStep 3: 'cat readme.txt' से किसी टेक्स्ट फाइल को टर्मिनल में पढ़ें।",
                    platformTipHindi = "Case-Sensitive Rule: Linux में 'File.txt' और 'file.txt' दो अलग फाइलें मानी जाती हैं!",
                    labId = "lab_ls",
                    labCommandHint = "ls -la",
                    labGoalHindi = "Virtual Terminal में 'ls -la' और 'cat readme.txt' चलाकर लैब की फाइलें पढ़ें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l3_2_1",
                            questionHindi = "Linux में वर्तमान डायरेक्टरी (Folder) का पूरा पथ देखने की कमांड कौन-सी है?",
                            options = listOf("pwd", "cat", "rm", "ping"),
                            correctIndex = 0,
                            explanationHindi = "pwd का अर्थ है 'Print Working Directory', जो आपका वर्तमान फोल्डर पथ दिखाती है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L3_3",
                    levelNumber = 3,
                    titleHindi = "Lesson 3: Kali Linux Introduction",
                    subtitleEnglish = "Authorized Security Toolkit",
                    durationMinutes = 8,
                    xpReward = 70,
                    conceptHindi = "Kali Linux एक विशेष Debian-आधारित Linux डिस्ट्रीब्यूशन है जिसे Offensive Security ने Cyber Security Auditing और Penetration Testing के लिए बनाया है। इसमें 600+ सुरक्षा जांच टूल्स पहले से व्यवस्थित होते हैं — लेकिन इनका उपयोग केवल अपनी लैब या लिखित अनुमति वाले सिस्टम पर ही किया जाता है।",
                    stepByStepExampleHindi = "Step 1: शुरुआत करने के लिए VirtualBox या VMware में एक सुरक्षित Local Lab बनाएं।\nStep 2: कभी भी अनजान नेटवर्क पर टूल्स टेस्ट न करें।\nStep 3: हमेशा 'sudo apt update' से सिस्टम को अपडेट रखें।",
                    platformTipHindi = "Safety Rule: Kali Linux एक लैब और ऑडिटिंग टूल है — बिना अनुमति किसी भी सिस्टम को स्कैन करना गैर-कानूनी है।",
                    labId = "lab_pwd",
                    labCommandHint = "pwd",
                    labGoalHindi = "Virtual Lab में 'pwd' और 'id' कमांड चलाकर अपना सैंडबॉक्स यूज़र और पाथ जांचें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l3_3_1",
                            questionHindi = "Kali Linux का उपयोग किस उद्देश्य से किया जाना चाहिए?",
                            options = listOf("केवल अधिकृत सुरक्षा परीक्षण और लैब सीखने के लिए", "दूसरों के अकाउंट हैक करने के लिए", "गेमिंग के लिए", "बिना अनुमति वाई-फाई तोड़ने के लिए"),
                            correctIndex = 0,
                            explanationHindi = "Kali Linux का उपयोग केवल अधिकृत Security Testing, Auditing और सुरक्षित लैब अभ्यास के लिए है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L3_4",
                    levelNumber = 3,
                    titleHindi = "Lesson 4: File Management और Permissions",
                    subtitleEnglish = "rwx, chmod & grep",
                    durationMinutes = 8,
                    xpReward = 70,
                    conceptHindi = "Linux में हर फाइल की तीन तरह की Permissions होती हैं: Read (r = 4), Write (w = 2), और Execute (x = 1)। ये तीन समूहों पर लागू होती हैं: Owner, Group और Others। गलत फाइल परमिशन सिस्टम में बड़ा सुरक्षा खतरा बन सकती है।",
                    stepByStepExampleHindi = "Step 1: 'ls -l' में '-rw-r--r--' का मतलब समझें: Owner पढ़-लिख सकता है, बाकी सिर्फ पढ़ सकते हैं।\nStep 2: 'grep' कमांड से बड़ी लॉग फाइल में कोई खास शब्द (जैसे ERROR या FAILED) तुरंत खोजा जा सकता है।\nStep 3: संवेदनशील कीज़ (Keys) पर हमेशा सख्त परमिशन (जैसे 600) रखनी चाहिए।",
                    platformTipHindi = "Forensics Tip: 'grep' कमांड सुरक्षा लॉग में संदिग्ध गतिविधियां खोजने के लिए सबसे उपयोगी है।",
                    labId = "lab_grep",
                    labCommandHint = "grep WARN auth.log",
                    labGoalHindi = "Practice Terminal में 'grep WARN auth.log' चलाकर लॉग फाइल से चेतावनी वाली लाइन खोजें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l3_4_1",
                            questionHindi = "Linux में फाइल के अंदर किसी टेक्स्ट या पैटर्न को खोजने की कमांड क्या है?",
                            options = listOf("grep", "mkdir", "chmod", "touch"),
                            correctIndex = 0,
                            explanationHindi = "grep (Global Regular Expression Print) फाइलों और लॉग्स में टेक्स्ट पैटर्न खोजने के काम आती है।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 4,
            titleEnglish = "ETHICAL HACKING",
            titleHindi = "एथिकल हैकिंग की शुरुआत",
            badgeLabel = "Level 4 • एथिकल हैकिंग",
            descriptionHindi = "Ethical Hacking नियम, CIA Triad, Security Testing, Vulnerability और Responsible Disclosure।",
            lessons = listOf(
                LessonItem(
                    id = "L4_1",
                    levelNumber = 4,
                    titleHindi = "Lesson 1: Ethical Hacking Introduction",
                    subtitleEnglish = "White Hat vs Black Hat",
                    durationMinutes = 7,
                    xpReward = 80,
                    conceptHindi = "Ethical Hacker (White Hat) वह सुरक्षा विशेषज्ञ होता है जो कंपनी या मालिक की लिखित अनुमति से सिस्टम की कमजोरियां ढूंढता है ताकि उन्हें समय रहते ठीक किया जा सके। इसके विपरीत Black Hat हैकर्स बिना अनुमति नुकसान या चोरी करते हैं, जो अपराध है।",
                    stepByStepExampleHindi = "Step 1: किसी भी सुरक्षा जांच से पहले लिखित अनुमति (Authorization / Scope) जरूरी है।\nStep 2: केवल तय किए गए सिस्टम (In-Scope) पर ही टेस्टिंग करें।\nStep 3: मिली हुई कमजोरी का सबूत सुरक्षित रखकर मालिक को रिपोर्ट करें।",
                    platformTipHindi = "Golden Rule: बिना अनुमति टेस्टिंग = अपराध। लिखित अनुमति के साथ सुरक्षा सुधार = Ethical Hacking।",
                    labId = "lab_scope",
                    labCommandHint = "scope --check",
                    labGoalHindi = "Virtual Lab में 'scope --check' चलाकर अधिकृत लैब सीमा (Authorized Scope) सत्यापित करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l4_1_1",
                            questionHindi = "White Hat (Ethical) Hacker और Black Hat में मुख्य अंतर क्या है?",
                            options = listOf("रंगीन कीबोर्ड", "लिखित अनुमति और सुरक्षा सुधार का उद्देश्य", "इंटरनेट स्पीड", "लैपटॉप का ब्रांड"),
                            correctIndex = 1,
                            explanationHindi = "Ethical Hacker हमेशा कानूनी अनुमति से सिस्टम की सुरक्षा मजबूत करने के लिए काम करता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L4_2",
                    levelNumber = 4,
                    titleHindi = "Lesson 2: Cyber Security Fundamentals (CIA Triad)",
                    subtitleEnglish = "Confidentiality, Integrity, Availability",
                    durationMinutes = 8,
                    xpReward = 80,
                    conceptHindi = "पूरी साइबर सुरक्षा तीन स्तंभों पर खड़ी है जिसे CIA Triad कहते हैं:\n1. Confidentiality (गोपनीयता): डेटा केवल अधिकृत व्यक्ति ही पढ़ सके (Encryption, Password)।\n2. Integrity (अखंडता): डेटा के साथ बीच में कोई छेड़छाड़ न हो (Hashing, Checksums)।\n3. Availability (उपलब्धता): सही समय पर सिस्टम और डेटा हमेशा चालू मिले (Backups, DDoS Defense)।",
                    stepByStepExampleHindi = "Step 1: पासवर्ड और एन्क्रिप्शन Confidentiality की रक्षा करते हैं।\nStep 2: SHA-256 फाइल हैश जांचना Integrity सुनिश्चित करता है कि डाउनलोड की गई फाइल बदली नहीं गई।\nStep 3: क्लाउड बैकअप Availability बचाता है।",
                    platformTipHindi = "Integrity Check: कोई भी सॉफ्टवेयर डाउनलोड करने के बाद उसका SHA-256 Hash मिलाना अच्छी आदत है।",
                    labId = "lab_sha256",
                    labCommandHint = "sha256sum app.apk",
                    labGoalHindi = "Lab Terminal में 'sha256sum app.apk' चलाकर फाइल की Integrity जांचें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l4_2_1",
                            questionHindi = "CIA Triad में 'I' (Integrity) का क्या अर्थ है?",
                            options = listOf("इंटरनेट स्पीड", "डेटा का बिना अनधिकृत बदलाव के सटीक रहना", "फ्री वाई-फाई", "स्क्रीन लॉक"),
                            correctIndex = 1,
                            explanationHindi = "Integrity सुनिश्चित करती है कि डेटा के साथ किसी ने छेड़छाड़ न की हो।"
                        )
                    )
                ),
                LessonItem(
                    id = "L4_3",
                    levelNumber = 4,
                    titleHindi = "Lesson 3: Security Testing के चरण",
                    subtitleEnglish = "Recon, Assessment & Reporting",
                    durationMinutes = 8,
                    xpReward = 80,
                    conceptHindi = "अधिकृत Security Testing (VAPT) एक व्यवस्थित प्रक्रिया है: (1) Scope & Planning, (2) Passive Reconnaissance (सार्वजनिक जानकारी समझना), (3) Vulnerability Analysis (कमजोरियां खोजना), और (4) Reporting & Remediation (सुधार के सुझाव देना)।",
                    stepByStepExampleHindi = "Step 1: हमेशा पहले Scope डॉक्यूमेंट पढ़ें।\nStep 2: अपनी वेबसाइट के सार्वजनिक SSL और Security Headers जांचें।\nStep 3: स्पष्ट रिपोर्ट लिखें जिसमें समस्या और उसका समाधान दोनों हों।",
                    platformTipHindi = "Pro Mindset: एक अच्छे सिक्योरिटी इंजीनियर की पहचान उसकी स्पष्ट रिपोर्ट और सुधार (Fix) बताने की क्षमता से होती है।",
                    labId = "lab_audit_headers",
                    labCommandHint = "audit --headers",
                    labGoalHindi = "Virtual Lab में 'audit --headers' चलाकर एक सुरक्षित सैंपल सर्वर की सुरक्षा जांच करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l4_3_1",
                            questionHindi = "Security Testing का सबसे महत्वपूर्ण अंतिम चरण क्या होता है?",
                            options = listOf("डेटा डिलीट करना", "सुधार के सुझावों के साथ स्पष्ट रिपोर्ट देना", "पासवर्ड बदलना", "टर्मिनल बंद करना"),
                            correctIndex = 1,
                            explanationHindi = "रिपोर्टिंग और Remediation ही टेस्टिंग का असली उद्देश्य है ताकि सिस्टम सुरक्षित बन सके।"
                        )
                    )
                ),
                LessonItem(
                    id = "L4_4",
                    levelNumber = 4,
                    titleHindi = "Lesson 4: Vulnerability और CVE Concepts",
                    subtitleEnglish = "Weaknesses, Patches & Updates",
                    durationMinutes = 7,
                    xpReward = 80,
                    conceptHindi = "Vulnerability किसी सॉफ्टवेयर या कॉन्फ़िगरेशन की वह कमजोरी है जिसका गलत फायदा उठाया जा सकता है। जब कोई जानी-पहचानी कमजोरी मिलती है, तो उसे एक CVE ID (Common Vulnerabilities and Exposures) मिलता है और कंपनी उसे ठीक करने के लिए Security Patch (Update) जारी करती है।",
                    stepByStepExampleHindi = "Step 1: पुराने सॉफ्टवेयर को अपडेट न करना सबसे बड़ी गलती है।\nStep 2: NVD/CVE डेटाबेस से कंपनियां अपनी लाइब्रेरी की सुरक्षा जांचती हैं।\nStep 3: Zero-Day वह कमजोरी है जिसका पैच अभी तक उपलब्ध नहीं हुआ हो।",
                    platformTipHindi = "Patching Rule: Android, Windows और सभी ब्राउज़र अपडेट तुरंत इंस्टॉल करें।",
                    labId = "lab_cve_check",
                    labCommandHint = "cve --check",
                    labGoalHindi = "Terminal में 'cve --check' चलाकर लैब पैकेज के पैच स्टेटस की जांच करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l4_4_1",
                            questionHindi = "किसी ज्ञात सॉफ्टवेयर सुरक्षा कमजोरी की पहचान संख्या को क्या कहते हैं?",
                            options = listOf("CVE ID", "HTML Tag", "CSS Class", "USB Port"),
                            correctIndex = 0,
                            explanationHindi = "CVE (Common Vulnerabilities and Exposures) हर सार्वजनिक रूप से दर्ज कमजोरी को एक यूनिक ID देता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L4_5",
                    levelNumber = 4,
                    titleHindi = "Lesson 5: Responsible Disclosure & Bug Bounty",
                    subtitleEnglish = "Legal & Ethical Reporting",
                    durationMinutes = 7,
                    xpReward = 80,
                    conceptHindi = "यदि आपको किसी कंपनी की वेबसाइट या ऐप में (Bug Bounty Program के तहत) कोई सुरक्षा बग मिलता है, तो उसे सार्वजनिक रूप से फैलाने के बजाय कंपनी की Security Team को गोपनीय रूप से बताना Responsible Disclosure कहलाता है।",
                    stepByStepExampleHindi = "Step 1: कंपनी के 'security.txt' या आधिकारिक Bug Bounty पेज (जैसे HackerOne/Bugcrowd) के नियम पढ़ें।\nStep 2: कभी भी दूसरे यूज़र का डेटा न खोलें; न्यूनतम Proof-of-Concept ही दिखाएं।\nStep 3: कंपनी को बग ठीक करने का पर्याप्त समय दें।",
                    platformTipHindi = "Career Path: Bug Bounty और Security Analyst बनने के लिए Responsible Disclosure सबसे बड़ा गुण है।",
                    labId = "lab_security_txt",
                    labCommandHint = "cat security.txt",
                    labGoalHindi = "Lab Terminal में 'cat security.txt' चलाकर एक आधिकारिक बग रिपोर्टिंग नीति पढ़ें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l4_5_1",
                            questionHindi = "Responsible Disclosure का सही तरीका क्या है?",
                            options = listOf("बग को सोशल मीडिया पर लीक करना", "कंपनी की सिक्योरिटी टीम को निजी तौर पर रिपोर्ट करना", "डेटा डाउनलोड करना", "अनदेखा करना"),
                            correctIndex = 1,
                            explanationHindi = "जिम्मेदार रिपोर्टिंग में बग की जानकारी सीधे और गोपनीय रूप से संबंधित कंपनी को दी जाती है।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 5,
            titleEnglish = "WEB SECURITY",
            titleHindi = "वेब सुरक्षा और कोडिंग",
            badgeLabel = "Level 5 • वेब सुरक्षा",
            descriptionHindi = "HTML/JS, Website Security, SQL Injection व XSS से बचाव और Secure Coding।",
            lessons = listOf(
                LessonItem(
                    id = "L5_1",
                    levelNumber = 5,
                    titleHindi = "Lesson 1: HTML और JavaScript की नींव",
                    subtitleEnglish = "Client-Side Web Mechanics",
                    durationMinutes = 7,
                    xpReward = 90,
                    conceptHindi = "HTML वेबपेज का ढांचा बनाता है, CSS उसे सुंदर दिखाता है, और JavaScript ब्राउज़र में लॉजिक चलाती है। सुरक्षा की दृष्टि से याद रखें: ब्राउज़र में चलने वाला कोड यूज़र देख सकता है, इसलिए कभी भी पासवर्ड या गुप्त API Key फ्रंटएंड JavaScript में न रखें!",
                    stepByStepExampleHindi = "Step 1: याद रखें Client-side validation सिर्फ सुविधा के लिए है।\nStep 2: असली सुरक्षा जांच हमेशा Server-side पर होनी चाहिए।\nStep 3: ब्राउज़र की DevTools केवल अपनी वेबसाइट डिबग करने के लिए उपयोग करें।",
                    platformTipHindi = "Developer Rule: फ्रंटएंड कोड पर कभी भी सुरक्षा का पूरा भरोसा न करें — सर्वर पर दोबारा जांच जरूर करें।",
                    labId = "lab_web_inspect",
                    labCommandHint = "audit --headers",
                    labGoalHindi = "Terminal में 'audit --headers' चलाकर देखें कि वेबसाइट पर कौन-से सुरक्षा हेडर मौजूद हैं।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l5_1_1",
                            questionHindi = "गोपनीय डेटा और असली सुरक्षा जांच (Validation) हमेशा कहाँ होनी चाहिए?",
                            options = listOf("केवल HTML में", "Server-Side (बैकएंड) पर", "CSS फाइल में", "इमेज के नाम में"),
                            correctIndex = 1,
                            explanationHindi = "Client-side कोड बदला जा सकता है, इसलिए असली सुरक्षा जांच हमेशा Server-Side पर होती है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L5_2",
                    levelNumber = 5,
                    titleHindi = "Lesson 2: Website Security & Sessions",
                    subtitleEnglish = "Cookies, Tokens & Headers",
                    durationMinutes = 8,
                    xpReward = 90,
                    conceptHindi = "जब आप किसी वेबसाइट में लॉगिन करते हैं, तो सर्वर आपको एक Session Cookie या Token देता है। अगर कुकी पर 'HttpOnly' और 'Secure' फ्लैग नहीं हैं, तो वह चोरी होने के खतरे में आ सकती है।",
                    stepByStepExampleHindi = "Step 1: कुकी सेट करते समय HttpOnly=true रखें ताकि JavaScript उसे न पढ़ सके।\nStep 2: Secure=true रखें ताकि कुकी सिर्फ HTTPS पर जाए।\nStep 3: SameSite=Strict/Lax सेट करें।",
                    platformTipHindi = "Defense Tip: पब्लिक कंप्यूटर पर काम के बाद हमेशा Log Out जरूर करें।",
                    labId = "lab_headers_cookie",
                    labCommandHint = "curl -I https://lab.local",
                    labGoalHindi = "Lab Terminal में 'curl -I https://lab.local' से सुरक्षा हेडर और कुकी नीतियों का अभ्यास करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l5_2_1",
                            questionHindi = "Session Cookie को JavaScript के जरिए पढ़े जाने से कौन-सा फ्लैग बचाता है?",
                            options = listOf("HttpOnly", "AutoPlay", "Bold", "Hidden"),
                            correctIndex = 0,
                            explanationHindi = "HttpOnly फ्लैग ब्राउज़र की JavaScript को कुकी पढ़ने से रोकता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L5_3",
                    levelNumber = 5,
                    titleHindi = "Lesson 3: SQL Injection Concepts & Defense",
                    subtitleEnglish = "Parameterized Queries",
                    durationMinutes = 9,
                    xpReward = 90,
                    conceptHindi = "SQL Injection तब होता है जब कोई वेबसाइट यूज़र के इनपुट को सीधे डेटाबेस कमांड (SQL Query) में जोड़ देती है बिना यह जांचे कि उसमें कोड तो नहीं है। इससे डेटाबेस को गलत निर्देश मिल सकते हैं।\n\nबचाव (Defense): हमेशा Parameterized Queries / Prepared Statements का उपयोग करें ताकि यूज़र का इनपुट कभी SQL कोड न बन सके।",
                    stepByStepExampleHindi = "असुरक्षित: \"SELECT * FROM users WHERE name = '\" + input + \"'\"\nसुरक्षित (Prepared Statement): \"SELECT * FROM users WHERE name = ?\"\nStep: हमेशा ? प्लेसहोल्डर और ORM (जैसे Room/Prisma) का इस्तेमाल करें।",
                    platformTipHindi = "Secure Code: String जोड़कर SQL Query बनाना बंद करें; हमेशा Prepared Statements अपनाएं।",
                    labId = "lab_sqli_defend",
                    labCommandHint = "defend --sqli",
                    labGoalHindi = "Virtual Lab में 'defend --sqli' चलाकर सुरक्षित और असुरक्षित SQL क्वेरी की तुलना देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l5_3_1",
                            questionHindi = "SQL Injection को रोकने का सबसे भरोसेमंद तरीका क्या है?",
                            options = listOf("लॉगिन पेज हटाना", "Parameterized Queries / Prepared Statements का उपयोग", "बड़ा फॉन्ट रखना", "पासवर्ड छोटा रखना"),
                            correctIndex = 1,
                            explanationHindi = "Prepared Statements यूज़र इनपुट को डेटा मानते हैं, कोड नहीं — जिससे SQL Injection असंभव हो जाता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L5_4",
                    levelNumber = 5,
                    titleHindi = "Lesson 4: XSS (Cross-Site Scripting) & Defense",
                    subtitleEnglish = "Sanitization & CSP",
                    durationMinutes = 8,
                    xpReward = 90,
                    conceptHindi = "XSS तब होता है जब वेबसाइट किसी यूज़र के दिए गए टेक्स्ट को बिना साफ किए (Sanitize किए) सीधे वेबपेज पर दिखा देती है, जिससे अनचाही स्क्रिप्ट चल सकती है।\n\nबचाव: (1) Output Encoding/Escaping करें, (2) Content-Security-Policy (CSP) हेडर लगाएं, (3) HttpOnly कुकी इस्तेमाल करें।",
                    stepByStepExampleHindi = "Step 1: यूज़र के नाम या कमेंट को दिखाते समय '<' और '>' जैसे चिह्नों को एन्कोड करें।\nStep 2: आधुनिक फ्रेमवर्क (जैसे Jetpack Compose या React) डिफ़ॉल्ट रूप से टेक्स्ट को सुरक्षित रखते हैं।\nStep 3: सर्वर पर CSP हेडर जोड़ें।",
                    platformTipHindi = "Web Defense: कभी भी यूज़र इनपुट को बिना Escape किए HTML में सीधे न डालें।",
                    labId = "lab_xss_defend",
                    labCommandHint = "defend --xss",
                    labGoalHindi = "Lab Terminal में 'defend --xss' चलाकर Input Escaping और CSP सिमुलेशन देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l5_4_1",
                            questionHindi = "XSS से बचाव के लिए कौन-सा HTTP हेडर मदद करता है?",
                            options = listOf("Content-Security-Policy (CSP)", "Font-Size", "Background-Color", "Cache-Control"),
                            correctIndex = 0,
                            explanationHindi = "Content-Security-Policy (CSP) तय करता है कि पेज पर कौन-सी स्क्रिप्ट चल सकती है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L5_5",
                    levelNumber = 5,
                    titleHindi = "Lesson 5: Secure Coding & OWASP Top 10",
                    subtitleEnglish = "Defense by Design",
                    durationMinutes = 8,
                    xpReward = 90,
                    conceptHindi = "OWASP Top 10 दुनिया की सबसे आम वेब सुरक्षा कमजोरियों की सूची है, जैसे Broken Access Control, Cryptographic Failures और Injection। Secure Coding का मतलब है शुरुआत से ही इनपुट जांचना, पासवर्ड को Bcrypt/Argon2 से Hash करना और कम से कम अधिकार (Least Privilege) देना।",
                    stepByStepExampleHindi = "Step 1: डेटाबेस में पासवर्ड कभी Plain Text में सेव न करें — हमेशा Strong Hash + Salt रखें।\nStep 2: हर API एंडपॉइंट पर जांचें कि यूज़र के पास उस डेटा को देखने का अधिकार है या नहीं।\nStep 3: अपनी लाइब्रेरी को अपडेट रखें।",
                    platformTipHindi = "Best Practice: Code लिखते समय 'Zero Trust' अपनाएं — हर रिक्वेस्ट को पहले सत्यापित करें।",
                    labId = "lab_owasp",
                    labCommandHint = "owasp --top10",
                    labGoalHindi = "Practice Terminal में 'owasp --top10' चलाकर मुख्य वेब सुरक्षा नियमों की सूची देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l5_5_1",
                            questionHindi = "डेटाबेस में यूज़र के पासवर्ड किस रूप में स्टोर होने चाहिए?",
                            options = listOf("Plain Text में", "Strong Hash (जैसे Argon2/Bcrypt) के रूप में", "कमेंट में", "URL में"),
                            correctIndex = 1,
                            explanationHindi = "पासवर्ड हमेशा मजबूत क्रिप्टोग्राफिक Hash के रूप में ही सेव होने चाहिए।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 6,
            titleEnglish = "ANDROID SECURITY",
            titleHindi = "एंड्रॉइड मोबाइल सुरक्षा",
            badgeLabel = "Level 6 • एंड्रॉइड",
            descriptionHindi = "Android Sandbox, App Permissions, APK Structure और Mobile Security Testing।",
            lessons = listOf(
                LessonItem(
                    id = "L6_1",
                    levelNumber = 6,
                    titleHindi = "Lesson 1: Android Security Architecture",
                    subtitleEnglish = "App Sandboxing & Play Protect",
                    durationMinutes = 7,
                    xpReward = 100,
                    conceptHindi = "Android में हर ऐप एक अलग Linux User ID के रूप में अपने 'Sandbox' (बंद डिब्बे) में चलता है। इसका मतलब है कि एक ऐप दूसरे ऐप का निजी डेटा बिना अनुमति नहीं पढ़ सकता। इसके अलावा Google Play Protect ऐप्स को खतरनाक व्यवहार के लिए स्कैन करता है।",
                    stepByStepExampleHindi = "Step 1: अपने फोन में Google Play Protect हमेशा ऑन रखें।\nStep 2: अनजान वेबसाइटों से APK इंस्टॉल (Sideloading) करने से बचें।\nStep 3: स्क्रीन लॉक और डिवाइस एन्क्रिप्शन सक्रिय रखें।",
                    platformTipHindi = "Android Defense: अज्ञात स्रोतों से ऐप इंस्टॉल करना सबसे बड़ा मोबाइल रिस्क है।",
                    labId = "lab_android_sec",
                    labCommandHint = "android --sandbox",
                    labGoalHindi = "Terminal में 'android --sandbox' चलाकर Android ऐप आइसोलेशन मॉडल देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l6_1_1",
                            questionHindi = "Android में 'App Sandboxing' का मुख्य लाभ क्या है?",
                            options = listOf("बैटरी जल्दी खत्म करना", "हर ऐप को अलग रखकर डेटा चोरी से बचाना", "इंटरनेट बंद करना", "स्क्रीन बड़ी करना"),
                            correctIndex = 1,
                            explanationHindi = "App Sandboxing हर ऐप के डेटा और मेमोरी को दूसरे ऐप्स से अलग (Isolate) रखता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L6_2",
                    levelNumber = 6,
                    titleHindi = "Lesson 2: App Permissions और Privacy",
                    subtitleEnglish = "Least Privilege on Mobile",
                    durationMinutes = 7,
                    xpReward = 100,
                    conceptHindi = "जब कोई टॉर्च (Flashlight) ऐप आपसे Contacts, Location या Camera की परमिशन मांगे, तो सावधान हो जाएं! इसे Over-privileged ऐप कहते हैं। 'Least Privilege' का नियम कहता है कि ऐप को केवल वही परमिशन दें जो उसके काम के लिए सचमुच जरूरी हो।",
                    stepByStepExampleHindi = "Step 1: Android Settings → Privacy → Permission Manager खोलें।\nStep 2: जांचें कि किन ऐप्स के पास Location, Microphone और Camera का एक्सेस है।\nStep 3: लोकेशन के लिए 'While using the app' विकल्प चुनें।",
                    platformTipHindi = "Privacy Audit: महीने में एक बार अपने फोन के Permission Manager की जांच जरूर करें।",
                    labId = "lab_perms",
                    labCommandHint = "apk --permissions",
                    labGoalHindi = "Lab Terminal में 'apk --permissions' चलाकर एक सुरक्षित ऐप मेनिफेस्ट का विश्लेषण करें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l6_2_1",
                            questionHindi = "यदि एक साधारण कैलकुलेटर ऐप आपके Contacts और SMS की परमिशन मांगे, तो आपको क्या करना चाहिए?",
                            options = listOf("तुरंत Allow कर देना चाहिए", "Deny करना और ऐप की विश्वसनीयता जांचना चाहिए", "फोन रीस्टार्ट करना चाहिए", "बैटरी बदलनी चाहिए"),
                            correctIndex = 1,
                            explanationHindi = "अनावश्यक परमिशन मांगने वाले ऐप्स प्राइवेसी के लिए खतरा हो सकते हैं; हमेशा केवल जरूरी परमिशन ही दें।"
                        )
                    )
                ),
                LessonItem(
                    id = "L6_3",
                    levelNumber = 6,
                    titleHindi = "Lesson 3: APK Structure की समझ",
                    subtitleEnglish = "Manifest, DEX & Resources",
                    durationMinutes = 8,
                    xpReward = 100,
                    conceptHindi = "Android APK असल में एक ZIP आर्काइव होता है जिसमें ये मुख्य हिस्से होते हैं:\n• AndroidManifest.xml: ऐप का नाम, परमिशन और मुख्य स्क्रीन।\n• classes.dex: कंपाइल किया हुआ Kotlin/Java कोड।\n• res/: इमेज, लेआउट और टेक्स्ट स्ट्रिंग्स।\n• META-INF/: डिजिटल सिग्नेचर जो साबित करता है कि APK से छेड़छाड़ नहीं हुई।",
                    stepByStepExampleHindi = "Step 1: डेवलपर रिलीज़ के समय ProGuard/R8 से कोड सुरक्षित और छोटा करते हैं।\nStep 2: कभी भी Android कोड में API Keys हार्डकोड नहीं करनी चाहिए।\nStep 3: Digital Signature बदलते ही Play Store अपडेट रोक देता है।",
                    platformTipHindi = "Dev Security: हमेशा BuildConfig / सुरक्षित स्टोरेज का इस्तेमाल करें, कोड में सीक्रेट कीज़ न लिखें।",
                    labId = "lab_apk_struct",
                    labCommandHint = "apk --structure",
                    labGoalHindi = "Virtual Lab में 'apk --structure' चलाकर सैंपल APK फाइल के हिस्से देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l6_3_1",
                            questionHindi = "APK के किस हिस्से में ऐप की Permissions और Activities दर्ज होती हैं?",
                            options = listOf("AndroidManifest.xml", "res/font", "README.md", "icon.png"),
                            correctIndex = 0,
                            explanationHindi = "AndroidManifest.xml में ऐप के घटक, पैकेज नाम और सभी Permissions घोषित होती हैं।"
                        )
                    )
                ),
                LessonItem(
                    id = "L6_4",
                    levelNumber = 6,
                    titleHindi = "Lesson 4: Mobile Security Testing (OWASP MASVS)",
                    subtitleEnglish = "Auditing Your Own Apps",
                    durationMinutes = 8,
                    xpReward = 100,
                    conceptHindi = "Mobile Security Testing में डेवलपर अपने खुद के ऐप की जांच करते हैं: क्या डेटा एन्क्रिप्टेड है? क्या नेटवर्क कॉल HTTPS पर हैं? क्या बैकएंड पर सही Authentication और Security Rules लागू हैं?",
                    stepByStepExampleHindi = "Step 1: Network Security Config से Cleartext HTTP ट्रैफिक बंद करें।\nStep 2: Android Keystore से संवेदनशील टोकन एन्क्रिप्ट करें।\nStep 3: Firebase/Backend Security Rules को टेस्ट करें।",
                    platformTipHindi = "Pro Tip: केवल अपनी बनाई या अधिकृत ऐप्स पर ही Security Audit अभ्यास करें।",
                    labId = "lab_masvs",
                    labCommandHint = "masvs --checklist",
                    labGoalHindi = "Practice Terminal में 'masvs --checklist' चलाकर मोबाइल सुरक्षा ऑडिट चेकलिस्ट देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l6_4_1",
                            questionHindi = "मोबाइल ऐप सुरक्षा जांच के लिए अंतरराष्ट्रीय मानक कौन-सा है?",
                            options = listOf("OWASP MASVS", "JPEG", "MP3", "HDMI"),
                            correctIndex = 0,
                            explanationHindi = "OWASP MASVS (Mobile Application Security Verification Standard) मोबाइल सुरक्षा का प्रमुख मानक है।"
                        )
                    )
                )
            )
        ),
        CourseLevel(
            levelNumber = 7,
            titleEnglish = "ADVANCED CYBER SECURITY",
            titleHindi = "एडवांस्ड साइबर सुरक्षा",
            badgeLabel = "Level 7 • एक्सपर्ट",
            descriptionHindi = "Network Defense, Malware Awareness, Phishing से बचाव, Digital Forensics और Security Auditing।",
            lessons = listOf(
                LessonItem(
                    id = "L7_1",
                    levelNumber = 7,
                    titleHindi = "Lesson 1: Network Defense (Firewall, IDS & IPS)",
                    subtitleEnglish = "Blue Team Shielding",
                    durationMinutes = 8,
                    xpReward = 120,
                    conceptHindi = "Blue Team का काम नेटवर्क की रक्षा करना होता है। Firewall नियमों के आधार पर ट्रैफिक को Allow या Block करती है। IDS (Intrusion Detection System) संदिग्ध गतिविधि देखकर अलर्ट भेजता है, जबकि IPS (Intrusion Prevention System) उसे तुरंत ब्लॉक भी कर देता है।",
                    stepByStepExampleHindi = "Step 1: Windows Defender Firewall को हमेशा Private और Public दोनों प्रोफाइल पर ऑन रखें।\nStep 2: Zero Trust नियम अपनाएं — डिफ़ॉल्ट रूप से अनचाहा इनबाउंड ट्रैफिक बंद रखें।\nStep 3: नेटवर्क लॉग्स की नियमित निगरानी करें।",
                    platformTipHindi = "Blue Team Rule: रोकथाम (Prevention) और निगरानी (Monitoring) साथ-साथ चलते हैं।",
                    labId = "lab_firewall",
                    labCommandHint = "firewall --status",
                    labGoalHindi = "Virtual Lab में 'firewall --status' चलाकर सुरक्षा नियम और पैकेट फिल्टरिंग देखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l7_1_1",
                            questionHindi = "IDS और IPS में मुख्य अंतर क्या है?",
                            options = listOf("IDS सिर्फ अलर्ट देता है, जबकि IPS हमले को सक्रिय रूप से ब्लॉक भी करता है", "दोनों वीडियो प्लेयर हैं", "IDS हार्डवेयर है और IPS चार्जर", "कोई अंतर नहीं"),
                            correctIndex = 0,
                            explanationHindi = "IDS संदिग्ध गतिविधि का पता लगाकर अलर्ट करता है, और IPS उसे रोकने (Block) की कार्रवाई करता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L7_2",
                    levelNumber = 7,
                    titleHindi = "Lesson 2: Malware Awareness और Ransomware Defense",
                    subtitleEnglish = "Recognition & Protection",
                    durationMinutes = 8,
                    xpReward = 120,
                    conceptHindi = "Malware (Malicious Software) में Trojan, Ransomware, Spyware और Adware शामिल हैं। Ransomware आपकी फाइलों को लॉक (Encrypt) कर देता है। हम कभी भी मालवेयर बनाना नहीं सीखते — बल्कि यह सीखते हैं कि इससे अपने सिस्टम को कैसे बचाया जाए।",
                    stepByStepExampleHindi = "Step 1: 3-2-1 Backup नियम अपनाएं (3 कॉपी, 2 अलग माध्यम, 1 ऑफलाइन/क्लाउड बैकअप)।\nStep 2: क्रैक किए हुए सॉफ्टवेयर या पाइरेटेड ऐप्स कभी डाउनलोड न करें — ये ट्रोजन का सबसे बड़ा स्रोत हैं।\nStep 3: अनजान ईमेल अटैचमेंट (.zip, .exe, .apk) न खोलें।",
                    platformTipHindi = "Defense Habit: ऑफलाइन/क्लाउड बैकअप Ransomware से सबसे मजबूत सुरक्षा है।",
                    labId = "lab_malware_def",
                    labCommandHint = "scan --hash",
                    labGoalHindi = "Terminal में 'scan --hash' चलाकर देखें कि एंटीवायरस फाइल हैश की जांच कैसे करता है।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l7_2_1",
                            questionHindi = "Ransomware के नुकसान से बचने का सबसे कारगर उपाय क्या है?",
                            options = listOf("ऑफलाइन और क्लाउड में नियमित बैकअप रखना", "फायरवॉल बंद करना", "क्रैक्ड ऐप्स चलाना", "पासवर्ड 1234 रखना"),
                            correctIndex = 0,
                            explanationHindi = "नियमित सुरक्षित बैकअप होने पर आप बिना किसी फिरौती के अपना डेटा वापस पा सकते हैं।"
                        )
                    )
                ),
                LessonItem(
                    id = "L7_3",
                    levelNumber = 7,
                    titleHindi = "Lesson 3: Phishing Prevention (फ़िशिंग से सुरक्षा)",
                    subtitleEnglish = "Spotting Fake Links & MFA",
                    durationMinutes = 7,
                    xpReward = 120,
                    conceptHindi = "Phishing में हमलावर नकली ईमेल, SMS या वेबसाइट बनाकर यूज़र से उसका पासवर्ड या OTP लेने की कोशिश करते हैं (जैसे 'bank-verify-login.xyz' जैसा मिलता-जुलता डोमेन)।",
                    stepByStepExampleHindi = "Step 1: लिंक पर क्लिक करने से पहले असली Domain Name ध्यान से पढ़ें।\nStep 2: 'तुरंत अकाउंट बंद हो जाएगा' जैसे डर या लालच वाले मैसेज से सावधान रहें।\nStep 3: हर जरूरी अकाउंट पर 2FA / Authenticator App या Passkey चालू करें।",
                    platformTipHindi = "Anti-Phishing Shield: FIDO2 Passkey या Authenticator App साधारण SMS OTP से भी ज्यादा सुरक्षित हैं।",
                    labId = "lab_phish_check",
                    labCommandHint = "phish --analyze",
                    labGoalHindi = "Lab Terminal में 'phish --analyze' चलाकर नकली और असली URL की पहचान करना सीखें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l7_3_1",
                            questionHindi = "Phishing से अकाउंट बचाने के लिए सबसे मजबूत सुरक्षा परत क्या है?",
                            options = listOf("2FA / MFA (Passkey या Authenticator)", "एक ही पासवर्ड हर जगह रखना", "लिंक पर तुरंत क्लिक करना", "लॉगिन नाम छोटा रखना"),
                            correctIndex = 0,
                            explanationHindi = "Multi-Factor Authentication (2FA/Passkey) पासवर्ड लीक होने पर भी अकाउंट को सुरक्षित रखता है।"
                        )
                    )
                ),
                LessonItem(
                    id = "L7_4",
                    levelNumber = 7,
                    titleHindi = "Lesson 4: Digital Forensics Basics",
                    subtitleEnglish = "Logs, Evidence & Timelines",
                    durationMinutes = 8,
                    xpReward = 120,
                    conceptHindi = "किसी सुरक्षा घटना (Security Incident) के बाद यह पता लगाना कि 'क्या हुआ, कब हुआ और कैसे हुआ' — इसे Digital Forensics कहते हैं। इसमें सिस्टम लॉग्स, ब्राउज़र हिस्ट्री, और फाइल हैश का वैज्ञानिक तरीके से विश्लेषण किया जाता है ताकि सबूत सुरक्षित रहें।",
                    stepByStepExampleHindi = "Step 1: पहले सबूत (Disk/Logs) की एक Read-Only कॉपी और Hash बनाएं (Chain of Custody)।\nStep 2: Event Viewer (Windows) या /var/log/auth.log (Linux) में असफल लॉगिन प्रयासों का समय देखें।\nStep 3: टाइमस्टैम्प को UTC समय में मिलाएं।",
                    platformTipHindi = "Forensics Rule: असली सबूत पर कभी सीधे बदलाव न करें; हमेशा उसकी सत्यापित कॉपी पर जांच करें।",
                    labId = "lab_forensics",
                    labCommandHint = "forensics --timeline",
                    labGoalHindi = "Practice Terminal में 'forensics --timeline' चलाकर सैंपल घटना की टाइमलाइन जांचें।",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l7_4_1",
                            questionHindi = "Digital Forensics जांच के दौरान असली डेटा की कॉपी और Hash क्यों बनाया जाता है?",
                            options = listOf("डेटा डिलीट करने के लिए", "सबूत की Integrity (अखंडता) साबित करने के लिए", "इंटरनेट तेज़ करने के लिए", "फाइल छोटी करने के लिए"),
                            correctIndex = 1,
                            explanationHindi = "Hash यह प्रमाणित करता है कि जांच के दौरान सबूत के साथ कोई बदलाव नहीं हुआ।"
                        )
                    )
                ),
                LessonItem(
                    id = "L7_5",
                    levelNumber = 7,
                    titleHindi = "Lesson 5: Security Auditing और Cyber Career",
                    subtitleEnglish = "Hardening & Next Steps",
                    durationMinutes = 8,
                    xpReward = 150,
                    conceptHindi = "बधाई हो! आप Level 7 के अंतिम पाठ तक पहुंच गए हैं। Security Auditing का अर्थ है किसी सिस्टम की पूरी सुरक्षा जांच कर यह सुनिश्चित करना कि सभी नियम, अपडेट, बैकअप और एक्सेस कंट्रोल सही हैं।\n\nअब आप अधिकृत प्लेटफॉर्म्स (जैसे TryHackMe, Hack The Box, PortSwigger Web Security Academy) और CompTIA Security+ / eJPT जैसे सर्टिफिकेशन की दिशा में आगे बढ़ सकते हैं।",
                    stepByStepExampleHindi = "Step 1: OS और सभी ऐप्स अपडेट हैं — जांचें।\nStep 2: Strong Passwords + 2FA चालू है — जांचें।\nStep 3: Firewall, Backup और Least Privilege लागू है — जांचें।",
                    platformTipHindi = "Hacking Master Motto: ज्ञान का उपयोग हमेशा सुरक्षा, नैतिकता और निर्माण के लिए करें!",
                    labId = "lab_audit_final",
                    labCommandHint = "audit --full",
                    labGoalHindi = "Virtual Lab में 'audit --full' चलाकर अपना फाइनल ग्रेजुएशन सिक्योरिटी ऑडिट पूरा करें!",
                    quiz = listOf(
                        QuizQuestion(
                            id = "q_l7_5_1",
                            questionHindi = "एक Ethical Hacker का मुख्य मिशन क्या है?",
                            options = listOf("सिस्टम की कमजोरियां वैध तरीके से ढूंढकर उन्हें सुरक्षित बनाना", "अवैध पहुंच बनाना", "डेटा बेचना", "दूसरों को परेशान करना"),
                            correctIndex = 0,
                            explanationHindi = "Ethical Hacker वैध और नैतिक तरीके से सिस्टम्स की रक्षा और सुरक्षा को मजबूत करता है।"
                        )
                    )
                )
            )
        )
    )

    val safeLabs: List<SafeLabChallenge> = levels.flatMap { level ->
        level.lessons.map { lesson ->
            SafeLabChallenge(
                id = lesson.labId,
                levelNumber = level.levelNumber,
                titleHindi = lesson.titleHindi,
                scenarioHindi = lesson.labGoalHindi,
                targetCommand = lesson.labCommandHint,
                xpReward = 35,
                hintHindi = "टर्मिनल में '${lesson.labCommandHint}' टाइप करें और Enter दबाएं।"
            )
        }
    }

    fun getLessonById(lessonId: String): LessonItem? =
        levels.asSequence().flatMap { it.lessons.asSequence() }.firstOrNull { it.id == lessonId }

    fun getAllQuizzes(): List<QuizQuestion> =
        levels.flatMap { it.lessons }.flatMap { it.quiz }
}
