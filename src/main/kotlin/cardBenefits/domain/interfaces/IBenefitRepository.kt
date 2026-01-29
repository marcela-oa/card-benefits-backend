package cardBenefits.domain.interfaces

import cardBenefits.domain.model.Benefit
import org.springframework.stereotype.Repository

@Repository
interface IBenefitRepository {
    fun findAll(): List<Benefit>
}