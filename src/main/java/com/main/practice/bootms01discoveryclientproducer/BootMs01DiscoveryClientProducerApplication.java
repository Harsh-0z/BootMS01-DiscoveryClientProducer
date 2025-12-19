package com.main.practice.bootms01discoveryclientproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BootMs01DiscoveryClientProducerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootMs01DiscoveryClientProducerApplication.class, args);
    }

}
