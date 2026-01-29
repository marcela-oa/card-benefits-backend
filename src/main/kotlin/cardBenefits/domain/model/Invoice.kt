package cardBenefits.domain.model

data class Invoice (
    val id: Int,

    val value: Double,

    val purchases: List<Any>,

    val occurrences: List<Any>
)