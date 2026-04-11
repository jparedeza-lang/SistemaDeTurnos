package Controlador;

import javax.servlet.http.HttpSession;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Modelo.usuarios;
import ModeloDAO.UsuarioDAO;
import javax.servlet.annotation.WebServlet;

@WebServlet(name = "Validar", urlPatterns = {"/Validar"})
public class Validar extends HttpServlet {

    UsuarioDAO dao = new UsuarioDAO();
    usuarios u = new usuarios();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("action");

        if (accion != null && accion.equalsIgnoreCase("Validar")) {

            String user = request.getParameter("txtuser");
            String pass = request.getParameter("txtpass");

            u = dao.validar(user, pass);

            if (u.getUsuario() != null) {

                if (u.getEstado().equalsIgnoreCase("Activo")) {

                    // 🔥 AQUÍ SE CREA LA SESIÓN Y SE GUARDA EL ROL
                    HttpSession sesion = request.getSession();
                    sesion.setAttribute("usuarioLogueado", u);
                    sesion.setAttribute("rol", u.getRol().getnombre()); // 🔥 IMPORTANTE

                    // 🔁 REDIRECCIÓN NORMAL
                    response.sendRedirect("Principal.jsp");

                } else {
                    request.setAttribute("error", "usuario inactivo");
                    request.getRequestDispatcher("Index.jsp").forward(request, response);
                }

            } else {
                request.setAttribute("error", "datos incorrectos");
                request.getRequestDispatcher("Index.jsp").forward(request, response);
            }
        }
    }
}