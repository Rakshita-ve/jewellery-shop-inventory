package com.example.jewellery.dto;

import com.example.jewellery.model.MetalType;

import java.math.BigDecimal;

public record InventorySummary(
        MetalType metalType,
        long itemCount,
        int totalQuantity,
        BigDecimal totalGrossWeightGrams,
        BigDecimal totalNetWeightGrams
) {
}
