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
                               
<<<<<<< HEAD
    try{
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, password);
        rs= ps.executeQuery();              
        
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
            u.setUsuario(rs.getString("usuario"));
            u.getRol().setnombre(rs.getString("nombre_rol"));
            
        } 
    } catch (Exception e){
            System.err.println("error en la validacion"+e); 
    } return u; 
   }    


     public int agregar(usuarios u ){
         
         String sql="INSERT INTO usuarios (dpi,nombre,usuario,password,estado,correo,turno,area)VALUES(?,?,?,?,?,?,?,?)";
          int r =0;
          
          try{
          con= cn.getConnection();
          ps=con.prepareStatement(sql);
          
          ps.setString(1, u.getDpi());
          ps.setString(2, u.getNombre());
          ps.setString(3, u.getUsuario());
          ps.setString(4, u.getPassword());
          ps.setString(5, u.getEstado());
          ps.setString(6, u.getCorreo());
          ps.setString(7, u.getTurno());
          ps.setString(8, u.getArea());
     
          r=ps.executeUpdate();
          }catch(Exception e ){
          System.err.println("Credenciales Incorrectas"+e);

          
          }
          return r;
     
     
     }

    public List<usuarios>Buscar(String nombre ){
        
        List<usuarios> lista=new ArrayList<>();
        String sql ="SELECT * FROM usuarios WHERE nombre LIKE ?";
        
        try{
        
        con=cn.getConnection();
        ps=con.prepareStatement(sql);
        ps.setString(1,"%"+ nombre +"%");
        rs=ps.executeQuery();
        
         while (rs.next()){
            
            usuarios u = new usuarios();
            u.setUsuario(rs.getString("usuario"));
            u.setNombre(rs.getString("nombre"));
            u.setTurno(rs.getString("turno"));
            u.setArea(rs.getString("area"));
            u.setEstado(rs.getString("estado"));
            lista.add(u);           
          } 
        
        }catch(Exception e){
        
            System.err.println("error"+e);
        }
        return lista;
    
    
    }
         
     public List<usuarios>Listar(){
         List<usuarios> lista = new ArrayList<>();
         String sql="SELECT * FROM usuarios";
         
         try{
             con=cn.getConnection();
             ps=con.prepareStatement(sql);
             rs=ps.executeQuery();
             while(rs.next()){
                 usuarios u = new usuarios();
                 u.setNombre(rs.getString("nombre"));
                 u.setUsuario(rs.getString("usuario"));
                 u.setTurno(rs.getString("turno"));
                 u.setArea(rs.getString("area"));
                 u.setEstado(rs.getString("estado"));
                 lista.add(u);            
             }
         
         }catch(Exception e ){
         System.err.println("error"+e);
         }
     
     return lista;
     }
}


       





=======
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
>>>>>>> 23489805e58956181b499198c19f6fd07344f3d2
