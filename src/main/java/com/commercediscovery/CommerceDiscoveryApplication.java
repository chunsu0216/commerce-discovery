package com.commercediscovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CommerceDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommerceDiscoveryApplication.class, args);
    }

}
