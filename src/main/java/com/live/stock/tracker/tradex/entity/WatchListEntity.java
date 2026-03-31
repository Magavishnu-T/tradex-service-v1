package com.live.stock.tracker.tradex.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "watchlist")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WatchListEntity extends AuditFields {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "watchlist_pk")
    private Long watchlistPk;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_fk")
    private InstrumentEntity stockFk;

    @Column(name = "last_price", precision = 15, scale = 4)
    private BigDecimal lastPrice;

    @Column(name = "previous_close", precision = 15, scale = 4)
    private BigDecimal previousClose;

    @Column(name = "change_value", precision = 15, scale = 4)
    private BigDecimal changeValue;

    @Column(name = "percent_change", precision = 10, scale = 4)
    private BigDecimal percentChange;

    @Column(name = "market_open")
    private Boolean marketOpen;

    @Column(name = "direction", length = 50)
    private String direction;

}