/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genesisControlador;

/**
 *
 * @author crist
 */

//Importacion de clases necesarias
import genesisModelo.Articulo; /* Se necesita esta clase para poder crear y devolver objetos Articulo*/
import genesisConexionXampp.ConexionXampp; /* Se necesita esta clase para para obtener la conexion a la base de datos*/
import java.sql.Connection;
import java.sql.PreparedStatement; /*Para prepara y ejecutar las sentencias SQL*/
import java.sql.ResultSet; /*Para guardar el resultado de una consulta SELECT*/
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArticuloDAO {
    
    //Comenzamos empleando la funcionalidad de INSERCION / Primera parte del CRUD = C de Create(Crear) 
    
    //-- Método para INSERTAR un Nuevo Articulo en la Basse de Datos --
    public boolean registrarArticulo(Articulo articulo) {
        /*La sentencia SQL para insertar Datos.
        * Se utiliza "?" para evitar inyecciones SQL (una manipulacion maliciosa de la consulta de la BD
        */
        String sql = "INSERT INTO articulos (titulo, url, descripcion, fuente, fecha_publicacion, activo) VALUES (?,?,?,?,?,?)";
        
        //Creamos una conexion y una declaracion preparada
        Connection conn = null;
        PreparedStatement ps = null; //Guardara la sentencia SQL preparada que se va a ejecutar
        
        //Bloque "try-catch-finally" para manejar errores y asegurar cierres correctos.
        try {
            //Obtenemos la conexión a la Base de Datos
            conn = ConexionXampp.obtenerConexion();
            
            //Preparamos la sentencia SQL
            ps = conn.prepareStatement(sql);
            
            //Asignamos los Valores (VALUES) del objeto Articulo a los "?" de la sentencia SQL (String sql)
            /* "ps.set...": le dice a PreparedStatement que el valor del primer ? (el 1)sera el titulo del articulo
            * que se obtiene usando el metodo getTitutlo() del objeto articulo. Y asi sucecivamente con los otros valores.
            */
            ps.setString(1, articulo.getTitulo());
            ps.setString(2, articulo.getUrl());
            ps.setString(3, articulo.getDescripcion());
            ps.setString(4, articulo.getFuente());
            ps.setDate(5, articulo.getFechaPublicacion());
            ps.setInt(6, articulo.getActivo());
            
            //Ejecutamos la insercion
            int filasAfectadas = ps.executeUpdate();
            /*Se ejecuta la sentencia SQL y devuelve un numero entero que indica cuantas filas de la base de datos fueron afectadas*/
            //Si se inserto al menos una fila, la operacion fue exitosa
            return filasAfectadas > 0;   
            
        } catch (SQLException e){
            //Si hay un error SQL, se muestra el error en la consola
            System.err.println("Error al insertar el articulo: " + e.getMessage());
            return false;

        } finally {
            //Cerramos la conexion y la declaracion para liberar recursos
            ConexionXampp.cerrarConexion(conn);
            if (ps != null){
                try {
                    ps.close();
                }catch (SQLException e){
                    System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                }
            }
        }
    }
    
    //Seguimos con la funcionalidad de CONSULTA / Segunda parte del CRUD = R de READ (leer)
    
    //-- Método para OBTENER todos los artículos de la base de datos --
    /*Este método se encargará de recuperar todos los artículos de la base de datos y devolverlos en una lista.*/
    public List<Articulo> obtenerArticulos() {
        // Creamos una lista para guardar los objetos Articulo que obtengamos de la base de datos.
        List<Articulo> articulos = new ArrayList<>();
        // La sentencia SQL para consultar todos los datos de la tabla.
        String sql = "SELECT * FROM articulos";
        
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null; // ResultSet guardará el resultado de la consulta.
        
        //Bloque "try-catch-finally" para manejar errores y asegurar cierres correctos.
        try {
            // Obtenemos la conexión a la base de datos
            conn = ConexionXampp.obtenerConexion();
            
            // Preparamos la sentencia SQL
            ps = conn.prepareStatement(sql);
            
            // Ejecutamos la consulta y guardamos el resultado en un ResultSet
            rs = ps.executeQuery();

            // Iteramos sobre cada fila del resultado
            while (rs.next()) {
                // Creamos un nuevo objeto Articulo para cada fila
                Articulo articulo = new Articulo();

                // Asignamos los valores de las columnas del resultado al objeto
                articulo.setIdArticulo(rs.getInt("id_articulo"));
                articulo.setTitulo(rs.getString("titulo"));
                articulo.setUrl(rs.getString("url"));
                articulo.setDescripcion(rs.getString("descripcion"));
                articulo.setFuente(rs.getString("fuente"));
                articulo.setFechaPublicacion(rs.getDate("fecha_publicacion"));
                articulo.setActivo(rs.getInt("activo"));

                // Añadimos el objeto Articulo a nuestra lista
                articulos.add(articulo);
            }
            
        } catch (SQLException e) {
            //Si hay un error SQL, se muestra el error en la consola
            System.err.println("Error al obtener los artículos: " + e.getMessage());
            
        } finally {
            // Cerramos los recursos para liberar la memoria y la conexión
            ConexionXampp.cerrarConexion(conn);
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                }
            }
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        // Devolvemos la lista de artículos
        return articulos;
    }
    
    //Seguimos con la funcionalidad de ACTUALIZACION / Tercera parte del CRUD = U de UPDATE (Actualizar)
    
    //-- Método para ACTUALIZAR un Artículo existente en la Base de Datos --
    public boolean actualizarArticulo(Articulo articulo) {
        
        /*La sentencia SQL para actualizar los datos. Se utiliza '?' para la seguridad. 
        * Aqui el orden de los signos de interrogación en la sentencia SQL, nos dice donde 
        * el PreparedStatement (ps) va a generar aquella sentencia.
        */
        String sql = "UPDATE articulos SET titulo=?, url=?, descripcion=?, fuente=?, fecha_publicacion=?, activo=? WHERE id_articulo=?";
        
        Connection conn = null;
        PreparedStatement ps = null;
        
        //Bloque "try-catch-finally" para manejar errores y asegurar cierres correctos.
        try {
            // Obtenemos la conexión a la base de datos
            conn = ConexionXampp.obtenerConexion();
            
            // Preparamos la sentencia SQL
            ps = conn.prepareStatement(sql);
            
            // Asignamos los nuevos valores a los '?'
            ps.setString(1, articulo.getTitulo());
            ps.setString(2, articulo.getUrl());
            ps.setString(3, articulo.getDescripcion());
            ps.setString(4, articulo.getFuente());
            ps.setDate(5, articulo.getFechaPublicacion());
            ps.setInt(6, articulo.getActivo());
            
            // Aquí asignamos el ID del artículo que queremos actualizar
            ps.setInt(7, articulo.getIdArticulo());
            
            // Ejecutamos la actualización y verificamos si se afectó alguna fila
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            //Si hay un error SQL, se muestra el error en la consola
            System.err.println("Error al actualizar el artículo: " + e.getMessage());
            return false;
            
        } finally {
            // Cerramos los recursos para liberar la memoria y la conexión
            ConexionXampp.cerrarConexion(conn);
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                }
            }
        }
    }
        //-- Método para ACTIVAR un Artículo por su ID = SIGUIENDO EL DIAGRAMA DE CLASES (Sigue siendo parte de una ACTUALIZACION) --
        public boolean activarArticulo(int idArticulo) {
            // La sentencia SQL para cambiar el estado de 'activo' a 1
            String sql = "UPDATE articulos SET activo = 1 WHERE id_articulo = ?";
        
            Connection conn = null;
            PreparedStatement ps = null;

            try {
                conn = ConexionXampp.obtenerConexion();
                ps = conn.prepareStatement(sql);
                ps.setInt(1, idArticulo);

                int filasAfectadas = ps.executeUpdate();
                return filasAfectadas > 0;

            } catch (SQLException e) {
                System.err.println("Error al activar el artículo: " + e.getMessage());
                return false;
            } finally {
                ConexionXampp.cerrarConexion(conn);
                if (ps != null) {
                    try {
                        ps.close();
                    } catch (SQLException e) {
                        System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                    }
                }
            }
        }

        //-- Método para DESACTIVAR un Artículo por su ID = SIGUIENDO EL DIAGRAMA DE CLASES (Sigue siendo parte de una ACTUALIZACION)--
        public boolean desactivarArticulo(int idArticulo) {
            // La sentencia SQL para cambiar el estado de 'activo' a 0
            String sql = "UPDATE articulos SET activo = 0 WHERE id_articulo = ?";
        
            Connection conn = null;
            PreparedStatement ps = null;

            try {
                conn = ConexionXampp.obtenerConexion();
                ps = conn.prepareStatement(sql);
                ps.setInt(1, idArticulo);

                int filasAfectadas = ps.executeUpdate();
                return filasAfectadas > 0;

            } catch (SQLException e) {
                System.err.println("Error al desactivar el artículo: " + e.getMessage());
                return false;
            } finally {
                ConexionXampp.cerrarConexion(conn);
                if (ps != null) {
                    try {
                        ps.close();
                    } catch (SQLException e) {
                        System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                    }
                }
            }
        }
    
    //Seguimos con la funcionalidad de ELIMINACION / Ultima parte del CRUD = D de DELETE (Eliminar)
    
    //-- Método para ELIMINAR un Artículo de la Base de Datos --
    public boolean eliminarArticulo(int idArticulo) {
        // La sentencia SQL para eliminar un registro por su ID.
        String sql = "DELETE FROM articulos WHERE id_articulo=?";
        
        Connection conn = null;
        PreparedStatement ps = null;
        
        //Bloque "try-catch-finally" para manejar errores y asegurar cierres correctos.
        try {
            // Obtenemos la conexión a la base de datos
            conn = ConexionXampp.obtenerConexion();
            
            // Preparamos la sentencia SQL
            ps = conn.prepareStatement(sql);
            
            // Asignamos el ID del artículo que se va a eliminar
            ps.setInt(1, idArticulo);
            
            // Ejecutamos la eliminación y verificamos si se afectó alguna fila
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            //Si hay un error SQL, se muestra el error en la consola
            System.err.println("Error al eliminar el artículo: " + e.getMessage());
            return false;
            
        } finally {
            // Cerramos los recursos para liberar la memoria y la conexión
            ConexionXampp.cerrarConexion(conn);
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
                }
            }
        }
    }
    
}

