package cardBenefits.controller

import cardBenefits.application.dtos.CardBenefitDto
import cardBenefits.application.dtos.BenefitDto
import cardBenefits.application.interfaces.IBenefitService
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.jvm.java

@CrossOrigin(origins = ["*"])
@RestController
@RequestMapping("/benefits")
class BenefitController (private val benefitService: IBenefitService
) {
    private val logger = LoggerFactory.getLogger(BenefitController::class.java)

    @GetMapping("/{cardId}")
    fun getAllBenefitsByCard(
        @PathVariable cardId: Int
    ): ResponseEntity<List<BenefitDto>> {
        logger.info("Buscando benefícios do cartão com ID: {}", cardId)
        val benefits = benefitService.getBenefitsByCardId(cardId)

        logger.info("Retornando {} benefícios encontrados para o cartão com ID: {}", benefits.size, cardId)
        return ResponseEntity.ok(benefits)
    }

    @PostMapping
    fun AddCardBenefit(@RequestBody cardBenefitDto: CardBenefitDto): ResponseEntity<Void> {
        logger.info("Adicionando novo benefício ao cartão - {}", cardBenefitDto)
        val addedBenefit = benefitService.addBenefitToCard(cardBenefitDto)

        if (!addedBenefit) {
            return ResponseEntity(HttpStatus.BAD_REQUEST)
        }
        return ResponseEntity.ok().build()
    }

    @DeleteMapping
    fun removeBenefitFromCard(@RequestBody cardBenefitDto: CardBenefitDto): ResponseEntity<Void> {
        logger.info("Removendo beneficío do cartão: {}", cardBenefitDto)
        val deleted = benefitService.removeBenefitFromCard(cardBenefitDto)

        return if (deleted) {
            logger.info("Beneficío {} removido com sucesso", cardBenefitDto)
            ResponseEntity.noContent().build()
        } else {
            logger.warn("Beneficio {} não encontrado para remoção", cardBenefitDto)
            ResponseEntity.notFound().build()
        }
    }
}