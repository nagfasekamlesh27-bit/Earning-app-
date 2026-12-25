package com.example.model

import android.net.Uri
import androidx.annotation.StringRes
import com.example.R

const val WHATSAPP_PHONE_NUMBER = "919527758020"
const val COUNTDOWN_INITIAL_SECONDS = 14 * 60 + 59 // 14:59

enum class AppTab(@param:StringRes val labelRes: Int) {
    HOME(R.string.nav_home),
    CALCULATOR(R.string.nav_calculator),
    QUIZ(R.string.nav_quiz),
    BENEFITS(R.string.nav_benefits)
}

enum class SkillLevel(
    @param:StringRes val labelRes: Int,
    val multiplier: Int,
    val badgeText: String
) {
    BEGINNER(R.string.calc_skill_beginner, 7500, "स्टार्टर"),
    INTERMEDIATE(R.string.calc_skill_intermediate, 14500, "ग्रोथ"),
    PRO(R.string.calc_skill_pro, 24000, "प्रो")
}

enum class QuizStatus(
    val value: String,
    @param:StringRes val labelRes: Int,
    val isEmeraldAccent: Boolean
) {
    STUDENT("छात्र", R.string.quiz_status_student, true),
    JOB("नौकरीपेशा", R.string.quiz_status_job, false),
    HOMEMAKER("गृहिणी", R.string.quiz_status_homemaker, true),
    BUSINESS("बिज़नेस", R.string.quiz_status_business, false)
}

enum class IncomeGoal(
    val value: String,
    @param:StringRes val labelRes: Int,
    val recommendedHours: Int,
    val recommendedSkill: SkillLevel
) {
    GOAL_1("₹15,000 - ₹30,000", R.string.quiz_goal_1, 2, SkillLevel.BEGINNER),
    GOAL_2("₹50,000+", R.string.quiz_goal_2, 4, SkillLevel.INTERMEDIATE),
    GOAL_3("₹1 लाख+", R.string.quiz_goal_3, 5, SkillLevel.PRO)
}

data class IndianStateOption(
    val hindiValue: String,
    val displayLabel: String
)

val IndianStates: List<IndianStateOption> = listOf(
    IndianStateOption("मध्य प्रदेश", "मध्य प्रदेश (Madhya Pradesh)"),
    IndianStateOption("उत्तर प्रदेश", "उत्तर प्रदेश (Uttar Pradesh)"),
    IndianStateOption("महाराष्ट्र", "महाराष्ट्र (Maharashtra)"),
    IndianStateOption("दिल्ली", "दिल्ली (Delhi)"),
    IndianStateOption("राजस्थान", "राजस्थान (Rajasthan)"),
    IndianStateOption("बिहार", "बिहार (Bihar)"),
    IndianStateOption("गुजरात", "गुजरात (Gujarat)"),
    IndianStateOption("हरियाणा", "हरियाणा (Haryana)"),
    IndianStateOption("पंजाब", "पंजाब (Punjab)"),
    IndianStateOption("उत्तराखंड", "उत्तराखंड (Uttarakhand)"),
    IndianStateOption("झारखंड", "झारखंड (Jharkhand)"),
    IndianStateOption("छत्तीसगढ़", "छत्तीसगढ़ (Chhattisgarh)"),
    IndianStateOption("पश्चिम बंगाल", "पश्चिम बंगाल (West Bengal)"),
    IndianStateOption("हिमाचल प्रदेश", "हिमाचल प्रदेश (Himachal Pradesh)"),
    IndianStateOption("जम्मू और कश्मीर", "जम्मू और कश्मीर (Jammu & Kashmir)"),
    IndianStateOption("कर्नाटक", "कर्नाटक (Karnataka)"),
    IndianStateOption("तमिलनाडु", "तमिलनाडु (Tamil Nadu)"),
    IndianStateOption("तेलंगाना", "तेलंगाना (Telangana)"),
    IndianStateOption("आंध्र प्रदेश", "आंध्र प्रदेश (Andhra Pradesh)"),
    IndianStateOption("केरल", "केरल (Kerala)"),
    IndianStateOption("ओडिशा", "ओडिशा (Odisha)"),
    IndianStateOption("असम", "असम (Assam)"),
    IndianStateOption("गोवा", "गोवा (Goa)"),
    IndianStateOption("चंडीगढ़", "चंडीगढ़ (Chandigarh)"),
    IndianStateOption("अन्य राज्य/केंद्र शासित प्रदेश", "अन्य राज्य / केंद्र शासित प्रदेश")
)

data class TestimonialItem(
    val initial: String,
    val name: String,
    val location: String,
    val quote: String,
    val isEmerald: Boolean
)

val CommunityTestimonials: List<TestimonialItem> = listOf(
    TestimonialItem(
        initial = "आ",
        name = "आकाश वर्मा",
        location = "भोपाल, मध्य प्रदेश",
        quote = "\"मुझे पहले लीड जनरेशन समझ नहीं आता था। अर्निंग कोड के रेडी-टू-यूज़ कंटेंट और रोडमैप से अब मेरी पढ़ाई के साथ अच्छी पॉकेट मनी निकल आती है।\"",
        isEmerald = true
    ),
    TestimonialItem(
        initial = "ने",
        name = "नेहा जोशी",
        location = "पुणे, महाराष्ट्र",
        quote = "\"घर संभालने के बाद रोज़ 2 घंटे फ़ोन पर काम करके सीखना बहुत आसान रहा। डेली WhatsApp सपोर्ट की वजह से कभी कोई दिक्कत नहीं आई।\"",
        isEmerald = false
    ),
    TestimonialItem(
        initial = "वि",
        name = "विकास सिंह",
        location = "पटना, बिहार",
        quote = "\"मेरी प्राइवेट जॉब के साथ एक्स्ट्रा इनकम शुरू करने का यह सबसे सही तरीका लगा। सब कुछ बिल्कुल साफ और हिंदी में समझाया गया है।\"",
        isEmerald = true
    )
)

data class LeadSubmission(
    val name: String,
    val phone: String,
    val email: String,
    val state: String,
    val status: String,
    val goal: String
)

data class RoadmapStep(
    val stepNumber: String,
    val title: String,
    val detail: String
)

fun buildPersonalizedRoadmap(status: String, goal: String): List<RoadmapStep> {
    val dailyTime = when (status) {
        "छात्र" -> "पढ़ाई के बाद रोज़ाना 1.5 - 2 घंटे"
        "गृहिणी" -> "घर के काम के बाद दोपहर 2 घंटे"
        "नौकरीपेशा" -> "ऑफिस के बाद शाम 2 घंटे"
        else -> "अपनी दिनचर्या के अनुसार 2 घंटे"
    }
    return listOf(
        RoadmapStep(
            stepNumber = "01",
            title = "फ्री लाइव मास्टरक्लास जॉइन करें",
            detail = "पूरा अफिलिएट सिस्टम, हाई-कमीशन मॉडल और सही शुरुआत की रणनीति समझें।"
        ),
        RoadmapStep(
            stepNumber = "02",
            title = "प्रोफ़ाइल और डिजिटल टूल्स सेटअप",
            detail = "$dailyTime देकर अपना स्मार्टफोन लीड-रेडी सिस्टम तैयार करें।"
        ),
        RoadmapStep(
            stepNumber = "03",
            title = "रेडी-टू-यूज़ कंटेंट से लीड जनरेशन",
            detail = "तैयार पोस्ट, रील्स स्क्रिप्ट और WhatsApp टेम्पलेट्स से रोज़ाना लीड्स पाएं।"
        ),
        RoadmapStep(
            stepNumber = "04",
            title = "लक्ष्य की ओर नियमित कन्वर्ज़न",
            detail = "डेली मेंटरशिप सपोर्ट के साथ $goal के मासिक लक्ष्य को चरणबद्ध तरीके से आगे बढ़ाएं।"
        )
    )
}

fun formatIndianRupees(amount: Int): String {
    val str = amount.toString()
    if (str.length <= 3) return "₹$str"
    val lastThree = str.takeLast(3)
    val rest = str.dropLast(3)
    val formattedRest = rest.reversed().chunked(2).joinToString(",").reversed()
    return "₹$formattedRest,$lastThree"
}

fun buildGeneralWhatsAppUrl(): String {
    val message = "Namaste Earning Code! Mujhe Affiliate Marketing ki jankari chahiye."
    return "https://wa.me/$WHATSAPP_PHONE_NUMBER?text=${Uri.encode(message)}"
}

fun buildLeadWhatsAppUrl(lead: LeadSubmission): String {
    val message = "Namaste Earning Code! Mera naam ${lead.name} hai.\n" +
        "Email: ${lead.email}\n" +
        "State: ${lead.state}\n" +
        "Status: ${lead.status}\n" +
        "Monthly Goal: ${lead.goal}\n" +
        "Mujhe free masterclass link chahiye."
    return "https://wa.me/$WHATSAPP_PHONE_NUMBER?text=${Uri.encode(message)}"
}

data class EarningCodeUiState(
    val activeTab: AppTab = AppTab.HOME,
    val remainingSeconds: Int = COUNTDOWN_INITIAL_SECONDS,
    // Calculator
    val dailyHours: Int = 2,
    val skillLevel: SkillLevel = SkillLevel.BEGINNER,
    // Quiz
    val quizStep: Int = 1, // 1, 2, 3, or 4 (confirmed)
    val selectedStatus: QuizStatus? = null,
    val selectedGoal: IncomeGoal? = null,
    val leadName: String = "",
    val leadPhone: String = "",
    val leadEmail: String = "",
    val leadState: String = "",
    val quizErrorRes: Int? = null,
    val savedSubmission: LeadSubmission? = null
) {
    val estimatedMonthlyIncome: Int
        get() = dailyHours * skillLevel.multiplier

    val estimatedDailyIncome: Int
        get() = estimatedMonthlyIncome / 30

    val estimatedAnnualIncome: Int
        get() = estimatedMonthlyIncome * 12

    val countdownFormatted: String
        get() {
            val mins = (remainingSeconds / 60).toString().padStart(2, '0')
            val secs = (remainingSeconds % 60).toString().padStart(2, '0')
            return "$mins:$secs"
        }

    val quizProgressPercent: Int
        get() = when (quizStep) {
            1 -> 33
            2 -> 66
            else -> 100
        }
}
