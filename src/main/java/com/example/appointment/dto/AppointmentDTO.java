package com.example.appointment.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for Appointment requests and responses.
 * Used to transfer data between the controller and service layers.
 */
@Data
public class AppointmentDTO {

    /**
     * Unique identifier for the appointment (Response only).
     */
    private Long id;

    /**
     * Name of the customer booking the appointment.
     * Must not be blank.
     */
    @NotBlank(message = "Customer name is required")
    private String customerName;

    /**
     * Type of service requested.
     * Must not be blank.
     */
    @NotBlank(message = "Service type is required")
    private String serviceType;

    /**
     * Date and time of the appointment.
     * Must be in the future.
     */
    @NotNull(message = "Appointment date is required")
    @Future(message = "Appointment date must be in the future")
    private LocalDateTime appointmentDate;

    /**
     * Current status of the appointment.
     * Defaults to "Scheduled" for new appointments.
     */
    private String status;

    /**
     * Optional notes for the appointment.
     */
    private String notes;
}
