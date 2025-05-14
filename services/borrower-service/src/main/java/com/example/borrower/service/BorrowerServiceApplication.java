
package com.example.borrower.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.borrower.service", "com.example.common"})
public class BorrowerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BorrowerServiceApplication.class, args);
    }
}
