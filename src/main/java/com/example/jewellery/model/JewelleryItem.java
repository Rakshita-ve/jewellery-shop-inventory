package com.example.jewellery.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "jewellery_items")
public class JewelleryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String sku;

    @NotBlank
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private MetalType metalType;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal grossWeightGrams;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal stoneWeightGrams = BigDecimal.ZERO;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal purity;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal makingChargePerGram = BigDecimal.ZERO;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal wastagePercent = BigDecimal.ZERO;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal stoneCharge = BigDecimal.ZERO;

    @Min(0)
    private int quantity;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ItemStatus status = ItemStatus.AVAILABLE;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MetalType getMetalType() {
        return metalType;
    }

    public void setMetalType(MetalType metalType) {
        this.metalType = metalType;
    }

    public BigDecimal getGrossWeightGrams() {
        return grossWeightGrams;
    }

    public void setGrossWeightGrams(BigDecimal grossWeightGrams) {
        this.grossWeightGrams = grossWeightGrams;
    }

    public BigDecimal getStoneWeightGrams() {
        return stoneWeightGrams;
    }

    public void setStoneWeightGrams(BigDecimal stoneWeightGrams) {
        this.stoneWeightGrams = stoneWeightGrams;
    }

    public BigDecimal getPurity() {
        return purity;
    }

    public void setPurity(BigDecimal purity) {
        this.purity = purity;
    }

    public BigDecimal getMakingChargePerGram() {
        return makingChargePerGram;
    }

    public void setMakingChargePerGram(BigDecimal makingChargePerGram) {
        this.makingChargePerGram = makingChargePerGram;
    }

    public BigDecimal getWastagePercent() {
        return wastagePercent;
    }

    public void setWastagePercent(BigDecimal wastagePercent) {
        this.wastagePercent = wastagePercent;
    }

    public BigDecimal getStoneCharge() {
        return stoneCharge;
    }

    public void setStoneCharge(BigDecimal stoneCharge) {
        this.stoneCharge = stoneCharge;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
