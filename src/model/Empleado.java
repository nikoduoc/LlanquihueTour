package model;

/**
 * Representa a un empleado o colaborador dentro de la agencia Llanquihue Tour.
 * 
 */
public class Empleado extends Persona {

    // Atributo específico de EMpleado
    private String cargo;

    /**
     * Constructor de la clase Empleado.
     * Utiliza 'super' para invocar el constructor de la clase base Persona.
     * 
     * @param nombre nombre del empleado
     * @param rut rut del empleado
     * @param telefono telefono del empleado
     * @param correo correo del empleado
     * @param direccion direccion del empleado
     * @param cargo cargo del empleado
     */
    public Empleado(String nombre, Rut rut, int telefono, String correo, Direccion direccion, String cargo) {
        super(nombre, rut, telefono, correo, direccion);
        this.cargo = cargo;
    }

    // Metodos get y set

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * Sobreescribe el método toString() combinando la información base
     * de la superclase con el atributo específico de esta subclase.
     */
    @Override
    public String toString() {
        return super.toString() + "\nCargo    : " + cargo;
    }
}