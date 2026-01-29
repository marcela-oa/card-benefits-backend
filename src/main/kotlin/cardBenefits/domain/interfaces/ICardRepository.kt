package cardBenefits.domain.interfaces

import cardBenefits.domain.model.Card
import org.springframework.stereotype.Repository

@Repository
interface ICardRepository {
    fun findById(id: Int): Card?
}