package com.rikkeiexpress.logistics.mcp;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class LogisticsMcpServerApplication {

    public static void main(String[] args) {
        // Khoi tao doi tuong SpringApplication
        SpringApplication app = new SpringApplication(LogisticsMcpServerApplication.class);
        
        // Tat hoan toan ASCII Banner khoi dong cua Spring Boot
        // Ngan ngua Spring Boot tu dong in Banner ra System.out
        app.setBannerMode(Banner.Mode.OFF);
        
        // Khoi chay ung dung Spring Boot
        app.run(args);
    }
}
