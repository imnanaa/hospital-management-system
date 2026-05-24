package ua.kpi.model.validator;

import ua.kpi.model.entity.Appointment;

public class AppointmentValidator {

    private AppointmentValidator() {
    }

    public static boolean validate(Appointment appointment) {

        if (appointment == null) {
            return false;
        }

        if (appointment.getPatientName() == null
                || appointment.getPatientName().trim().isEmpty()) {
            return false;
        }

        if (appointment.getAppointmentTime() == null
                || appointment.getAppointmentTime().trim().isEmpty()) {
            return false;
        }

        if (appointment.getDoctor() == null
                || appointment.getDoctor().getId() == null) {
            return false;
        }

        return true;
    }
}