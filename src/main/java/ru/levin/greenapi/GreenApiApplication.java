package ru.levin.greenapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GreenApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GreenApiApplication.class, args);
    }
}
