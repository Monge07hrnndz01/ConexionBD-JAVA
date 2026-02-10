
/**
 *
 * @author m1238
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionBD {
    
     public static Connection conectar() {
        Connection conexion = null;

        try {
            String url = "jdbc:mysql://localhost:3306/empresa"; 
            String usuario = "root";
            String contraseña = "Admin$1234"; 

            conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("Conexión exitosa a la base de datos");

        } catch (SQLException error) {
            System.out.println("Error de conexión: " + error.getMessage());
        }

        return conexion;
    }    
}




