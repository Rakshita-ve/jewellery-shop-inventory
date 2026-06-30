package com.example.jewellery.service;

import com.example.jewellery.dto.InventorySummary;
import com.example.jewellery.exception.BusinessRuleException;
import com.example.jewellery.exception.ResourceNotFoundException;
import com.example.jewellery.model.ItemStatus;
import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.model.MetalType;
import com.example.jewellery.repository.JewelleryItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class InventoryService {

    private final JewelleryItemRepository itemRepository;

    public InventoryService(JewelleryItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<JewelleryItem> list(MetalType metalType, ItemStatus status) {
        if (metalType != null) {
            return itemRepository.findByMetalType(metalType);
        }
        if (status != null) {
            return itemRepository.findByStatus(status);
        }
        return itemRepository.findAll();
    }

    public JewelleryItem get(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jewellery item not found: " + id));
    }

    public JewelleryItem create(JewelleryItem item) {
        itemRepository.findBySku(item.getSku()).ifPresent(existing -> {
            throw new BusinessRuleException("SKU already exists: " + existing.getSku());
        });
        item.setCreatedAt(LocalDateTime.now());
        item.setUpdatedAt(LocalDateTime.now());
        normalizeStatus(item);
        return itemRepository.save(item);
    }

    public JewelleryItem update(Long id, JewelleryItem update) {
        JewelleryItem item = get(id);
        itemRepository.findBySku(update.getSku())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessRuleException("SKU already exists: " + existing.getSku());
                });
        item.setSku(update.getSku());
        item.setName(update.getName());
        item.setMetalType(update.getMetalType());
        item.setGrossWeightGrams(update.getGrossWeightGrams());
        item.setStoneWeightGrams(update.getStoneWeightGrams());
        item.setPurity(update.getPurity());
        item.setMakingChargePerGram(update.getMakingChargePerGram());
        item.setWastagePercent(update.getWastagePercent());
        item.setStoneCharge(update.getStoneCharge());
        item.setQuantity(update.getQuantity());
        item.setStatus(update.getStatus());
        item.setUpdatedAt(LocalDateTime.now());
        normalizeStatus(item);
        return itemRepository.save(item);
    }

    public void delete(Long id) {
        itemRepository.delete(get(id));
    }

    public List<InventorySummary> summary() {
        return Arrays.stream(MetalType.values())
                .map(this::summaryFor)
                .toList();
    }

    public void reduceStock(JewelleryItem item, int quantity) {
        if (item.getQuantity() < quantity) {
            throw new BusinessRuleException("Insufficient stock for SKU " + item.getSku());
        }
        item.setQuantity(item.getQuantity() - quantity);
        normalizeStatus(item);
        item.setUpdatedAt(LocalDateTime.now());
        itemRepository.save(item);
    }

    private InventorySummary summaryFor(MetalType metalType) {
        List<JewelleryItem> items = itemRepository.findByMetalType(metalType);
        int totalQuantity = items.stream().mapToInt(JewelleryItem::getQuantity).sum();
        BigDecimal totalGross = items.stream()
                .map(item -> item.getGrossWeightGrams().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalNet = items.stream()
                .map(item -> item.getGrossWeightGrams().subtract(item.getStoneWeightGrams()).multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new InventorySummary(metalType, items.size(), totalQuantity, totalGross, totalNet);
    }

    private void normalizeStatus(JewelleryItem item) {
        if (item.getQuantity() == 0 && item.getStatus() == ItemStatus.AVAILABLE) {
            item.setStatus(ItemStatus.SOLD);
        }
    }
}
