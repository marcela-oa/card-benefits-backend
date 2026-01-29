package cardBenefits.application.dtos

data class CardDto(
    val id: Int,
    val name: String,
    val lastFourDigits: String,
    val type: String,
    val averageMonthlySpending: Double,
    val activeBenefits: Int
)
