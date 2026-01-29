package cardBenefits.domain.model

import java.time.LocalDateTime

data class CardBenefit (
    val cardID: Int,
    val benefitID: Int,
    val inclusionDate: LocalDateTime
)