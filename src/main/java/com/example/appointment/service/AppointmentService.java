package com.example.appointment.service;

import com.example.appointment.dto.AppointmentDTO;
import com.example.appointment.model.Appointment;

import java.util.List;

/**
 * Service interface for managing Appointment business logic.
 * Defines the contract for appointment operations.
 */
public interface AppointmentService {

    /**
     * Creates a new appointment.
     *
     * @param appointmentDTO the data for the new appointment
     * @return the created appointment
     */
    Appointment createAppointment(AppointmentDTO appointmentDTO);

    /**
     * Retrieves an appointment by its ID.
     *
     * @param id the ID of the appointment to retrieve
     * @return the found appointment
     */
    Appointment getAppointmentById(Long id);

    /**
     * Retrieves all appointments.
     *
     * @return a list of all appointments
     */
    List<Appointment> getAllAppointments();

    /**
     * Updates an existing appointment.
     *
     * @param id             the ID of the appointment to update
     * @param appointmentDTO the new data for the appointment
     * @return the updated appointment
     */
    Appointment updateAppointment(Long id, AppointmentDTO appointmentDTO);

    /**
     * Deletes (cancels) an appointment by its ID.
     *
     * @param id the ID of the appointment to delete
     */
    void deleteAppointment(Long id);
}
