package cardBenefits.application.services

import cardBenefits.application.dtos.CardBenefitDto
import cardBenefits.application.dtos.BenefitDto
import cardBenefits.domain.enums.BenefitsCategories
import cardBenefits.domain.interfaces.IBenefitRepository
import cardBenefits.domain.interfaces.ICardBenefitRepository
import cardBenefits.domain.interfaces.ICardRepository
import cardBenefits.domain.model.Benefit
import cardBenefits.domain.model.Card
import cardBenefits.domain.model.CardBenefit
import cardBenefits.application.interfaces.IBenefitService
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class BenefitService (
    private val benefitRepository: IBenefitRepository,
    private val cardBenefitRepository: ICardBenefitRepository,
    private val cardRepository: ICardRepository
) : IBenefitService {

    override fun getBenefitsByCardId(cardId: Int): List<BenefitDto> {
        val card = cardRepository.findById(cardId) ?: return emptyList()
        return getBenefitsByCard(card)
    }

    override fun getBenefitsByCard(card: Card): List<BenefitDto> {
        val benefits = benefitRepository.findAll()
        val cardBenefits = cardBenefitRepository.findAllByCardId(card.id)

        val activeBenefitIds = cardBenefits.map { it.benefitID }.toSet()

        return benefits.map { benefit ->
            BenefitDto(
                id = benefit.id,
                title = benefit.name,
                description = benefit.description ?: "",
                price = benefit.price,
                insight = getBenefitInsight(card, benefit),
                isActive = activeBenefitIds.contains(benefit.id)
            )
        }
    }

    override fun addBenefitToCard(cardBenefitDto: CardBenefitDto): Boolean {
        val cardBenefit = CardBenefit(
            cardID = cardBenefitDto.cardId,
            benefitID = cardBenefitDto.benefitId,
            inclusionDate = LocalDateTime.now())

        cardBenefitRepository.save(cardBenefit)

        return true
    }

    override fun removeBenefitFromCard(cardBenefitDto: CardBenefitDto): Boolean {
        val cardBenefit = cardBenefitRepository.findOneByCardAndBenefit(cardBenefitDto.cardId, cardBenefitDto.benefitId)
        if (cardBenefit != null) {
            cardBenefitRepository.delete(cardBenefit)
            return true
        }
        return false
    }

    private fun getBenefitInsight(card: Card, benefit: Benefit): String? {
        when (benefit.category) {
            BenefitsCategories.SECURITY -> {
                val occurrencesCount = card.invoices.take(3).sumOf { it.occurrences.size }
                return if (occurrencesCount > 0) {
                    "Você teve $occurrencesCount ocorrências nos últimos 3 meses."
                } else{
                    null
                }
            }
            BenefitsCategories.DISCOUNTS -> {
                return null
            }
            BenefitsCategories.POINTS -> {
                val lastThreeInvoices = card.invoices.sortedByDescending { it.id }.take(3)
                val isHighSpender = lastThreeInvoices.isNotEmpty() && lastThreeInvoices.all { it.value > 2000 }

                return if (isHighSpender) {
                    "Suas últimas 3 faturas foram maiores que R$ 2000,00. Esse benefício teria sido gratuito."
                } else {
                    null
                }
            }
            BenefitsCategories.TRAVEL -> {
                return null
            }
        }
    }

}