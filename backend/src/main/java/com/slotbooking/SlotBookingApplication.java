package com.slotbooking;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SlotBookingApplication {

    public static void main(String[] args) {
        // Slot times are local times, so keep the server in the same zone as the users
        TimeZone.setDefault(TimeZone.getTimeZone(
                System.getenv().getOrDefault("APP_TIME_ZONE", "Asia/Kolkata")));
        SpringApplication.run(SlotBookingApplication.class, args);
    }
}