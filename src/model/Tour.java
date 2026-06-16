package model;

/**
 * Clase principal que guarda informacion de los Tour
 * 
 */
public class Tour {

    // Atributos de la clase
    private int id;
    private String nombre;
    private String tipo;
    private int duracionHoras;
    private int precio;

    // Constructor vacio
    public Tour() {
        this.id = 1;
        this.nombre = "nombre tour";
        this.tipo = "tipo tour";
        this.duracionHoras = 1;
        this.precio = 10000;
    }

    // Constructor con parametros
    public Tour(int id, String nombre, String tipo, int duracionHoras, int precio) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
    }

    // Metodos getter y setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    // Metodo toString para mostrar la informacion del objeto
    @Override
    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Tipo: " + tipo +
                " | Duracion: " + duracionHoras + " horas" +
                " | Precio: $" + precio;
    }
}
