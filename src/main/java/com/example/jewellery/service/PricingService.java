package com.example.jewellery.service;

import com.example.jewellery.dto.PriceBreakdown;
import com.example.jewellery.exception.BusinessRuleException;
import com.example.jewellery.exception.ResourceNotFoundException;
import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.model.MetalRate;
import com.example.jewellery.repository.MetalRateRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PricingService {

    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    private final MetalRateRepository metalRateRepository;

    public PricingService(MetalRateRepository metalRateRepository) {
        this.metalRateRepository = metalRateRepository;
    }

    public PriceBreakdown calculate(JewelleryItem item, int quantity) {
        if (quantity < 1) {
            throw new BusinessRuleException("Quantity must be at least 1");
        }
        MetalRate latestRate = metalRateRepository.findFirstByMetalTypeOrderByEffectiveDateDescIdDesc(item.getMetalType())
                .orElseThrow(() -> new ResourceNotFoundException("No metal rate configured for " + item.getMetalType()));

        BigDecimal quantityDecimal = BigDecimal.valueOf(quantity);
        BigDecimal netWeight = item.getGrossWeightGrams().subtract(item.getStoneWeightGrams());
        if (netWeight.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessRuleException("Net metal weight must be greater than zero for item " + item.getSku());
        }

        BigDecimal totalNetWeight = money(netWeight.multiply(quantityDecimal));
        BigDecimal purityFactor = item.getPurity().divide(ONE_HUNDRED, 6, RoundingMode.HALF_UP);
        BigDecimal metalAmount = money(totalNetWeight.multiply(purityFactor).multiply(latestRate.getRatePerGram()));
        BigDecimal makingCharge = money(item.getMakingChargePerGram().multiply(totalNetWeight));
        BigDecimal wastageCharge = money(metalAmount.multiply(item.getWastagePercent()).divide(ONE_HUNDRED, 6, RoundingMode.HALF_UP));
        BigDecimal stoneCharge = money(item.getStoneCharge().multiply(quantityDecimal));
        BigDecimal lineTotal = money(metalAmount.add(makingCharge).add(wastageCharge).add(stoneCharge));

        return new PriceBreakdown(
                item.getId(),
                item.getSku(),
                item.getName(),
                item.getMetalType(),
                quantity,
                item.getGrossWeightGrams(),
                item.getStoneWeightGrams(),
                totalNetWeight,
                item.getPurity(),
                latestRate.getRatePerGram(),
                metalAmount,
                makingCharge,
                wastageCharge,
                stoneCharge,
                lineTotal
        );
    }

    public BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
