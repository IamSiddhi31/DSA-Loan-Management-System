package com.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class DSALoanManagementApplication extends SpringBootServletInitializer {
	public static void main(String[] args) {
		SpringApplication.run(DSALoanManagementApplication.class, args);
		System.err.println("App Started....");
	}

	/*
	 * @Override protected SpringApplicationBuilder
	 * configure(SpringApplicationBuilder app) { return
	 * app.sources(DSALoanManagementApplication.class); }
	 */
}



