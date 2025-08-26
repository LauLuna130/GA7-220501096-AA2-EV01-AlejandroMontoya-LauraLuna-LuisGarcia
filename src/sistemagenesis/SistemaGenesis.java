/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemagenesis;

/**
 *
 * @author crist
 */
//Importaciones necesarias para las pruebas
import genesisModelo.Articulo; //Para crear el Objeto que se va a utilizar
import genesisControlador.ArticuloDAO; //Para usar el metodo que se conecta con la BD
import java.sql.Date; //Para poder usar el tipo de dato 'Date' que necesita el campo 'fechaPublicacion'.
import java.util.List; // Representa una lista ordenada de objetos. 
    /* Se utiliza ya que el método 'obtenerArticulos()' de la clase ArticuloDAO 
    * (del Paquete genesisControlador) devuelve un objeto de este tipo.
    */
        
public class SistemaGenesis {
    //Empezamos la ejecucion con la siguiente clase Principal que contiene la LOGICA de la "Prueba"
    public static void main (String[] args) {
        
        //PRUEBA del metodo "registrarArticulo" (de la primera parte del CRUD = Created / Crear)
        
        // --- Creamos un objeto "Articulo" con los datos a insertar ---
        /* Declaramos una variable llamada "articuloNuevo" del tipo "Articulo" que cree una nueva instancia 
        * (un nuevo objeto) de esa clase, para guardar los datos de un artículo.
        */
        Articulo articuloNuevo = new Articulo();
        
        /* Ahora usamos los métodos 'set' de la clase Articulo (del Paquete genesisModelo) para llenar la nueva instancia 
        * vacía con los datos que se quieren insertar en la base de datos. 
        */
        articuloNuevo.setTitulo("10 tendencias innovadoras de interiorismo y decoración");
        articuloNuevo.setUrl("https://www.revistaad.es/articulos/tendencias-interiorismo-decoracion-muebles-bano-cocina-interior-exterior");
        articuloNuevo.setDescripcion("La sostenibilidad y una mayor conexión con la naturaleza marcan la hoja de ruta de diseñadores y arquitectos.");
        articuloNuevo.setFuente("Revista AD España");
        articuloNuevo.setFechaPublicacion(Date.valueOf("2025-06-19"));
        articuloNuevo.setActivo(1);
        
         // --- 2. Creamos otro objeto pero "ArticuloDAO" para manejar la inserción ---
         /* Creamos un objeto 'articuloDAO' para poder usar todos los métodos (CRUD) que se codificaron 
         * en la clase ArticuloDAO (del Paquete genesisControlador), la cual es como el "gestor" que sabe cómo 
         * hablar con la base de datos.
        */
         ArticuloDAO articuloDAO = new ArticuloDAO();
         
         // --- 3. Llamamos al método de inserción y guardamos el resultado ---
         /* Llamamos al método 'registrarArticulo' que creamos en la clase ArticuloDAO y se le asigna el objeto 
         * "articuloNuevo" que se creo al principio (con los atributos que se habian definido en la clase de Articulo 
         * del paquete genesisModelo).
         */
         boolean exito = articuloDAO.registrarArticulo(articuloNuevo);
         /* El método intentara insertar el objeto en la base de datos y devuelvera 
         * 'true' si lo logra o 'false' si falla. Guardamos ese resultado en la variable 'exito'
         */
         
         // --- 4. Verificar el resultado y mostrar un mensaje ---
         //Para saber a cual "Prueba" pertenece el Resultado de la Ejecucion, mostramos el siguiente texto:
        System.out.println("--- 1. INSERTANDO ARTICULO ---");
        
        
        if (exito) {
            System.out.println("¡ÉXITO! Artículo insertado en la base de datos.");
            System.out.println("------------------------------------");
        } else {
            System.out.println("ERROR: No se pudo insertar el artículo.");
            System.out.println("------------------------------------");
        }
        /* Para finalizar esta PRIMER Prueba, se utiliza una simple condicional, donde Si la variable 'exito' es 'true',
         * significa que la inserción funcionó y se muestra el mensaje de éxito. Pero Si es 'false', significa que 
         * hubo un error y mostramos el mensaje de error.
         */
    
        
        //PRUEBA del metodo "obtenerArticulos" (de la segunda parte del CRUD = Read / Leer-Consultar)
        
        // --- 1. Separamos las Pruebas del CRUD en la Consola ---
        //Para saber a cual "Prueba" pertenece el Resultado de la Ejecucion, mostramos el siguiente texto:
        System.out.println("--- 2. OBTENIENDO TODOS LOS ARTÍCULOS ---");
        
        // --- 2. Listamos los Articulos a Mostrar ---
        // Declaramos una variable "listaArticulos" de tipo "List", que contiene los objetos de tipo "Articulo".
        List<Articulo> listaArticulos = articuloDAO.obtenerArticulos();
        /* Aqui llamamos al método "obtenerArticulos()" del objeto ArticuloDAO (del Paquete de genesisControlador) y, como 
        * este método devuelve una lista de artículos, se guarda entonces en la variable 'listaArticulos'.
        */
    
        // --- 3. Mostramos el resultado de la consulta ---
        // Utilizamos una condicional que verifique si la lista de artículos está vacía.
        if (listaArticulos.isEmpty()) {
            // Si el método "obtenerArticulos()" no encontró nada, esta condición será verdadera.
            System.out.println("NO se encontraron artículos en la base de datos.");
        } else {
            // Si la lista NO está vacía, entra en este bloque.
            System.out.println("Se encontraron " + listaArticulos.size() + " artículo(s).");
            System.out.println("------------------------------------");
            
            /* Este es un bucle "for-each". Es la forma más sencilla de recorrer una lista en Java.
            * Por cada "articulo" en la "listaArticulos", se ejecuta el código que está dentro del bucle:
            */
            for (Articulo articulo : listaArticulos) {
                System.out.println(articulo.toString());
            }   
            /* Aquí usamos el método 'toString()' que se definio en la clase Articulo 
            * (del Paquete geensisModelo), con la informacion de las columnas de la tabla de Artiuclos.
            * Este método formatea los datos del objeto en una cadena de texto fácil de leer para mostrarla en la consola 
            * (tipo una mini interfaz).
            */
       
            System.out.println("------------------------------------");
        }
        
        
        //PRUEBA del metodo "actualizarArticulo" (de la tercera parte del CRUD = Update / Actualizar)
        
        //--- 1. Obtenemos el ID del artículo que se acaba de crear (el último de la lista)---
        /* Creamos una variable de tipo entero (int) para guardar el ID. Se inicializa en 
        * -1 como un valor "seguro" o "nulo" para indicar que aún no tiene un ID real.
        */
        int idArticuloCreado = -1;
        
        //--- 2. Condicional que asegure que la lista de artículos no esté vacía antes de intentar obtener un ID.---
        if (!listaArticulos.isEmpty()) {//La exclamación (!) invierte la condición. Si la lista *no* está vacía, el código de adentro se ejecuta.
            idArticuloCreado = listaArticulos.get(listaArticulos.size() - 1).getIdArticulo();
            //Una vez que tenemos el objeto Articulo, usamos su método get para obtener el valor del ID.
            }
        
        //--- 3. Condicional que verifique que el ID obtenido en el paso anterior sea válido ---
        //Si es -1, significa que no se encontró ningún artículo y se salta esta prueba.
        if (idArticuloCreado != -1) {
            //Para saber a cual "Prueba" pertenece el Resultado de la Ejecucion, mostramos el siguiente texto:
            System.out.println("--- 3. ACTUALIZANDO EL ARTÍCULO CON ID #" + idArticuloCreado + " ---");
            
            
            //--- 4. Creamos un nuevo objeto de tipo Articulo para guardar los nuevos datos que queremos actualizar.---
             Articulo articuloActualizar = new Articulo();
             
            /* Unimos el objeto de Java con la fila de la base de datos, usando el ID que obtuvimos en el paso 1.
            * Asi, el método de actualización sabra cuál artículo modificar.
            */
            articuloActualizar.setIdArticulo(idArticuloCreado);
            
            /* Llenamos el resto de los atributos del objeto con los datos nuevos que queremos.
            * Y modificamos el campo "activo" con 0. 
            */
            articuloActualizar.setTitulo("Título ACTUALIZADO para la Prueba");
            articuloActualizar.setUrl("https://www.prueba.com/actualizado");
            articuloActualizar.setDescripcion("Este artículo fue actualizado para la prueba del CRUD.");
            articuloActualizar.setFuente("Prueba Actualizacion");
            articuloActualizar.setFechaPublicacion(Date.valueOf("2025-08-25"));
            articuloActualizar.setActivo(0);
            
            //--- 5. Obtenemos el resultado de la actualizacion ---
            /* Llamamos al método actualizarArticulo en ArticuloDAO  y le pasamos el objeto con los datos nuevos. 
            * El método nos devuelve 'true' o 'false', y guardamos el resultado.
            */
            boolean exitoActualizacion = articuloDAO.actualizarArticulo(articuloActualizar);
            if (exitoActualizacion) {
                System.out.println("EXITO: Artículo actualizado.");
            } else {
                System.out.println("ERROR: No se pudo actualizar el artículo.");
            }
        }
        System.out.println("------------------------------------");
         
        //--- 6. Mensaje (RELEYENDO) para ver el Articulo Actualizado ---
        System.out.println("- RELEYENDO PARA VER EL ARTÍCULO ACTUALIZADO -");
        /* Volvemos a llamar al método para obtener la lista de artículos. Esto es importante para que el programa 
        * lea los cambios que acabamos de hacer en la base de datos, ya que si no hiciéramos esto, el programa seguiría 
        * usando la lista antigua (del paso de Consulta) y no veríamos los cambios.
        */
        listaArticulos = articuloDAO.obtenerArticulos();
        
        //--- 7. Recorremos la nueva lista y la mostramos el cambio de TODOS los datos. ---
        for (Articulo a : listaArticulos) {
            System.out.println(a.toString());
        }
        System.out.println("------------------------------------");
        
        
        //PRUEBA del metodo "ACTIVAR" un Artículo por su ID = SIGUIENDO EL DIAGRAMA DE CLASES (Sigue siendo parte de una ACTUALIZACION) --
        // --- 7. Probando la Activacion (activo = 1) ---
        /* Llamamos al método específico de activacion Declarado en ArticuloDAO. En este caso, solo se necesita el ID 
        del artículo. El método desde ArticuloDAO se encarga de cambiar el estado de la columna 'activo' a 1.
        */
        int idArticuloActivar = 7;
        System.out.println("--- 3.1. ACTIVANDO EL ARTÍCULO CON ID " + idArticuloActivar + " ---");
        boolean exitoActivacion = articuloDAO.activarArticulo(idArticuloActivar);    
        if (exitoActivacion) {
            System.out.println("EXITO: Artículo " + idArticuloActivar + " activado correctamente.");
        } else {
            System.out.println("ERROR: No se pudo activar el artículo " + idArticuloActivar + ".");
        }
        System.out.println("------------------------------------");
       
        // - RELEYENDO PARA VER LA DESACTIVACIÓN -
        System.out.println("- RELEYENDO PARA VER QUE EL ESTADO CAMBIÓ EN EL ARTÍCULO " + idArticuloActivar + " -");
        listaArticulos = articuloDAO.obtenerArticulos();
        for (Articulo a : listaArticulos) {
            System.out.println(a.toString());
        }
        System.out.println("------------------------------------");
        
        //PRUEBA del metodo "DESACTIVAR" un Artículo por su ID = SIGUIENDO EL DIAGRAMA DE CLASES (Sigue siendo parte de una ACTUALIZACION) --
        // --- 8. Probando la Desactivacion (activo = 0) ---
        int idArticuloDesactivar = 3;
        System.out.println("--- 3.2. DESACTIVANDO EL ARTÍCULO CON ID " + idArticuloDesactivar + " ---");
        boolean exitoDesactivacion = articuloDAO.desactivarArticulo(idArticuloDesactivar);
        if (exitoDesactivacion) {
            System.out.println("EXITO: Artículo " + idArticuloDesactivar + " desactivado correctamente.");
        } else {
            System.out.println("ERROR: No se pudo desactivar el artículo " + idArticuloDesactivar + ".");
        }
        System.out.println("------------------------------------");
        
        // - RELEYENDO PARA VER LA DESACTIVACIÓN -
        System.out.println("- RELEYENDO PARA VER QUE EL ESTADO CAMBIÓ EN EL ARTÍCULO " + idArticuloDesactivar + " -");
        listaArticulos = articuloDAO.obtenerArticulos();
        for (Articulo a : listaArticulos) {
            System.out.println(a.toString());
        }
        System.out.println("------------------------------------");
        
        
        //PRUEBA del metodo "eliminarArticulo" (de la ultima parte del CRUD = DELETED / Eliminar)
        //--- 1. Aseguramos que la prueba se ejecute solo si se logró crear un artículo al inicio ---
        if (idArticuloCreado != -1) {
            //Para saber a cual "Prueba" pertenece el Resultado de la Ejecucion, mostramos el siguiente texto:
            System.out.println("--- 4. ELIMINANDO EL ARTÍCULO CON ID " + idArticuloCreado + " ---");
            
            //--- 2. Eliminamos una Fila de la Tabla ---
            /* Se llama al método "eliminarArticulo" de la clase "ArticuloDAO" y se le pasa el "idArticuloCreado". Este 
            * método, dentro del ArticuloDAO, ejecutará la sentencia SQL: "DELETE FROM articulos WHERE id_articulo = ?"
            */
            boolean exitoEliminacion = articuloDAO.eliminarArticulo(idArticuloCreado);
            
            // El método devuelve `true` si se eliminó una fila o `false` si hubo un error.
            if (exitoEliminacion) {
                System.out.println("EXITO: Artículo eliminado.");
            } else {
                System.out.println("ERROR: No se pudo eliminar el artículo.");
            }
        }
        System.out.println("------------------------------------");
        
        //--- 3. ULTIMA lectura para confirmar la Eliminacion ---
        System.out.println("--- LECTURA FINAL PARA CONFIRMAR LA ELIMINACIÓN ---");
        
        // Volvemos a llamar al método para obtener todos los artículos.
        listaArticulos = articuloDAO.obtenerArticulos();
        
        // Si la eliminación fue exitosa, el artículo de prueba ya no debería aparecer en esta lista.
       if (listaArticulos.isEmpty()) {
            // Si la lista está vacía, la prueba fue exitosa.
            System.out.println("No se encontraron artículos. Se borraron correctamente.");
        } else {
            // Si la lista no está vacía, se imprimen los artículos restantes para que confirmes que el artículo de prueba ya no está.
            System.out.println("Se encontraron " + listaArticulos.size() + " artículo(s).");
            for (Articulo a : listaArticulos) {
                System.out.println(a.toString());
            }
        }
        System.out.println("------------------------------------");
        System.out.println("\n--- PRUEBAS DEL CODIGO COMPLETADAS Y FINALIZADAS ---");
    }
}
