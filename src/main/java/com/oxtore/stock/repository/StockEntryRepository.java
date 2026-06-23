package com.oxtore.stock.repository;

import com.oxtore.stock.entities.StockEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockEntryRepository extends JpaRepository<StockEntry, Long> {
    Optional<StockEntry> findByProductIdAndStoreId(Long productId, Long storeId);
}