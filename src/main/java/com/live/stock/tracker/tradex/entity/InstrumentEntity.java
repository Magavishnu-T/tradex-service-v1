package com.live.stock.tracker.tradex.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stock_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstrumentEntity extends AuditFields {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_pk", nullable = false)
    private Long stockId;

    @Column(name = "symbol", nullable = false, length = 20)
    private String symbol;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "exchange", nullable = false, length = 20)
    private String exchange;

    @Column(name = "mic_code", length = 10)
    private String micCode;

    @Column(name = "country", length = 100)
    private String country;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "figi_code", length = 50)
    private String figiCode;

    @Column(name = "cfi_code", length = 20)
    private String cfiCode;

    @Column(name = "isin", length = 50)
    private String isin;

    @Column(name = "cusip", length = 50)
    private String cusip;

}
