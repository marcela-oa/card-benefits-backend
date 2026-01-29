package cardBenefits.data

import cardBenefits.domain.enums.BenefitsCategories
import cardBenefits.domain.interfaces.IBenefitRepository
import cardBenefits.domain.model.Benefit
import org.springframework.stereotype.Repository


@Repository
class BenefitRepository : IBenefitRepository {
    private val benefits = mutableListOf<Benefit>()
    init {
        benefits.add(Benefit(1,
            "Pontos",
            "Ganhe 1 ponto a cada R$ 2,00 gastos e troque produtos na nossa loja virtual.",
            15.0,
            BenefitsCategories.POINTS))

        benefits.add(Benefit(2,
            "Sala VIP",
            "Garanta 4 acessos anuais as salas VIP dos aeroportos em todo o mundo.",
            60.0,
            BenefitsCategories.TRAVEL))

        benefits.add(Benefit(3,
            "Seguro Cartão",
            "Proteja seu cartão de crédito contra fraudes e perdas. Até R$ 10 mil",
            40.0,
            BenefitsCategories.SECURITY))

        benefits.add(Benefit(4,
            "Cinema",
            "40% de desconto em todos os ingressos nas principais redes de cinema do país.",
            20.0,
            BenefitsCategories.DISCOUNTS))

        benefits.add(Benefit(5,
            "Cartões Adicionais",
            "Contrate até 2 cartões adicionais sem nenhuma taxa adicional.",
            10.0,
            BenefitsCategories.DISCOUNTS))

        benefits.add(Benefit(6,
            "Mercado",
            "2% de cashback para compras de mercado nas redes associadas.",
            15.0,
            BenefitsCategories.DISCOUNTS))

        benefits.add(Benefit(7,
            "Milhas",
            "Acumule milhas através das suas compras. A cada R$ 5,00 gastos, ganhe 1 milha.",
            25.0,
            BenefitsCategories.TRAVEL))

        benefits.add(Benefit(8,
            "Consulta CPF",
            "Acompanhe a situação do seu CPF e sempre saiba quem e quando ele foi consultado.",
            10.0,
            BenefitsCategories.SECURITY))
    }

    override fun findAll(): List<Benefit> = benefits
}
