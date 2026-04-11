<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Modelo.usuarios" %>

<!DOCTYPE html>
<html>
<head>
    <style>
        h1 {text-align: center;}
    </style>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Herramientas</title>
</head>

<body>

<%
    usuarios user = (usuarios) session.getAttribute("usuarioLogueado");
    String rol = (String) session.getAttribute("rol");

    if (user == null) {
        response.sendRedirect("Index.jsp");
        return;
    }
%>

<h1>Gestion De Empleados</h1>

<h2>Bienvenido: <%= user.getNombre() %></h2>
<h3>Rol: <%= rol %></h3>

<div class="mantenimiento">
    <h2>Mantenimiento De Usuario</h2>
    <ol>
        <li>Agregar Empleado</li>
        <li>Consultar Usuario</li>
        <li>Solicitudes</li>
    </ol>
    <a href="HerramientasUsuarios.jsp" class="botonherramientas">herramientas</a>
</div>

<% if("AdminRRHH".equalsIgnoreCase(rol)) { %>
<div class="mantenimiento">
    <h2>Gestion De Roles</h2>
    <ol>
        <li>Agregar Rol</li>
        <li>Eliminar Rol</li>
    </ol>
    <button type="submit">Entrar</button>
</div>
<% } %>

</body>  
</html>