<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Proprietari</title></head>
<body>
<h1>Proprietari / Masini</h1>
<a href="${pageContext.request.contextPath}/proprietari/create">Adauga masina</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Marca</th>
        <th>Nume masina</th>
        <th>Kilometrii</th>
        <th>Actiuni</th>
    </tr>
    <c:forEach var="p" items="${proprietari}">
        <tr>
            <td>${p.id}</td>
            <td>${p.marcaMasina}</td>
            <td>${p.numeMasina}</td>
            <td>${p.kilometriiMasina}</td>
            <td>
                <a href="${pageContext.request.contextPath}/proprietari/update?id=${p.id}">Edit</a>
                <a href="${pageContext.request.contextPath}/proprietari/delete?id=${p.id}"
                   onclick="return confirm('Stergi?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
<a href="${pageContext.request.contextPath}/">Inapoi</a>
</body>
</html>
