package ua.kpi.model.service;

import ua.kpi.model.dao.DaoConnection;
import ua.kpi.model.dao.DaoFactory;
import ua.kpi.model.dao.AppointmentDao;
import ua.kpi.model.entity.Appointment;
import ua.kpi.model.service.exception.ServiceException;
import ua.kpi.utils.ErrorsMessages;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AppointmentService {
    private final DaoFactory daoFactory = DaoFactory.getInstance();

    private static class Holder { static final AppointmentService INSTANCE = new AppointmentService(); }
    public static AppointmentService getInstance() { return Holder.INSTANCE; }

    public void create(Appointment appointment) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            AppointmentDao dao = daoFactory.createAppointmentDao(connection);
            connection.begin();
            if(dao.findByDetails(appointment.getPatientName(), appointment.getAppointmentTime()).isPresent()) {
                throw new ServiceException(ErrorsMessages.SERVICE_ERROR_APPOINTMENT_EXIST);
            }
            dao.create(appointment);
            connection.commit();
        }
    }

    public void update(Appointment appointment) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            AppointmentDao dao = daoFactory.createAppointmentDao(connection);
            connection.begin();
            Optional<Appointment> existing = dao.findByDetails(appointment.getPatientName(), appointment.getAppointmentTime());
            if (existing.isPresent() && !Objects.equals(appointment.getId(), existing.get().getId())) {
                throw new ServiceException(ErrorsMessages.SERVICE_ERROR_APPOINTMENT_EXIST);
            }
            dao.update(appointment);
            connection.commit();
        }
    }

    public void delete(int id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            AppointmentDao dao = daoFactory.createAppointmentDao(connection);
            connection.begin();
            dao.delete(id);
            connection.commit();
        }
    }

    public Optional<Appointment> getById(Integer id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            return daoFactory.createAppointmentDao(connection).find(id);
        }
    }

    public List<Appointment> getAll() {
        try (DaoConnection connection = daoFactory.getConnection()) {
            return daoFactory.createAppointmentDao(connection).findAll();
        }
    }
}