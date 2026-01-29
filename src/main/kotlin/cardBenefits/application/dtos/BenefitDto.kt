package cardBenefits.application.dtos

data class BenefitDto(
    val id: Int,
    val title: String, val description: String,
    val price: Double,
    val insight: String?, val isActive: Boolean
)
