<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Error</title>
</head>

<body>

<h2>Сталася помилка</h2>

<p>${sessionScope.ERROR_MESSAGE}</p>

<a href="${pageContext.request.contextPath}/appointments">
    Назад
</a>

</body>
</html>