package com.example.jewellery.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record BillLineRequest(
        @NotNull Long itemId,
        @Min(1) int quantity
) {
}
