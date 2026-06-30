package com.example.jewellery;

import com.example.jewellery.model.JewelleryItem;
import com.example.jewellery.model.MetalRate;
import com.example.jewellery.model.MetalType;
import com.example.jewellery.repository.JewelleryItemRepository;
import com.example.jewellery.repository.MetalRateRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final JewelleryItemRepository itemRepository;
    private final MetalRateRepository rateRepository;

    public DataSeeder(JewelleryItemRepository itemRepository, MetalRateRepository rateRepository) {
        this.itemRepository = itemRepository;
        this.rateRepository = rateRepository;
    }

    @Override
    public void run(String... args) {
        if (rateRepository.count() == 0) {
            rateRepository.save(rate(MetalType.GOLD, "6500.00"));
            rateRepository.save(rate(MetalType.SILVER, "85.00"));
        }
        if (itemRepository.count() == 0) {
            itemRepository.save(item("GOLD-RING-22K", "22K Gold Ring", MetalType.GOLD, "6.50", "0.15", "91.60", "450.00", "3.00", "1200.00", 4));
            itemRepository.save(item("SIL-ANK-925", "Sterling Silver Anklet", MetalType.SILVER, "28.00", "0.00", "92.50", "35.00", "1.50", "0.00", 10));
        }
    }

    private MetalRate rate(MetalType metalType, String ratePerGram) {
        MetalRate rate = new MetalRate();
        rate.setMetalType(metalType);
        rate.setRatePerGram(new BigDecimal(ratePerGram));
        rate.setEffectiveDate(LocalDate.now());
        return rate;
    }

    private JewelleryItem item(
            String sku,
            String name,
            MetalType metalType,
            String grossWeight,
            String stoneWeight,
            String purity,
            String makingCharge,
            String wastagePercent,
            String stoneCharge,
            int quantity
    ) {
        JewelleryItem item = new JewelleryItem();
        item.setSku(sku);
        item.setName(name);
        item.setMetalType(metalType);
        item.setGrossWeightGrams(new BigDecimal(grossWeight));
        item.setStoneWeightGrams(new BigDecimal(stoneWeight));
        item.setPurity(new BigDecimal(purity));
        item.setMakingChargePerGram(new BigDecimal(makingCharge));
        item.setWastagePercent(new BigDecimal(wastagePercent));
        item.setStoneCharge(new BigDecimal(stoneCharge));
        item.setQuantity(quantity);
        return item;
    }
}
