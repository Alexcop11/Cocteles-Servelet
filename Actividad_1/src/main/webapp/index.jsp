<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Cocteleria</title>
</head>
<body>
<h1><%= "Api de cocteles!" %>
</h1>
<h1>Busca tu coctel</h1>
<br/>
<form action="cocteles" method="get">
    <label for="nombre">Buscar coctel</label>
    <input type="text" id="nombre" name="nombre" placeholder="Ej: Margarita" required>
    <button type="submit">Buscar</button>
</form>
<%
    Object drinks = request.getAttribute("html");
    if (drinks != null) {
        out.print(drinks.toString());
    }
%>

</body>
</html>