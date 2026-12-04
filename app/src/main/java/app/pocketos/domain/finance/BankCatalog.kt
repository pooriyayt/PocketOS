package app.pocketos.domain.finance

/**
 * Built-in catalog of banks (with Iranian Shetab BIN prefixes for automatic detection,
 * brand card colors, and bilingual names).
 */
data class BankInfo(
    val id: String,
    val enName: String,
    val faName: String,
    val shortCode: String,
    val primaryColor: Long,
    val secondaryColor: Long,
    val binPrefixes: List<String>,
) {
    fun localizedName(isPersian: Boolean): String = if (isPersian) faName else enName
}

object BankCatalog {

    val all: List<BankInfo> = listOf(
        BankInfo("melli", "Bank Melli", "بانک ملی", "BMI", 0xFF0B6E4F, 0xFFC59B27, listOf("603799")),
        BankInfo("mellat", "Bank Mellat", "بانک ملت", "BML", 0xFFB91C1C, 0xFF7F1D1D, listOf("610433", "991975")),
        BankInfo("saderat", "Bank Saderat", "بانک صادرات", "BSI", 0xFF1E3A8A, 0xFF0F172A, listOf("603769")),
        BankInfo("tejarat", "Bank Tejarat", "بانک تجارت", "BTJ", 0xFF0284C7, 0xFF1E293B, listOf("627353", "585983")),
        BankInfo("sepah", "Bank Sepah", "بانک سپه", "BSP", 0xFF475569, 0xFFD97706, listOf("589210")),
        BankInfo("keshavarzi", "Keshavarzi", "بانک کشاورزی", "BKI", 0xFF15803D, 0xFF14532D, listOf("603770", "639217")),
        BankInfo("maskan", "Bank Maskan", "بانک مسکن", "BMK", 0xFFEA580C, 0xFF7C2D12, listOf("628023")),
        BankInfo("blu", "Blu Bank", "بلو بانک", "BLU", 0xFF0EA5E9, 0xFF2563EB, listOf("62198619")),
        BankInfo("saman", "Saman Bank", "بانک سامان", "SMN", 0xFF0369A1, 0xFF0C4A6E, listOf("621986")),
        BankInfo("pasargad", "Pasargad", "بانک پاسارگاد", "BPI", 0xFF4C1D95, 0xFF1E1B4B, listOf("502229", "639347")),
        BankInfo("parsian", "Parsian", "بانک پارسیان", "PAR", 0xFFB45309, 0xFF451A03, listOf("622106", "639194", "627884")),
        BankInfo("eghtesad_novin", "Eghtesad Novin", "اقتصاد نوین", "ENB", 0xFF6D28D9, 0xFF3B0764, listOf("627412")),
        BankInfo("shahr", "Shahr Bank", "بانک شهر", "SHR", 0xFFDC2626, 0xFF450A0A, listOf("502806", "504706")),
        BankInfo("sina", "Sina Bank", "بانک سینا", "SNA", 0xFF0F766E, 0xFF134E4A, listOf("639346")),
        BankInfo("ayandeh", "Ayandeh", "بانک آینده", "AYN", 0xFF9333EA, 0xFF3B0764, listOf("636214")),
        BankInfo("resalat", "Resalat", "بانک رسالت", "RSL", 0xFF0D9488, 0xFF115E59, listOf("504172")),
        BankInfo("mehr_iran", "Mehr Iran", "مهر ایران", "MHR", 0xFF059669, 0xFF064E3B, listOf("606373")),
        BankInfo("refah", "Refah", "بانک رفاه", "RFH", 0xFF1D4ED8, 0xFF1E3A8A, listOf("589463")),
        BankInfo("post_bank", "Post Bank", "پست بانک", "PST", 0xFF16A34A, 0xFF14532D, listOf("627760")),
        BankInfo("karafarin", "Karafarin", "کارآفرین", "KRF", 0xFF047857, 0xFF064E3B, listOf("627488", "502910")),
        BankInfo("dey", "Dey Bank", "بانک دی", "DEY", 0xFF0284C7, 0xFF0F172A, listOf("502938")),
        BankInfo("gardeshgari", "Gardeshgari", "گردشگری", "GRD", 0xFFBE123C, 0xFF4C0519, listOf("505416")),
        BankInfo("khavarmianeh", "Middle East", "خاورمیانه", "MEB", 0xFF334155, 0xFF0F172A, listOf("585947")),
        BankInfo("iranzamin", "Iran Zamin", "ایران زمین", "IRZ", 0xFF7C3AED, 0xFF2E1065, listOf("505785")),
        BankInfo("tosee_taavon", "Tose'e Ta'avon", "توسعه تعاون", "TTB", 0xFF0369A1, 0xFF1E293B, listOf("502908")),
        BankInfo("sanat_madan", "Sanat o Madan", "صنعت و معدن", "BIM", 0xFF4338CA, 0xFF1E1B4B, listOf("627961")),
        BankInfo("melal", "Melal", "موسسه ملل", "MLL", 0xFF0F766E, 0xFF1E293B, listOf("606256")),
    )

    private val byId = all.associateBy { it.id }

    fun find(id: String?): BankInfo? = id?.let { byId[it] }

    /**
     * Matches longest BIN prefix first (so 8-digit neobank BINs like Blu Bank's 62198619
     * take precedence over Saman's 621986).
     */
    fun detectFromCardNumber(raw: String): BankInfo? {
        val digits = normalizeDigits(raw).filter { it.isDigit() }
        if (digits.length < 6) return null
        return all
            .flatMap { bank -> bank.binPrefixes.map { prefix -> prefix to bank } }
            .sortedByDescending { it.first.length }
            .firstOrNull { (prefix, _) -> digits.startsWith(prefix) }
            ?.second
    }

    fun normalizeDigits(input: String): String = buildString(input.length) {
        for (ch in input) {
            when (ch) {
                in '۰'..'۹' -> append(('0'.code + (ch.code - '۰'.code)).toChar())
                in '٠'..'٩' -> append(('0'.code + (ch.code - '٠'.code)).toChar())
                else -> append(ch)
            }
        }
    }

    fun sanitizeCardDigits(input: String): String =
        normalizeDigits(input).filter { it.isDigit() }.take(16)

    fun formatCardNumber(raw: String): String {
        val digits = sanitizeCardDigits(raw)
        return digits.chunked(4).joinToString(" - ")
    }

    fun formatCardMasked(raw: String): String {
        val digits = sanitizeCardDigits(raw)
        if (digits.length <= 8) return formatCardNumber(digits)
        val first = digits.take(4)
        val last = digits.takeLast(4)
        return "$first  ••••  ••••  $last"
    }

    fun sanitizeSheba(input: String): String {
        val normalized = normalizeDigits(input).uppercase().filter { it.isDigit() || it == 'I' || it == 'R' }
        val digitsOnly = normalized.filter { it.isDigit() }.take(24)
        return if (digitsOnly.isEmpty() && !normalized.startsWith("IR")) "" else "IR$digitsOnly"
    }

    fun formatSheba(raw: String): String {
        val clean = sanitizeSheba(raw)
        if (clean.isEmpty()) return ""
        val prefix = clean.take(2)
        val rest = clean.drop(2).chunked(4).joinToString(" ")
        return if (rest.isEmpty()) prefix else "$prefix $rest"
    }
}
