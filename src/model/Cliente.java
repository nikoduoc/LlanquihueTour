package model;

/**
 * Representa a un cliente de la agencia Llanquihue Tour.
 * Hereda la estructura común de Persona
 */
public class Cliente extends Persona {

    // Atributos
    private String preferenciaViaje;

    /**
     *  Constructor de la clase Cliente
     * 
     * Invoca su clase padre con super()
     * @param nombre nombre del cliente
     * @param rut rut del cliente
     * @param telefono telefono del cliente
     * @param correo correo del cliente
     * @param direccion direccion del cliente
     * @param preferenciaViaje Preferencias de viaje del cliente
     */
    public Cliente(String nombre, Rut rut, int telefono, String correo, Direccion direccion, String preferenciaViaje) {
        super(nombre, rut, telefono, correo, direccion);
        this.preferenciaViaje = preferenciaViaje;
    }

    //Metodos get y set
    
    public String getPreferenciaViaje() {
        return preferenciaViaje;
    }

    public void setPreferenciaViaje(String preferenciaViaje) {
        this.preferenciaViaje = preferenciaViaje;
    }

    

    /**
     * Sobreescribe el método toString().
     * @return datos del Cliente formateados a texto
     */
    @Override
    public String toString() {
        return super.toString() + "\nTipo     : Cliente\nPreferencia: " + preferenciaViaje;
    }
}