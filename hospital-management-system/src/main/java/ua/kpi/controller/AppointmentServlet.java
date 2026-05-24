package ua.kpi.controller;

import ua.kpi.exception.ApplicationException;
import ua.kpi.model.entity.Appointment;
import ua.kpi.model.entity.Doctor;
import ua.kpi.model.service.AppointmentService;
import ua.kpi.model.service.DoctorService;
import ua.kpi.model.validator.AppointmentValidator; // Виправлено: додано імпорт
import ua.kpi.utils.AttributesHolder;
import ua.kpi.utils.ErrorsMessages;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/appointments/*")
public class AppointmentServlet extends HttpServlet {
    private final AppointmentService appointmentService = AppointmentService.getInstance();
    private final DoctorService doctorService = DoctorService.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                List<Appointment> appointments = appointmentService.getAll();
                request.setAttribute(AttributesHolder.APPOINTMENTS_LIST, appointments);
                request.getRequestDispatcher("/WEB-INF/views/appointment-list.jsp").forward(request, response);
                return;
            }
            if (pathInfo.equals("/new")) {
                List<Doctor> doctors = doctorService.getAll();
                request.setAttribute(AttributesHolder.DOCTORS_LIST, doctors);
                request.getRequestDispatcher("/WEB-INF/views/appointment-form.jsp").forward(request, response);
                return;
            }
            if (pathInfo.startsWith("/edit/")) {
                int id = Integer.parseInt(pathInfo.substring(6));
                Appointment appointment = appointmentService.getById(id)
                        .orElseThrow(() -> new ServletException("Запис не знайдено"));
                List<Doctor> doctors = doctorService.getAll();
                request.setAttribute(AttributesHolder.APPOINTMENT, appointment);
                request.setAttribute(AttributesHolder.DOCTORS_LIST, doctors);
                request.getRequestDispatcher("/WEB-INF/views/appointment-form.jsp").forward(request, response);
                return;
            }
            if (pathInfo.startsWith("/delete/")) {
                int id = Integer.parseInt(pathInfo.substring(8));
                appointmentService.delete(id);
                response.sendRedirect(request.getContextPath() + "/appointments");
                return;
            }
        } catch (Exception e) {
            request.getSession().setAttribute(AttributesHolder.ERROR_MESSAGE, ErrorsMessages.NOT_EXCEPTED_ERROR);
            response.sendRedirect(request.getContextPath() + "/error.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Виправлено: увесь код парсингу загорнуто в try, щоб уникнути Internal Server Error при некоректних даних
        try {
            String idStr = request.getParameter("id");
            String patientName = request.getParameter("patientName");
            String appointmentTime = request.getParameter("appointmentTime");

            String doctorIdParam = request.getParameter("doctorId");
            if (doctorIdParam == null || doctorIdParam.trim().isEmpty()) {
                throw new IllegalArgumentException("Ідентифікатор лікаря обов'язковий");
            }

            int doctorId = Integer.parseInt(doctorIdParam);
            Doctor doctor = doctorService.getById(doctorId)
                    .orElseThrow(() -> new ServletException("Doctor not found"));

            Appointment appointment = new Appointment.Builder()
                    .setPatientName(patientName)
                    .setAppointmentTime(appointmentTime)
                    .setDoctor(doctor)
                    .build();

            if (idStr != null && !idStr.isEmpty()) {
                appointment.setId(Integer.parseInt(idStr));
            }

            // Виправлено: додано виклик валідатора перед роботою з базою даних
            if (!AppointmentValidator.validate(appointment)) {
                request.getSession().setAttribute(AttributesHolder.ERROR_MESSAGE, "Помилка: Некоректно введені дані форми!");
                response.sendRedirect(request.getContextPath() + "/appointments");
                return;
            }

            if (appointment.getId() == null) {
                appointmentService.create(appointment);
            } else {
                appointmentService.update(appointment);
            }
            response.sendRedirect(request.getContextPath() + "/appointments");

        } catch (ApplicationException e) {
            request.getSession().setAttribute(AttributesHolder.ERROR_MESSAGE, e.getMessageKey());
            response.sendRedirect(request.getContextPath() + "/appointments");
        } catch (Exception e) {
            request.getSession().setAttribute(AttributesHolder.ERROR_MESSAGE, ErrorsMessages.NOT_EXCEPTED_ERROR);
            response.sendRedirect(request.getContextPath() + "/error.jsp");
        }
    }
}