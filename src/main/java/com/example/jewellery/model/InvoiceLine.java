package com.example.jewellery.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_lines")
public class InvoiceLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonIgnore
    private Invoice invoice;

    private Long itemId;
    private String sku;
    private String itemName;
    private MetalType metalType;
    private int quantity;
    private BigDecimal netWeightGrams;
    private BigDecimal purity;
    private BigDecimal metalRatePerGram;
    private BigDecimal metalAmount;
    private BigDecimal makingCharge;
    private BigDecimal wastageCharge;
    private BigDecimal stoneCharge;
    private BigDecimal lineTotal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public MetalType getMetalType() {
        return metalType;
    }

    public void setMetalType(MetalType metalType) {
        this.metalType = metalType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getNetWeightGrams() {
        return netWeightGrams;
    }

    public void setNetWeightGrams(BigDecimal netWeightGrams) {
        this.netWeightGrams = netWeightGrams;
    }

    public BigDecimal getPurity() {
        return purity;
    }

    public void setPurity(BigDecimal purity) {
        this.purity = purity;
    }

    public BigDecimal getMetalRatePerGram() {
        return metalRatePerGram;
    }

    public void setMetalRatePerGram(BigDecimal metalRatePerGram) {
        this.metalRatePerGram = metalRatePerGram;
    }

    public BigDecimal getMetalAmount() {
        return metalAmount;
    }

    public void setMetalAmount(BigDecimal metalAmount) {
        this.metalAmount = metalAmount;
    }

    public BigDecimal getMakingCharge() {
        return makingCharge;
    }

    public void setMakingCharge(BigDecimal makingCharge) {
        this.makingCharge = makingCharge;
    }

    public BigDecimal getWastageCharge() {
        return wastageCharge;
    }

    public void setWastageCharge(BigDecimal wastageCharge) {
        this.wastageCharge = wastageCharge;
    }

    public BigDecimal getStoneCharge() {
        return stoneCharge;
    }

    public void setStoneCharge(BigDecimal stoneCharge) {
        this.stoneCharge = stoneCharge;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }
}
