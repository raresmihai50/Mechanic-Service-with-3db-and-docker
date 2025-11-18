<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Mechanic Service App</title>
</head>
<body>
<h1>Mechanic Service Management</h1>
<ul>
    <li><a href="${pageContext.request.contextPath}/proprietari">Proprietari / Masini (PostgreSQL)</a></li>
    <li><a href="${pageContext.request.contextPath}/service">Service-uri Auto (MSSQL)</a></li>
    <li><a href="${pageContext.request.contextPath}/status">Status Reparatii (Oracle)</a></li>
</ul>
</body>
</html>
