package com.example.jewellery.dto;

import com.example.jewellery.model.MetalType;

import java.math.BigDecimal;

public record PriceBreakdown(
        Long itemId,
        String sku,
        String itemName,
        MetalType metalType,
        int quantity,
        BigDecimal grossWeightGrams,
        BigDecimal stoneWeightGrams,
        BigDecimal netWeightGrams,
        BigDecimal purity,
        BigDecimal metalRatePerGram,
        BigDecimal metalAmount,
        BigDecimal makingCharge,
        BigDecimal wastageCharge,
        BigDecimal stoneCharge,
        BigDecimal lineTotal
) {
}
