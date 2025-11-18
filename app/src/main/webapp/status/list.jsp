<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Status reparatii</title></head>
<body>
<h1>Status reparatii</h1>

<a href="${pageContext.request.contextPath}/status/create">Programeaza masina la service</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>ID Proprietar</th>
        <th>Nume masina</th>
        <th>Marca</th>
        <th>Kilometrii</th>
        <th>ID Service</th>
        <th>Nume service</th>
        <th>Locatie</th>
        <th>Status</th>
        <th>Actiuni</th>
    </tr>
    <c:forEach var="s" items="${statusuri}">
        <tr>
            <td>${s.id}</td>
            <td>${s.idProprietar}</td>
            <td>${s.numeMasina}</td>
            <td>${s.marcaMasina}</td>
            <td>${s.kilometrii}</td>
            <td>${s.idServiceAuto}</td>
            <td>${s.numeService}</td>
            <td>${s.locatieService}</td>
            <td>${s.statusReparatie}</td>
            <td>
                <a href="${pageContext.request.contextPath}/status/update?id=${s.id}">Schimba status</a>
                <a href="${pageContext.request.contextPath}/status/delete?id=${s.id}"
                   onclick="return confirm('Stergi?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

<a href="${pageContext.request.contextPath}/">Inapoi</a>
</body>
</html>
