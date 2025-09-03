package com.restaurantrescue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = "*")
public class RestaurantRescueApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantRescueApplication.class, args);
    }
}
