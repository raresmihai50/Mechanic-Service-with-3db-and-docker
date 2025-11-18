<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Adauga service</title></head>
<body>
<h1>Adauga service auto</h1>

<form action="${pageContext.request.contextPath}/service/create" method="post">
    Nume service: <input type="text" name="numeService" required/><br/>
    Marca specializata: <input type="text" name="marca" required/><br/>
    Locatie: <input type="text" name="locatie" required/><br/>
    <button type="submit">Salveaza</button>
</form>

<a href="${pageContext.request.contextPath}/service">Inapoi</a>
</body>
</html>