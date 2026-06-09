package model;

/**
 * Representa a una persona asociada a Llanquihue Tour.
 * Actúa como la clase base general del dominio para el ecosistema de la agencia.
 */
public class Persona {
    
    // Atributos privados
    private String nombre;
    private Rut rut;
    private int telefono; 
    private String correo;
    private Direccion direccion;

    /**
     * Constructor de la clase Persona.
     * 
     * @param nombre nombre de la persona
     * @param rut rut de la persona
     * @param telefono telefono de la persona
     * @param correo correo de la persona
     * @param direccion direccion de la persona
     */
    public Persona(String nombre, Rut rut, int telefono, String correo, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    // Métodos Getter y Setter
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
    
    /**
     * Sobreescribe el método toString().
     * Muestra la informacion de la persona
     * @return datos de la persona formateados a texto
     */
    @Override
    public String toString() {
        return "===== DATOS DE LA PERSONA =====\n" +
               "Nombre   : " + nombre + "\n" +
               "RUT      : " + rut + "\n" +
               "Telefono : " + telefono + "\n" +
               "Correo   : " + correo + "\n" +
               "Direccion: " + direccion;
    }
}