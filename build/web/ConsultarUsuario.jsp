<%-- 
    Document   : ConsultarUsuario
    Created on : 10/04/2026, 02:22:20 PM
    Author     : Acer
--%>
<%@page import="java.util.List"%>
<%@page import="Modelo.usuarios"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="GestionUsuario" method="post" class="busqueda" >
            <input type="text" name="textbusqueda"  class="btnnconsultar" placeholder="Escriba el nombre" >
            <button type="submit" name="accion" value="buscar">Buscar </button>     
        </form>
        
        <table class="Tablausuarios">
            <thead>
                <tr>
                    <th>NOMBRE</th>
                    <th>User</th>
                    <th>Turno</th> 
                    <th>Area</th>
                    <th>Estado</th>                   
                </tr>                
            </thead>
            
            <tbody>
                <%
                    List<usuarios>lista=(List<usuarios>)request.getAttribute("listaUsuarios");
                    if (lista!= null){
                     for(usuarios user:lista){
                %>  
                <tr>
                    <td><%= (user.getUsuario() !=null)? user.getUsuario():"" %></td>
                    <td><%= user.getNombre() %></td>
                    <td><%= user.getTurno() %></td>
                    <td><%= user.getArea() %></td>
                    <td><%= user.getEstado() %></td>
                    <td>       
                        <%if(user.getEstado().equalsIgnoreCase("activo")) { %>
                        <form action="GestioUsuario" method="POST">
                            <input type="hidden" name="txtDpiInactivar" value="<%=user.getDpi()%>" >
                            <select  name="Motivo" >
                                <option value="Permiso personal">Permiso Personal</option>
                                <option value="Vacaciones">Vacaciones</option>
                                <option value="Cita Al IGSS">Cita al Igss</option>
                                <option value="Licencia De Cumpleaños">Licencias De Cumpleaños</option>
                                <option value="Suspension Laboral">Suspension Laboral</option>
                                <option value="Otros">Otros</option>         
                            </select>  
                             <button type="submit" name="accion" value="AceptarInactivar" >Aceptar</button> 
                        </form> 
                            <%} else{%>
                            <span>Empleado Inactivo</span>
                           <%} %>
                    </td>
                 </tr>
                <%   
                     }
                    
                    }
                   %>              
            </tbody>
        </table>
        <a  href="HerramientasUsuarios.jsp" class="btnnregresar">Regresar</a>
    </body>
</html>
