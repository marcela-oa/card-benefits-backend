package cardBenefits.application.interfaces

import cardBenefits.application.dtos.DashboardDto
import org.springframework.stereotype.Service

@Service
interface IDashboardService {
    fun getDashboardData(cardId: Int): DashboardDto?
}
