package com.live.stock.tracker.tradex.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WatchListDTO extends AuditFields {

    private Long watchlistPk;

    private InstrumentDTO stockFk;

    private BigDecimal lastPrice;

    private BigDecimal previousClose;

    private BigDecimal changeValue;

    private BigDecimal percentChange;

    private Boolean marketOpen;

    private String direction;

}