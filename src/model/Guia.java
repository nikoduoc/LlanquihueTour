package model;

/**
 * Representa a un guía turístico de Llanquihue Tour.
 */
public class Guia extends Persona {

    // Atributo
    private String idiomaCertificado;

    /**
     * Constructor de la clase Guia
     * 
     * @param nombre nombre del guia
     * @param rut rut del guia
     * @param telefono telefono del guia
     * @param correo correo del guia
     * @param direccion direccion del guia
     * @param idiomaCertificado idioma certificado del guia
     */
    public Guia(String nombre, Rut rut, int telefono, String correo, Direccion direccion, String idiomaCertificado) {
        super(nombre, rut, telefono, correo, direccion);
        this.idiomaCertificado = idiomaCertificado;
    }

    //Metodos Get y Set
    public String getIdiomaCertificado() {
        return idiomaCertificado;
    }

    public void setIdiomaCertificado(String idiomaCertificado) {
        this.idiomaCertificado = idiomaCertificado;
    }

    /**
     * Sobreescribe el método toString().
     * Muestra la informacion del guia
     * @return datos del guia formateados a texto
     */
    @Override
    public String toString() {
        return super.toString() + "\nTipo     : Guía Turístico\nIdioma   : " + idiomaCertificado;
    }
}