package ua.kpi.model.dao.jdbc;

import ua.kpi.model.dao.AppointmentDao;
import ua.kpi.model.entity.Doctor;
import ua.kpi.model.entity.Appointment;
import ua.kpi.model.dao.exception.DaoException;
import java.sql.*;
import java.util.List;
import java.util.Optional;

public class JdbcAppointmentDao extends AbstractJdbcDao<Appointment> implements AppointmentDao {
    public JdbcAppointmentDao(Connection connection) { super(connection); }

    @Override protected String getSelectAllQuery() { return "SELECT * FROM appointment"; }
    @Override protected String getCreateQuery() { return "INSERT INTO appointment (patient_name, appointment_time, doctor_id) VALUES (?, ?, ?)"; }
    @Override protected String getUpdateQuery() { return "UPDATE appointment SET patient_name = ?, appointment_time = ?, doctor_id = ? WHERE id = ?"; }
    @Override protected String getDeleteQuery() { return "DELETE FROM appointment WHERE id = ?"; }
    @Override protected String getSelectByIdQuery() { return "SELECT * FROM appointment WHERE id = ?"; }

    @Override
    protected Appointment getEntityFromResultSet(ResultSet resultSet) throws SQLException {
        return new Appointment.Builder()
                .setId(resultSet.getInt("id"))
                .setPatientName(resultSet.getString("patient_name"))
                .setAppointmentTime(resultSet.getString("appointment_time"))
                // Вимога пункту 7: у списку виводимо лише ID пов'язаного лікаря
                .setDoctor(new Doctor.Builder().setId(resultSet.getInt("doctor_id")).build())
                .build();
    }

    @Override protected void setIdForEntity(Appointment entity, int id) { entity.setId(id); }
    @Override protected void prepareStatementForInsert(PreparedStatement query, Appointment entity) throws SQLException {
        query.setString(1, entity.getPatientName());
        query.setString(2, entity.getAppointmentTime());
        query.setInt(3, entity.getDoctor().getId());
    }
    @Override protected void prepareStatementForUpdate(PreparedStatement query, Appointment entity) throws SQLException {
        query.setString(1, entity.getPatientName());
        query.setString(2, entity.getAppointmentTime());
        query.setInt(3, entity.getDoctor().getId());
        query.setInt(4, entity.getId());
    }

    @Override public List<Appointment> findByPatientName(String patientName) { throw new UnsupportedOperationException(); }

    @Override
    public Optional<Appointment> findByDetails(String patientName, String appointmentTime) {
        Optional<Appointment> result = Optional.empty();
        try (PreparedStatement query = connection.prepareStatement("SELECT * FROM appointment WHERE patient_name = ? AND appointment_time = ?")) {
            query.setString(1, patientName);
            query.setString(2, appointmentTime);
            ResultSet rs = query.executeQuery();
            if (rs.next()) { result = Optional.of(getEntityFromResultSet(rs)); }
        } catch (SQLException e) { throw new DaoException(e); }
        return result;
    }
}