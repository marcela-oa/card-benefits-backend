package cardBenefits.application.services

import cardBenefits.application.dtos.CardDto
import cardBenefits.application.dtos.DashboardDto
import cardBenefits.domain.interfaces.ICardRepository
import cardBenefits.application.interfaces.IBenefitService
import cardBenefits.application.interfaces.IDashboardService
import org.springframework.stereotype.Service

@Service
class DashboardService(
    private val cardRepository: ICardRepository,
    private val benefitService: IBenefitService
): IDashboardService {
         override fun getDashboardData(cardId: Int): DashboardDto? {
        val card = cardRepository.findById(cardId) ?: return null
        val benefits = benefitService.getBenefitsByCard(card)
        val activeBenefits = benefits.filter { it.isActive }

        val totalCost = activeBenefits.sumOf { it.price }

        val averageSpending = if (card.invoices.isNotEmpty()) {
            card.invoices.sumOf { it.value } / card.invoices.size
        } else {
            0.0
        }

        val cardSummary = CardDto(
            id = card.id,
            name = card.name,
            lastFourDigits = card.number.takeLast(4),
            type = card.type,
            averageMonthlySpending = averageSpending,
            activeBenefits = activeBenefits.size
        )

        return DashboardDto(
            cardSummary = cardSummary,
            totalBenefitsCost = totalCost
        )
    }

}