package ua.kpi.model.service;

import ua.kpi.model.dao.DaoConnection;
import ua.kpi.model.dao.DaoFactory;
import ua.kpi.model.entity.Doctor;
import java.util.List;
import java.util.Optional;

public class DoctorService {
    private final DaoFactory daoFactory = DaoFactory.getInstance();

    private static class Holder { static final DoctorService INSTANCE = new DoctorService(); }
    public static DoctorService getInstance() { return Holder.INSTANCE; }

    public List<Doctor> getAll() {
        try (DaoConnection connection = daoFactory.getConnection()) {
            return daoFactory.createDoctorDao(connection).findAll();
        }
    }

    public Optional<Doctor> getById(Integer id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            return daoFactory.createDoctorDao(connection).find(id);
        }
    }
}