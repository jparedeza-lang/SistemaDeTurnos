package ModeloDAO;

import Config.Conexion;
import Modelo.roles;
import Modelo.usuarios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {   

    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs; 
    
    public usuarios validar(String nombre, String password){
        
        usuarios u = new usuarios();

        String sql = "SELECT u.*, r.nombre AS nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.rol_id = r.id " +
                     "WHERE u.usuario = ? AND u.password = ?";
                               
        try{
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, password);
            rs = ps.executeQuery();              
            
            if(rs.next()){    
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setArea(rs.getString("area"));
                u.setDpi(rs.getString("dpi"));
                u.setCorreo(rs.getString("correo"));
                u.setPassword(rs.getString("password"));
                u.setEstado(rs.getString("estado"));
                u.setModo_inactivo(rs.getString("modo_inactivo"));
                u.setPuesto(rs.getString("puesto"));
                u.setTurno(rs.getString("turno"));

                // 🔥 CORRECCIÓN DEL ROL (evita error)
                if(u.getRol() == null){
                    u.setRol(new roles());
                }
                u.getRol().setnombre(rs.getString("nombre_rol"));
            } 

        } catch (Exception e){
            System.err.println("error en la validacion " + e); 
        } 
        
        return u;
    }    
}