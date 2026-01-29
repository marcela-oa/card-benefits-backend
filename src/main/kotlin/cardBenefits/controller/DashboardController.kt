package cardBenefits.controller

import cardBenefits.application.dtos.DashboardDto
import cardBenefits.application.interfaces.IDashboardService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.slf4j.LoggerFactory

@CrossOrigin(origins = ["*"])
@RestController
@RequestMapping("/dashboard")
class DashboardController(
    private val dashboardService: IDashboardService
) {
    private val logger = LoggerFactory.getLogger(DashboardController::class.java)

    @GetMapping("/{cardId}")
    fun getDashboard(
        @PathVariable cardId: Int
    ): ResponseEntity<DashboardDto> {

        logger.info("Buscando dashboard do cartão de id {}",  cardId)
        val dashboard = dashboardService.getDashboardData(cardId)

        return if (dashboard != null) {
            logger.info("Dashboard encontrado com sucesso {}", dashboard)
            ResponseEntity.ok(dashboard)
        } else {
            logger.info("Erro ao buscar dashboard do cartão de id {}",  cardId)
            ResponseEntity.notFound().build()
        }
    }
}
