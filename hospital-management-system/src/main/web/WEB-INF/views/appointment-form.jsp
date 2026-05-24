<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Редагування запису</title></head>
<body>
    <h2>Зберегти / Редагувати запис</h2>
    <form action="${pageContext.request.contextPath}/appointments" method="post">
        <input type="hidden" name="id" value="${appointment.id}"/>
        <p>Ім'я пацієнта: <input type="text" name="patientName" value="${appointment.patientName}" required/></p>
        <p>Час прийому: <input type="datetime-local" name="appointmentTime" value="${appointment.appointmentTime}" required/></p>
        <p>Лікар:
            <select name="doctorId" required>
                <c:forEach var="doc" items="${doctors}">
                    <option value="${doc.id}"
                    <c:if test="${appointment.doctor.id == doc.id}">
                        selected
                    </c:if>>
                        ${doc.name} (${doc.specialization})
                    </option>
                </c:forEach>
            </select>
        </p>
        <button type="submit">Зберегти</button>
    </form>
    <a href="${pageContext.request.contextPath}/appointments">Назад до списку</a>
</body>
</html>