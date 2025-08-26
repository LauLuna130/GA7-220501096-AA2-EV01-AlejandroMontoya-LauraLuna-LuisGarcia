/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genesisConexionXampp;

/**
 *
 * @author crist
 */

// Importaciones de clases necesarias para la conexión
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionXampp {
    
    // 1. Variables de conexión (finales, por lo que no pueden cambiar)
    /* Se define la Ubicación de la base de datos y 
    * las credenciales para acceder a la base de datos. 
    * Para XAMPP, el usuario por defecto es root y la contraseña está vacía.
    */   
    private static final String URL = "jdbc:mysql://localhost:3306/genesisdb";
    private static final String Usuario = "root";
    private static final String Contraseña = "";
    
    // 2. Objeto de conexión que se usara en toda la aplicacion (inicialmente sin conexión, por eso es null)
    /* Una vez que el método obtenerConexion() se ejecute correctamente, 
    * el valor de null se reemplaza por el objeto de conexión real.
    */
    private static Connection conexion = null;
    
    // 3. Método para obtener la conexión
    public static Connection obtenerConexion() {
        try {
            // 4. Cargar el driver JDBC en la memoria de la aplicación
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 5. Establecer la conexión
            /* Este método le pide al DriverManager que use el driver de la libreria para establecer 
            * la conexión real con la base de datos, usando la URL y las credenciales se definieron. 
            * Si los datos son correctos, el resultado se guarda en nuestra variable "conexion = null".
            */
            conexion = DriverManager.getConnection(URL, Usuario, Contraseña);
            System.out.println("Conexión exitosa a la base de datos de Xampp.");
            
        // 6. Manejadores de excepciones (Mensajes de error)
        } catch (SQLException e) {
            System.err.println("Error de conexión a la base de datos: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver JDBC: " + e.getMessage());
        }
        
        // 7. Retornar el objeto de conexión
        return conexion;
    }
    
    // 8. Método para cerrar la conexión
    /* si la conexión no es null (es decir, si está abierta), intenta cerrarla. 
    * Esto se hace dentro de un try-catch para manejar cualquier error que pueda ocurrir al intentar cerrarla.
    */
    public static void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}

