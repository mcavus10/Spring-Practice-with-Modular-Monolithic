package com.mcavus.portfoy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PortfoyApplication {

	public static void main(String[] args) {
		SpringApplication.run(PortfoyApplication.class, args);
	}

}
