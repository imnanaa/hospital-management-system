package ua.kpi.model.entity;

import java.util.Objects;

public class Appointment {
    private Integer id;
    private String patientName;
    private String appointmentTime;
    private Doctor doctor;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appointment that = (Appointment) o;
        return Objects.equals(id, that.id) && Objects.equals(patientName, that.patientName) && Objects.equals(appointmentTime, that.appointmentTime) && Objects.equals(doctor, that.doctor);
    }

    @Override
    public int hashCode() { return Objects.hash(id, patientName, appointmentTime, doctor); }

    public static class Builder {
        private final Appointment instance = new Appointment();
        public Builder setId(int id) { instance.id = id; return this; }
        public Builder setPatientName(String patientName) { instance.patientName = patientName; return this; }
        public Builder setAppointmentTime(String appointmentTime) { instance.appointmentTime = appointmentTime; return this; }
        public Builder setDoctor(Doctor doctor) { instance.doctor = doctor; return this; }
        public Appointment build() { return instance; }
    }
}