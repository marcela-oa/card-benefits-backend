package cardBenefits.data

import cardBenefits.domain.interfaces.ICardRepository
import cardBenefits.domain.model.Invoice
import cardBenefits.domain.model.Card
import org.springframework.stereotype.Repository


@Repository
class CardRepository : ICardRepository {
    private val cards = mutableListOf<Card>()
    init {
        // Mock data
        cards.add(Card(1, "Marcela Oliveira", "1234567887654321", "Credit", listOf(
            Invoice(1, 1200.50, listOf("Groceries", "Fuel", "Book Store", "Transport"), listOf("Fuel", "Book Store")),
            Invoice(2, 850.00, listOf("Dining", "Cinema"), listOf()),
            Invoice(3, 2100.00, listOf("Airline tickets", "Hotel", "Snack"), listOf("Airline tickets", "Snack"))
        )))
        cards.add(Card(2, "Vinny Albuquerque", "8765432112341234", "Credit", listOf(
            Invoice(1, 1200.50, listOf("Groceries", "Fuel"), listOf()),
            Invoice(2, 850.00, listOf("Dining", "Cinema"), listOf()),
            Invoice(3, 2100.00, listOf("Airline tickets"), listOf())
        )))
    }

    override fun findById(id: Int): Card? {
        return cards.find { it.id == id }
    }

}