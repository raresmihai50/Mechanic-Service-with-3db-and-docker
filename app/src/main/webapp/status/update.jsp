<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Schimba status reparatie</title></head>
<body>
<h1>Schimba status reparatie</h1>

<form action="${pageContext.request.contextPath}/status/update" method="post">
    <input type="hidden" name="id" value="${status.id}"/>

    Masina: ${status.marcaMasina} ${status.numeMasina} (${status.kilometrii} km)<br/>
    Service: ${status.numeService} - ${status.locatieService}<br/><br/>

    <label>Status:</label>
    <select name="statusReparatie">
        <option value="IN_ASTEPTARE" ${"IN_ASTEPTARE" == status.statusReparatie ? "selected" : ""}>IN_ASTEPTARE</option>
        <option value="REPARATA" ${"REPARATA" == status.statusReparatie ? "selected" : ""}>REPARATA</option>
    </select>
    <br/><br/>

    <button type="submit">Salveaza</button>
</form>

<a href="${pageContext.request.contextPath}/status">Inapoi</a>
</body>
</html>
