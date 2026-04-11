<%-- 
    Document   : agregarEmpleado
    Created on : 10/04/2026, 02:25:41 AM
    Author     : Acer
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    
        <h1>agregar Empleado</h1>
        <form action="GestionUsuario" method="POST">
            <input type="text" name="textDpi" placeholder="DPI"  maxlength="13" required==>    
            <input type="txt" name="textNombre" placeholder="NombreCompleto" pattern="[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+"  required>
            <input type="txt" name="textUser" placeholder="Usuario" required >
            <input type="txt" name="textMail" placeholder="Em@il" required >
            <input type="txt" name="textPassword" placeholder="Contraseña" required>
            <input type="txt" name="textArea" placeholder="Area" required >
            
            <select name="Turno" >
                <option value="Matutino" >Matutino </option>
                <option value="Verspertino">Vespertino </option>
                <option value="Diurno">Diurno </option>           
            </select>
            
            <select name="Estado">
                <option value="Activo" >Activo</option>
                <option value="Inactivo">Inactivo</option>               
            </select>  
            <button  type="submit" name="accion" value="guardar">Registrar</button>
        </form> 
        <a href="Principal.jsp" class="btn">Regresar</a>
        <p style="color:green;">${Mensaje}</p>
</html>
