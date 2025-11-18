<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Service-uri auto</title></head>
<body>
<h1>Service-uri auto</h1>
<a href="${pageContext.request.contextPath}/service/create">Adauga service</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Nume service</th>
        <th>Marca specializata</th>
        <th>Locatie</th>
        <th>Actiuni</th>
    </tr>
    <c:forEach var="s" items="${servicii}">
        <tr>
            <td>${s.id}</td>
            <td>${s.numeService}</td>
            <td>${s.marca}</td>
            <td>${s.locatie}</td>
            <td>
                <a href="${pageContext.request.contextPath}/service/update?id=${s.id}">Edit</a>
                <a href="${pageContext.request.contextPath}/service/delete?id=${s.id}"
                   onclick="return confirm('Stergi?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
<a href="${pageContext.request.contextPath}/">Inapoi</a>
</body>
</html>
