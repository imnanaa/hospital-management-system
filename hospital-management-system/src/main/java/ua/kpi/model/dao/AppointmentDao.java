package ua.kpi.model.dao;

import ua.kpi.model.entity.Appointment;
import java.util.List;
import java.util.Optional;

public interface AppointmentDao extends GenericDao<Appointment> {
    List<Appointment> findByPatientName(String patientName);
    Optional<Appointment> findByDetails(String patientName, String appointmentTime);
}