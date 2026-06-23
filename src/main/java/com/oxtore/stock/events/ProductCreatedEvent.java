package com.oxtore.stock.events;

import java.time.LocalDateTime;

public record ProductCreatedEvent(
        Long productId,
        Long storeId,
        Integer initialStock,
        LocalDateTime occurredAt
) {}