<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Modifica service</title></head>
<body>
<h1>Modifica service auto</h1>

<form action="${pageContext.request.contextPath}/service/update" method="post">
    <input type="hidden" name="id" value="${service.id}"/>
    
    Nume service: <input type="text" name="numeService" value="${service.numeService}" required/><br/>
    Marca specializata: <input type="text" name="marca" value="${service.marca}" required/><br/>
    Locatie: <input type="text" name="locatie" value="${service.locatie}" required/><br/>
    <button type="submit">Salveaza</button>
</form>

<a href="${pageContext.request.contextPath}/service">Inapoi</a>
</body>
</html>