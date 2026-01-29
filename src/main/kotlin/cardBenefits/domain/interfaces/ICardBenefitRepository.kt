package cardBenefits.domain.interfaces

import cardBenefits.domain.model.CardBenefit
import org.springframework.stereotype.Repository

@Repository
interface ICardBenefitRepository {
    fun findAllByCardId(cardId: Int): List<CardBenefit>
    fun findOneByCardAndBenefit(cardId: Int, benefitId: Int): CardBenefit?
    fun save(cardBenefit: CardBenefit): CardBenefit
    fun delete(cardBenefit: CardBenefit)
}