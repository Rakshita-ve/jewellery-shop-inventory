package com.example.jewellery.controller;

import com.example.jewellery.dto.InventorySummary;
import com.example.jewellery.model.ItemStatus;
import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.model.MetalType;
import com.example.jewellery.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class JewelleryItemController {

    private final InventoryService inventoryService;

    public JewelleryItemController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<JewelleryItem> list(
            @RequestParam(required = false) MetalType metalType,
            @RequestParam(required = false) ItemStatus status
    ) {
        return inventoryService.list(metalType, status);
    }

    @GetMapping("/{id}")
    public JewelleryItem get(@PathVariable Long id) {
        return inventoryService.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JewelleryItem create(@Valid @RequestBody JewelleryItem item) {
        return inventoryService.create(item);
    }

    @PutMapping("/{id}")
    public JewelleryItem update(@PathVariable Long id, @Valid @RequestBody JewelleryItem item) {
        return inventoryService.update(id, item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        inventoryService.delete(id);
    }

    @GetMapping("/summary")
    public List<InventorySummary> summary() {
        return inventoryService.summary();
    }
}
