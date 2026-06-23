package com.oxtore.stock.kafka;

import com.oxtore.stock.entities.StockEntry;
import com.oxtore.stock.events.ProductCreatedEvent;
import com.oxtore.stock.repository.StockEntryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductCreatedConsumer {

    private final StockEntryRepository stockEntryRepository;

    @KafkaListener(topics = "product.created", groupId = "stock-service")
    public void handleProductCreated(ProductCreatedEvent event) {
        StockEntry entry = StockEntry.builder()
                .productId(event.productId())
                .storeId(event.storeId())
                .quantity(event.initialStock() != null ? event.initialStock() : 0)
                .build();

        stockEntryRepository.save(entry);
        log.info("Stock entry created for productId={} storeId={}", event.productId(), event.storeId());
    }
}