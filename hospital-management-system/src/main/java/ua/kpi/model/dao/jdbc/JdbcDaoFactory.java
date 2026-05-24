package ua.kpi.model.dao.jdbc;

import ua.kpi.model.dao.*;
import ua.kpi.model.dao.exception.DaoException;
import javax.sql.DataSource;
import javax.naming.InitialContext;
import java.sql.*;

public class JdbcDaoFactory extends DaoFactory {
    private final DataSource dataSource;

    public JdbcDaoFactory() {
        try {
            InitialContext ic = new InitialContext();
            dataSource = (DataSource) ic.lookup("java:comp/env/jdbc/hospital_db");
        } catch (Exception e) { throw new DaoException(e); }
    }

    @Override
    public DaoConnection getConnection() {
        try { return new JdbcDaoConnection(dataSource.getConnection()); }
        catch (SQLException e) { throw new DaoException(e); }
    }

    @Override
    public DoctorDao createDoctorDao(DaoConnection daoConnection) {
        return new JdbcDoctorDao(((JdbcDaoConnection) daoConnection).getConnection());
    }

    @Override
    public AppointmentDao createAppointmentDao(DaoConnection daoConnection) {
        return new JdbcAppointmentDao(((JdbcDaoConnection) daoConnection).getConnection());
    }
}