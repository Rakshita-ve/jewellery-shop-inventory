package com.example.jewellery.service;

import com.example.jewellery.dto.BillLineRequest;
import com.example.jewellery.dto.BillRequest;
import com.example.jewellery.dto.PriceBreakdown;
import com.example.jewellery.model.Invoice;
import com.example.jewellery.model.InvoiceLine;
import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.repository.InvoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BillingService {

    private final InventoryService inventoryService;
    private final PricingService pricingService;
    private final InvoiceRepository invoiceRepository;

    public BillingService(InventoryService inventoryService, PricingService pricingService, InvoiceRepository invoiceRepository) {
        this.inventoryService = inventoryService;
        this.pricingService = pricingService;
        this.invoiceRepository = invoiceRepository;
    }

    public PriceBreakdown preview(Long itemId, int quantity) {
        JewelleryItem item = inventoryService.get(itemId);
        return pricingService.calculate(item, quantity);
    }

    @Transactional
    public Invoice createBill(BillRequest request) {
        Invoice invoice = new Invoice();
        invoice.setCustomerName(request.customerName());
        invoice.setCustomerPhone(request.customerPhone());
        invoice.setTaxPercent(request.taxPercent());

        List<InvoiceLine> lines = request.lines().stream()
                .map(line -> toInvoiceLine(invoice, line))
                .toList();
        invoice.getLines().addAll(lines);

        BigDecimal subtotal = lines.stream()
                .map(InvoiceLine::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal taxAmount = pricingService.money(subtotal.multiply(request.taxPercent()).divide(BigDecimal.valueOf(100)));
        invoice.setSubtotal(pricingService.money(subtotal));
        invoice.setTaxAmount(taxAmount);
        invoice.setGrandTotal(pricingService.money(subtotal.add(taxAmount)));

        return invoiceRepository.save(invoice);
    }

    public List<Invoice> listBills() {
        return invoiceRepository.findAll();
    }

    public Invoice getBill(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new com.example.jewellery.exception.ResourceNotFoundException("Invoice not found: " + id));
    }

    private InvoiceLine toInvoiceLine(Invoice invoice, BillLineRequest requestLine) {
        JewelleryItem item = inventoryService.get(requestLine.itemId());
        PriceBreakdown price = pricingService.calculate(item, requestLine.quantity());
        inventoryService.reduceStock(item, requestLine.quantity());

        InvoiceLine line = new InvoiceLine();
        line.setInvoice(invoice);
        line.setItemId(item.getId());
        line.setSku(item.getSku());
        line.setItemName(item.getName());
        line.setMetalType(item.getMetalType());
        line.setQuantity(requestLine.quantity());
        line.setNetWeightGrams(price.netWeightGrams());
        line.setPurity(price.purity());
        line.setMetalRatePerGram(price.metalRatePerGram());
        line.setMetalAmount(price.metalAmount());
        line.setMakingCharge(price.makingCharge());
        line.setWastageCharge(price.wastageCharge());
        line.setStoneCharge(price.stoneCharge());
        line.setLineTotal(price.lineTotal());
        return line;
    }
}
