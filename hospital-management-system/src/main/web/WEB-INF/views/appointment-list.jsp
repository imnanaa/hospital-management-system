<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<html>
<head>
    <title>Записи на прийом</title>
</head>
<body>
    <h2>Список записів до лікарів</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Пацієнт</th>
            <th>Час</th>
            <th>ID Лікаря</th>
            <th>Дії</th>
        </tr>
        <c:forEach var="app" items="${appointments}">
            <tr>
                <td>${app.id}</td>
                <td>${app.patientName}</td>
                <td>${app.appointmentTime}</td>
                <td>${app.doctor.id}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/appointments/edit/${app.id}">Редагувати</a> |
                    <a href="${pageContext.request.contextPath}/appointments/delete/${app.id}" onclick="return confirm('Видалити?')">Видалити</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <br/>
    <a href="${pageContext.request.contextPath}/appointments/new">Створити новий запис</a>
</body>
</html>