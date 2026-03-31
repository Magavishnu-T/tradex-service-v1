package com.live.stock.tracker.tradex.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.live.stock.tracker.tradex.entity.WatchListEntity;

@Repository
public interface WatchListRepository extends JpaRepository<WatchListEntity, Long> {
    
}
