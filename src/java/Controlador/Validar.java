//<editor-fold defaultstate="collapsed" desc="/*comment*/">
/*
* To change this license header, choose License Headers in Project Properties.
* To change this template file, choose Tools | Templates
* and open the template in the editor.
*/
//</editor-fold>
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




/**
 *
 * @author cesar
 */
@WebServlet(name = "Validar", urlPatterns = {"/Validar"})
public class Validar extends HttpServlet {

    UsuarioDAO dao = new UsuarioDAO();
    usuarios u = new usuarios();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("action");

        if (accion.equalsIgnoreCase("Validar")) {
            String user = request.getParameter("txtuser");
            String pass = request.getParameter("txtpass");
            u = dao.validar(user, pass);

            if (u.getUsuario() != null) {
                if (u.getEstado().equalsIgnoreCase("Activo")) {
                    if (u.getRol().getnombre().equalsIgnoreCase("AdminRRHH")) {
                        HttpSession sesion = request.getSession();
                        sesion.setAttribute("usuarioLogueado", u);
                        response.sendRedirect("Principal.jsp");
                    } else {
                        request.setAttribute("error", "acceso denegado .motivo" + u.getModo_inactivo());
                        request.getRequestDispatcher("Index.jsp").forward(request, response);
                    }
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
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
