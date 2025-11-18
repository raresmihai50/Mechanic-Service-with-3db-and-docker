<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Programeaza la service</title></head>
<body>
<h1>Programeaza masina la service</h1>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/status/create" method="post">
    <label>Alege masina (proprietar):</label>
    <select name="idProprietar" required>
        <option value="">Selecteaza...</option>
        <c:forEach var="p" items="${proprietari}">
            <option value="${p.id}">
                ${p.id} - ${p.marcaMasina} ${p.numeMasina} (${p.kilometriiMasina} km)
            </option>
        </c:forEach>
    </select>
    <br/><br/>
    <button type="submit">Programeaza</button>
</form>

<p><small>Service-ul este ales automat in functie de marca masinii.</small></p>

<a href="${pageContext.request.contextPath}/status">Inapoi</a>
</body>
</html>
