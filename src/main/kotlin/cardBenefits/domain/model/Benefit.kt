package cardBenefits.domain.model

import cardBenefits.domain.enums.BenefitsCategories

data class Benefit(
    val id: Int,

    val name: String,

    val description: String?,

    val price: Double,

    val category: BenefitsCategories
)   
