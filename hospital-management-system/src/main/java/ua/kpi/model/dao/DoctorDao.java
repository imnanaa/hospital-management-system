package ua.kpi.model.dao;

import ua.kpi.model.entity.Doctor;
import java.util.List;

public interface DoctorDao extends GenericDao<Doctor> {
    List<Doctor> findByName(String name);
}