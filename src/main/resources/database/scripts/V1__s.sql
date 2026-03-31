DO $$
DECLARE
    s_schema_name TEXT := 'tradex_management';
    t_stock_master_table TEXT := 'stock_master';
    t_watchlist_table TEXT := 'watchlist';
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.tables
        WHERE table_schema = s_schema_name
        AND table_name = t_stock_master_table
    ) THEN

        EXECUTE format('
            CREATE TABLE %I.%I (
                stock_pk BIGSERIAL PRIMARY KEY,
                symbol VARCHAR(20) NOT NULL,
                name VARCHAR(255),
                currency VARCHAR(10),
                exchange VARCHAR(20) NOT NULL,
                mic_code VARCHAR(10),
                country VARCHAR(100),
                type VARCHAR(50),
                figi_code VARCHAR(50),
                cfi_code VARCHAR(20),
                isin VARCHAR(50),
                cusip VARCHAR(50),
                created_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                created_by VARCHAR(50) NULL,
                updated_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_by VARCHAR(50) NULL,

                CONSTRAINT uk_symbol_exchange UNIQUE (symbol, exchange)
            )
        ', s_schema_name, t_stock_master_table);

    ELSE
        RAISE NOTICE 'Table %.% already exists', s_schema_name, t_stock_master_table;
    END IF;

    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.tables
        WHERE table_schema = s_schema_name
        AND table_name = t_watchlist_table
    ) THEN
        EXECUTE format('
            CREATE TABLE %I.%I (
                watchlist_pk BIGSERIAL PRIMARY KEY,
                stock_fk BIGINT,
                last_price NUMERIC(15,4),
                previous_close NUMERIC(15,4),
                change_value NUMERIC(15,4),
                percent_change NUMERIC(10,4),
                market_open BOOLEAN,
                direction VARCHAR(50),
                created_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                created_by VARCHAR(50),
                updated_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_by VARCHAR(50),
                FOREIGN KEY (stock_fk) REFERENCES %I.stock_master(stock_pk)
            )
        ', s_schema_name, t_watchlist_table, s_schema_name);

    ELSE
        RAISE NOTICE 'Table %.% already exists', s_schema_name, t_watchlist_table;
    END IF;

END $$;