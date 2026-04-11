package Controlador;

import java.util.List;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Modelo.usuarios;
import ModeloDAO.UsuarioDAO;

@WebServlet(name = "GestionUsuario", urlPatterns = {"/GestionUsuario"})
public class GestionUsuario extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        doPost(request, response);      
    }
        
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        UsuarioDAO dao = new UsuarioDAO();
        usuarios u = new usuarios();
        
        try {
            
            if (accion != null && accion.equalsIgnoreCase("guardar")) {
                
                u.setDpi(request.getParameter("textDpi"));
                u.setNombre(request.getParameter("textNombre"));
                u.setUsuario(request.getParameter("textUser"));
                u.setCorreo(request.getParameter("textMail"));
                u.setPassword(request.getParameter("textPassword"));
                u.setArea(request.getParameter("textArea"));
                u.setTurno(request.getParameter("Turno"));
                u.setEstado(request.getParameter("Estado"));
                
                int r = dao.agregar(u);
                
                if (r > 0) {
                    request.setAttribute("Mensaje", "Se creó correctamente");
                } else {
                    request.setAttribute("error", "No se pudo agregar al empleado");
                }
                
                request.getRequestDispatcher("agregarEmpleado.jsp").forward(request, response);
            
            } else if (accion != null && accion.equalsIgnoreCase("listar")) {
                
                List<usuarios> listaCompleta = dao.Listar();
                request.setAttribute("listaUsuarios", listaCompleta);
                request.getRequestDispatcher("ConsultarUsuario.jsp").forward(request, response);
            
            } else if (accion != null && accion.equalsIgnoreCase("buscar")) {
                
                String nombreBusqueda = request.getParameter("textbusqueda");
                List<usuarios> lista = dao.Buscar(nombreBusqueda);
                
                request.setAttribute("listaUsuarios", lista);
                request.getRequestDispatcher("ConsultarUsuario.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            System.err.println("error en registrar usuario " + e.getMessage());
        } 
    }
}