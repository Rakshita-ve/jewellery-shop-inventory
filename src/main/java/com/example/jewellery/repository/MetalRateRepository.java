package com.example.jewellery.repository;

import com.example.jewellery.model.MetalRate;
import com.example.jewellery.model.MetalType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MetalRateRepository extends JpaRepository<MetalRate, Long> {
    Optional<MetalRate> findFirstByMetalTypeOrderByEffectiveDateDescIdDesc(MetalType metalType);
}
