<%-- 
    Document   : HerramientasUsuarios
    Created on : 10/04/2026, 01:55:13 PM
    Author     : Acer
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Herramientas De Gestion</h1>
        <div class="Agregar"> 
            <h3>Agregar Usuarios</h3>
            <a href="agregarEmpleado.jsp">ir a registrar</a>
        </div>
        <div class="ConsultarUsuarios"> 
            <h3>Consultar Usuarios</h3>
            <a href="GestionUsuario?accion=Listar" class="btn btn-info">Consultar Usuarioss</a>
        </div>
        <div class="Solicitudes"> 
            <h3>Solicitudes</h3>
            <a href="Solicitudes.jsp">Solicitudes</a>
        </div>
        
        
        
        
    </body>
</html>
