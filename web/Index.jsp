<%-- 
    Document   : Index
    Created on : 7/04/2026, 01:22:31 PM
    Author     : cesar
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <div class="formulario"method="POST">
            <p style="color: red; text-align: center;">${error}</p>
            <form action="Validar" method="POST" >
                <label>usuaio:</label>
                <input type="text" name="txtuser" class="form-control" required>
                <br>
                <label>contraseña:</label>
                <input type="password" name="txtpass" class="form-control" required>
                <br>
                <button type="submit" name="action" value="validar" id="btingresar">
                Entrar
                </button>                 
            </form>
                 
            
        </div>
    </body>
</html>
