package com.live.stock.tracker.tradex.constants;

public class DBConstants {

    public static final String UPSERT_SQL = """
                INSERT INTO tradex_management.stock_master
                (symbol, name, currency, exchange, mic_code, country, type,
                 figi_code, cfi_code, isin, cusip, created_by, updated_by)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT (symbol, exchange)
                DO UPDATE SET
                    name = EXCLUDED.name,
                    currency = EXCLUDED.currency,
                    mic_code = EXCLUDED.mic_code,
                    country = EXCLUDED.country,
                    type = EXCLUDED.type,
                    figi_code = EXCLUDED.figi_code,
                    cfi_code = EXCLUDED.cfi_code,
                    isin = EXCLUDED.isin,
                    cusip = EXCLUDED.cusip,
                    updated_by = EXCLUDED.updated_by,
                    updated_on = CURRENT_TIMESTAMP
            """;
}
