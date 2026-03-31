package com.live.stock.tracker.tradex.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class InstrumentDTO extends AuditFields {

    private Long instrumentId;
    
    private String symbol;

    private String name;

    private String currency;

    private String exchange;

    private String micCode;

    private String country;

    private String type;

    private String figiCode;

    private String cfiCode;

    private String isin;

    private String cusip;
}
