package cardBenefits.domain.model

data class Card(
    val id: Int,

    val name: String,

    val number: String,

    val type: String,

    val invoices: List<Invoice>
)
