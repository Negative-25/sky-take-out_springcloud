package com.sky;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class SkyGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkyGatewayApplication.class, args);
        log.info("sky-server-gateway started");
    }
}
