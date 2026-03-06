package com.example.appointment.service.impl;

import com.example.appointment.dto.AppointmentDTO;
import com.example.appointment.exception.ResourceNotFoundException;
import com.example.appointment.model.Appointment;
import com.example.appointment.repository.AppointmentRepository;
import com.example.appointment.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the AppointmentService interface.
 * Contains the business logic for appointment management.
 */
@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentServiceImpl(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    /**
     * Creates a new appointment.
     *
     * @param appointmentDTO the data for the new appointment
     * @return the created appointment entity
     */
    @Override
    public Appointment createAppointment(AppointmentDTO appointmentDTO) {
        Appointment appointment = new Appointment();
        appointment.setCustomerName(appointmentDTO.getCustomerName());
        appointment.setServiceType(appointmentDTO.getServiceType());
        appointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        appointment.setStatus(appointmentDTO.getStatus() != null ? appointmentDTO.getStatus() : "Scheduled");
        appointment.setNotes(appointmentDTO.getNotes());
        
        return appointmentRepository.save(appointment);
    }

    /**
     * Retrieves an appointment by its ID.
     *
     * @param id the ID of the appointment to retrieve
     * @return the found appointment
     * @throws ResourceNotFoundException if the appointment is not found
     */
    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
    }

    /**
     * Retrieves all appointments.
     *
     * @return a list of all appointments
     */
    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    /**
     * Updates an existing appointment.
     *
     * @param id             the ID of the appointment to update
     * @param appointmentDTO the new data for the appointment
     * @return the updated appointment entity
     * @throws ResourceNotFoundException if the appointment is not found
     */
    @Override
    public Appointment updateAppointment(Long id, AppointmentDTO appointmentDTO) {
        Appointment appointment = getAppointmentById(id);

        appointment.setCustomerName(appointmentDTO.getCustomerName());
        appointment.setServiceType(appointmentDTO.getServiceType());
        appointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        if (appointmentDTO.getStatus() != null) {
            appointment.setStatus(appointmentDTO.getStatus());
        }
        appointment.setNotes(appointmentDTO.getNotes());

        return appointmentRepository.save(appointment);
    }

    /**
     * Deletes (cancels) an appointment by its ID.
     *
     * @param id the ID of the appointment to delete
     * @throws ResourceNotFoundException if the appointment is not found
     */
    @Override
    public void deleteAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointmentRepository.delete(appointment);
    }
}
