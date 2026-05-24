package ua.kpi.model.entity;

import java.util.Objects;

public class Doctor {
    private Integer id;
    private String name;
    private String specialization;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(id, doctor.id) && Objects.equals(name, doctor.name) && Objects.equals(specialization, doctor.specialization);
    }

    @Override
    public int hashCode() { return Objects.hash(id, name, specialization); }

    public static class Builder {
        private final Doctor instance = new Doctor();
        public Builder setId(int id) { instance.id = id; return this; }
        public Builder setName(String name) { instance.name = name; return this; }
        public Builder setSpecialization(String specialization) { instance.specialization = specialization; return this; }
        public Doctor build() { return instance; }
    }
}