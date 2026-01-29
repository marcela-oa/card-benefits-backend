package cardBenefits.application.dtos

data class DashboardDto(
    val cardSummary: CardDto,
    val totalBenefitsCost: Double
)