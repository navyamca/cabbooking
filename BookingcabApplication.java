package com.bookingCab.bookingcab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.bookingCab")

@EnableJpaRepositories(basePackages = "com.bookingCab.dao")
@EntityScan("com.bookingCab.model")
public class BookingcabApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingcabApplication.class, args);
	}
}
