package ua.kpi.model.dao.jdbc;

import ua.kpi.model.dao.DoctorDao;
import ua.kpi.model.entity.Doctor;
import java.sql.*;
import java.util.List;

public class JdbcDoctorDao extends AbstractJdbcDao<Doctor> implements DoctorDao {
    public JdbcDoctorDao(Connection connection) { super(connection); }

    @Override protected String getSelectAllQuery() { return "SELECT * FROM doctor ORDER BY id"; }
    @Override protected String getCreateQuery() { return "INSERT INTO doctor (name, specialization) VALUES (?, ?)"; }
    @Override protected String getUpdateQuery() { throw new UnsupportedOperationException(); }
    @Override protected String getDeleteQuery() { return "DELETE FROM doctor WHERE id = ?"; }
    @Override protected String getSelectByIdQuery() { return "SELECT * FROM doctor WHERE id = ?"; }

    @Override
    protected Doctor getEntityFromResultSet(ResultSet resultSet) throws SQLException {
        return new Doctor.Builder()
                .setId(resultSet.getInt("id"))
                .setName(resultSet.getString("name"))
                .setSpecialization(resultSet.getString("specialization"))
                .build();
    }

    @Override protected void setIdForEntity(Doctor entity, int id) { entity.setId(id); }
    @Override protected void prepareStatementForInsert(PreparedStatement query, Doctor entity) throws SQLException {
        query.setString(1, entity.getName());
        query.setString(2, entity.getSpecialization());
    }
    @Override protected void prepareStatementForUpdate(PreparedStatement query, Doctor entity) { throw new UnsupportedOperationException(); }
    @Override public List<Doctor> findByName(String name) { throw new UnsupportedOperationException(); }
}