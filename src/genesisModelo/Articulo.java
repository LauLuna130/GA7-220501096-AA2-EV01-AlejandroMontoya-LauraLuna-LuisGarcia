/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genesisModelo;

/**
 *
 * @author crist
 */
import java.sql.Date;


/**
 * Clase que representa el modelo de datos para la tabla 'articulos'.
 * Contiene los atributos, constructores y métodos de acceso.
 * Basado en el Diagrama de Clases, Modelo EER y Base de datos del sistema.
 */
public class Articulo {
    // --- Atributos de la clase ---
    // Corresponden a las columnas de la tabla 'articulos'
    private int idArticulo;
    private String titulo;
    private String url;
    private String descripcion;
    private String fuente;
    private Date fechaPublicacion;
    private int activo;
    /*Se utiliza "int activo" para que la conversion de los datos o mapeacion desde 
    * la base de datos a el codigo no tenga errores y sea exacta
    */
    
     // --- Constructores ---
    // Un constructor vacío y uno con todos los atributos.

    /**
     * Constructor vacío, para que ciertos frameworks y librerías de Java (como los que se usan para 
     * mapear los objetos de la base de datos a clases) puedan crear una instancia de la clase sin tener 
     * que pasarle valores iniciales. Luego, con los métodos set, se le asignan valores a sus atributos uno por uno.
     */
    public Articulo() {
    }
    
    /**
     * Constructor completo.
     * Permite inicializar todos los atributos del objeto al crearlo.
     * Además sirve, por ejemplo, cuando se vaya a leer un REGISTRO completo de la base de datos, 
     * donde el programa obtendrá todos los valores de las columnas y los pasará directamente a este constructor 
     * para crear el objeto Articulo.
     */
    public Articulo(int idArticulo, String titulo, String url, String descripcion, String fuente, java.sql.Date fechaPublicacion, int activo) {
        this.idArticulo = idArticulo;
        this.titulo = titulo;
        this.url = url;
        this.descripcion = descripcion;
        this.fuente = fuente;
        this.fechaPublicacion = fechaPublicacion;
        this.activo = activo;
    }
    
    // --- Métodos Getters y Setters ---
    // Permiten acceder o leer (get) y  establecer o modificar (set): los valores de los atributos

    public int getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public Date getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }
    
    //-- Método toString()--
    //Para obtener una representacion en String (Texto) del Objeto
    @Override
    public String toString(){
        return "Articulo{" + 
                "idArticulo=" + idArticulo + 
                ", titulo='" + titulo + '\'' +
                ", url='" + url + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fuente='" + fuente + '\'' +
                ", fechaPublicacion=" + fechaPublicacion +
                ", activo=" + activo +
                '}';
    }
}

