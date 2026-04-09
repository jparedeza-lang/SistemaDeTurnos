package Config;
import java.sql.*;


public class Conexion {
 
  Connection con;
  public Conexion(){
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        con=DriverManager.getConnection("jdbc:mysql://localhost:3308/ controdeturnos?serverTimezone=UTC","root","");
        
        } catch(Exception e ){         
          System.err.println("error"+e );
        }
    }
    public Connection getConnection(){
    return con;
    }
}

