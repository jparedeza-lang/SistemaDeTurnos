
package Config;



public class prueba {
    public static void main(String[] args) {
        Conexion c = new Conexion();
        if (c.getConnection() != null) {
            System.out.println("La base de datos está lista para usarse.");
        } else {
            System.out.println("Algo falló, revisa tu WampServer.");
        }
    }
}