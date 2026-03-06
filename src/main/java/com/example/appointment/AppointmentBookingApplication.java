package com.example.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Online Appointment Booking API.
 * Bootstraps the Spring Boot application.
 */
@SpringBootApplication
public class AppointmentBookingApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AppointmentBookingApplication.class, args);
    }

}
