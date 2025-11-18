<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Adauga masina</title></head>
<body>
<h1>Adauga masina / proprietar</h1>

<form action="${pageContext.request.contextPath}/proprietari/create" method="post">
    Marca masina: <input type="text" name="marcaMasina" required/><br/>
    Nume masina: <input type="text" name="numeMasina" required/><br/>
    Kilometrii: <input type="number" name="kilometriiMasina" required/><br/>
    <button type="submit">Salveaza</button>
</form>

<a href="${pageContext.request.contextPath}/proprietari">Inapoi</a>
</body>
</html>
