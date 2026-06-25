package com.piyushmangave.backendproject.configs;

import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;


@Configuration
public class ApplicationConfiguration
{
    @Bean
    public RestTemplate createRestTemplate()
    {
        return new RestTemplate();
    }
//    @Bean
//    CommandLineRunner testFlyway(Flyway flyway) {
//        return args -> {
//            System.out.println("Flyway bean found!");
//        };
//    }
}


