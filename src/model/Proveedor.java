package model;

/**
 * Representa a un proveedor de servicios de Llanquihue Tour.
 */
public class Proveedor extends Persona {

    // Atributo
    private String tipoServicio;

    /**
     * Constructo de la clase Proveedor
     * 
     * @param nombre nombre del proveedor
     * @param rut rut del proveedor
     * @param telefono telefono del proveedor
     * @param correo correo del proveedor
     * @param direccion direccion del proveedor
     * @param tipoServicio tipo de servicio prestado por el proveedor
     */
    public Proveedor(String nombre, Rut rut, int telefono, String correo, Direccion direccion, String tipoServicio) {
        super(nombre, rut, telefono, correo, direccion);
        this.tipoServicio = tipoServicio;
    }

    //Metodo Get y Set
    
    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    
    /**
     * Sobreescribe el método toString().
     * Muestra la informacion del proveedor
     * @return datos del guia formateados a texto
     */ 
    @Override
    public String toString() {
        return super.toString() + "\nTipo     : Proveedor Externo\nServicio : " + tipoServicio;
    }
}