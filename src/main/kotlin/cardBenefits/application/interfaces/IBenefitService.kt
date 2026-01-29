package cardBenefits.application.interfaces

import cardBenefits.application.dtos.CardBenefitDto
import cardBenefits.application.dtos.BenefitDto
import cardBenefits.domain.model.Card
import org.springframework.stereotype.Service

@Service
interface IBenefitService {
    fun getBenefitsByCardId(cardId: Int): List<BenefitDto>
    fun getBenefitsByCard(card: Card): List<BenefitDto>
    fun addBenefitToCard(cardBenefitDto: CardBenefitDto): Boolean
    fun removeBenefitFromCard(cardBenefitDto: CardBenefitDto): Boolean
}