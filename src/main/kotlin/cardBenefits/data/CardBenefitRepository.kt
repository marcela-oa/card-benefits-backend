package cardBenefits.data

import cardBenefits.domain.interfaces.ICardBenefitRepository
import cardBenefits.domain.model.CardBenefit
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
class CardBenefitRepository: ICardBenefitRepository {
    private val cardBenefits = mutableListOf<CardBenefit>()
    init {
        cardBenefits.add(CardBenefit(1, 1, LocalDateTime.now()))
        cardBenefits.add(CardBenefit(1, 4, LocalDateTime.now()))
        cardBenefits.add(CardBenefit(1, 7, LocalDateTime.now()))
        cardBenefits.add(CardBenefit(2, 1, LocalDateTime.now()))
        cardBenefits.add(CardBenefit(2, 5, LocalDateTime.now()))
    }

    override fun findAllByCardId(cardId: Int): List<CardBenefit> {
        return cardBenefits.filter { it.cardID == cardId }
    }

    override fun findOneByCardAndBenefit(
        cardId: Int,
        benefitId: Int
    ): CardBenefit? {
        return cardBenefits.find { it.cardID == cardId && it.benefitID == benefitId }
    }

    override fun save(cardBenefit: CardBenefit): CardBenefit {
        cardBenefits.add(cardBenefit)
        return cardBenefit
    }

    override fun delete(cardBenefit: CardBenefit) {
        cardBenefits.remove(cardBenefit)
    }
}
