package com.example.jewellery.controller;

import com.example.jewellery.dto.BillRequest;
import com.example.jewellery.dto.PriceBreakdown;
import com.example.jewellery.model.Invoice;
import com.example.jewellery.service.BillingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/bills")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping
    public List<Invoice> list() {
        return billingService.listBills();
    }

    @GetMapping("/{id}")
    public Invoice get(@PathVariable Long id) {
        return billingService.getBill(id);
    }

    @GetMapping("/preview")
    public PriceBreakdown preview(@RequestParam Long itemId, @RequestParam(defaultValue = "1") @Min(1) int quantity) {
        return billingService.preview(itemId, quantity);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Invoice create(@Valid @RequestBody BillRequest request) {
        return billingService.createBill(request);
    }
}
