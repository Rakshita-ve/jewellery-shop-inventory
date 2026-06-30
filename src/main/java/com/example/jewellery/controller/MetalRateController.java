package com.example.jewellery.controller;

import com.example.jewellery.exception.ResourceNotFoundException;
import com.example.jewellery.model.MetalRate;
import com.example.jewellery.model.MetalType;
import com.example.jewellery.repository.MetalRateRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rates")
public class MetalRateController {

    private final MetalRateRepository metalRateRepository;

    public MetalRateController(MetalRateRepository metalRateRepository) {
        this.metalRateRepository = metalRateRepository;
    }

    @GetMapping
    public List<MetalRate> list() {
        return metalRateRepository.findAll();
    }

    @GetMapping("/latest/{metalType}")
    public MetalRate latest(@PathVariable MetalType metalType) {
        return metalRateRepository.findFirstByMetalTypeOrderByEffectiveDateDescIdDesc(metalType)
                .orElseThrow(() -> new ResourceNotFoundException("No metal rate configured for " + metalType));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MetalRate create(@Valid @RequestBody MetalRate rate) {
        return metalRateRepository.save(rate);
    }
}
