package com.koseksi.myactivities.marketdata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Import(com.koseksi.commons.auth.config.SecurityConfig.class)
@SpringBootApplication

@EntityScan(basePackages = {
    "com.koseksi.myactivities.marketdata.domain",
    "com.koseksi.commons.auth.domain"
})

@EnableJpaRepositories(basePackages = {
    "com.koseksi.myactivities.marketdata.repository"
})
public class KoseksiMarketDataApplication{
	
	public static void main(String[] args) {
		SpringApplication.run(KoseksiMarketDataApplication.class, args);
	}
}