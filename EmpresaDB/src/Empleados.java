

/**
 *
 * @author m1238
 */


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Empleados {
    
    public static void listarEmpleados() {

        try {
            Connection conexion = ConexionBD.conectar();
            Statement stmt = conexion.createStatement();

            String sql = "SELECT * FROM empleados";
            ResultSet resultado = stmt.executeQuery(sql);

            System.out.println("LISTA DE EMPLEADOS:");
            while (resultado.next()) {
                System.out.println(
                    resultado.getInt("id") + " - " +
                    resultado.getString("nombre") + " - " +
                    resultado.getString("departamento")
                );
            }

            conexion.close();

        } catch (Exception e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
    }
    
}
