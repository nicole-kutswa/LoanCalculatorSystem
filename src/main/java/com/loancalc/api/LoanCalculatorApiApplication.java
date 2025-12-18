package com.loancalc.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
// The Scan tells Spring to look for your Component, Service, and Controller
@ComponentScan(basePackages = {"com.loancalc"})
public class LoanCalculatorApiApplication {

    public static void main(String[] args) {
        // This single line launches the web server on port 8080
        SpringApplication.run(LoanCalculatorApiApplication.class, args);

        System.out.println("\n" + "=".repeat(40));
        System.out.println("BANK LOAN COMPONENT: WEB API IS ONLINE");
        System.out.println("Local Access: http://localhost:8080/api/v1/loan/health");
        System.out.println("=".repeat(40) + "\n");
    }
}