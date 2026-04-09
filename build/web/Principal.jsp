<%-- 
    Document   : Principal
    Created on : 8/04/2026, 05:47:22 PM
    Author     : cesar
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
        <h1>Gestion De Empleados </h1>
        <div clas="mantenimiento">
            <h2>Mantenimiento De Usuario</h2>
              <ol>
                <li>Agregar Empleado </li>
                <li>Consultar Usuario</li>
                <li>Solicitudes</li>
                </ol>
            <button type="submit" name="action" value="gestion" >
                Entrar
                </button>          
        </div>
        
        <div clas="mantenimiento">
            <h2>Gestion De Roles</h2>
              <ol>
                <li>Agregar Rol</li>
                <li>Eliminar Rol</li>               
                </ol>
            <button type="submit" name="action" value="gestion" >
                Entrar
                </button>          
        </div>
        
    </body>
</html>
