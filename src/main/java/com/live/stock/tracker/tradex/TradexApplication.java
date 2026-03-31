package com.live.stock.tracker.tradex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TradexApplication {

	public static void main(String[] args) {
		SpringApplication.run(TradexApplication.class, args);
	}

}
