package com.live.stock.tracker.tradex.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.live.stock.tracker.tradex.entity.InstrumentEntity;

@Repository
public interface InstrumentRepository extends JpaRepository<InstrumentEntity, Long> {
    
    @Query("SELECT i.symbol FROM InstrumentEntity i")
    List<String> findAllSymbols();
}
