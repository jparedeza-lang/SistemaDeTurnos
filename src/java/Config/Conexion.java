package Config;
import java.sql.*;

public class Conexion {
 
  Connection con;
<<<<<<< HEAD
  public Conexion(){
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        con=DriverManager.getConnection("jdbc:mysql://localhost:3308/controdeturnos?serverTimezone=UTC","root","");
        
        } catch(Exception e ){         
          System.err.println("error"+e );
        }
    }
    public Connection getConnection(){
    return con;
    }
}
=======
>>>>>>> 23489805e58956181b499198c19f6fd07344f3d2

  public Conexion(){
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3308/controdeturnos?serverTimezone=UTC",
            "root",
            ""
        );
        
        System.out.println("✅ CONECTADO");
        
    } catch(Exception e ){         
        System.err.println("❌ ERROR: " + e );
    }
  }

  public Connection getConnection(){
    return con;
  }
}