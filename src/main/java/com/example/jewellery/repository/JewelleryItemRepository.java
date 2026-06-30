package com.example.jewellery.repository;

import com.example.jewellery.model.ItemStatus;
import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.model.MetalType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JewelleryItemRepository extends JpaRepository<JewelleryItem, Long> {
    Optional<JewelleryItem> findBySku(String sku);

    List<JewelleryItem> findByMetalType(MetalType metalType);

    List<JewelleryItem> findByStatus(ItemStatus status);
}
