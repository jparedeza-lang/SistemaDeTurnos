/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;
import java.util.List;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Modelo.usuarios;
import ModeloDAO.UsuarioDAO;

/**
 *
 * @author cesar
 */
public class GestionUsuario extends HttpServlet {
    
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
  throws ServletException, IOException{
         doPost(request, response);      
          }
        
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response  )
          throws ServletException, IOException{
        
        
        String accion =request.getParameter("accion");
        UsuarioDAO dao =new UsuarioDAO();
        usuarios u = new usuarios();
        
        try{
            if(accion.equalsIgnoreCase("guardar")){
                u.setDpi(request.getParameter("textDpi"));
                u.setNombre(request.getParameter("textNombre"));
                u.setUsuario(request.getParameter("textUser"));
                u.setCorreo(request.getParameter("textMail"));
                u.setPassword(request.getParameter("textPassword"));
                u.setArea(request.getParameter("textArea"));
                u.setEstado("activo");
                u.setTurno(request.getParameter("Turno"));
                u.setEstado(request.getParameter("Estado"));
                
                int r= dao.agregar(u);
                
                
                if(r  > 0){
                
                  request.setAttribute("Mensaje","Se Creo Correctamente");
                  
                
                }else{
                
                request.setAttribute("error", "No se pudo agregar al empleado");
                
                }
                
               
                request.getRequestDispatcher("agregarEmpleado.jsp").forward(request, response);
            }   
        
         
            
             else if(accion.equalsIgnoreCase("listar")){
                 List<usuarios> listaCompleta=dao.Listar();
                 request.setAttribute("listaUsuarios",listaCompleta);
                 request.getRequestDispatcher("ConsultarUsuario.jsp").forward(request, response);
               
                 }
            
             else if (accion.equalsIgnoreCase("buscar")){
                        String nombreBusqueda =request.getParameter("textbusqueda");
                        List lista=dao.Buscar(nombreBusqueda);
                        
                        request.setAttribute("listaUsuarios",lista);
                        request.getRequestDispatcher("ConsultarUsuario.jsp").forward(request, response);
                        
                        
                        }
        }catch (Exception e ){
                
                System.err.println("error en registrar usuario"+e.getMessage() );
                
                
                } 
        
        
        
        
    }



  
   
}







