package model;

/**
 * Representa la dirección física de un colaborador o cliente de Llanquihue Tour.
 * Esta clase se utiliza como parte de la composición dentro de la clase Persona.
 */
public class Direccion {

    // Atributos de la dirección
    private String calle;
    private String ciudad;
    private String region;
    private int numero;

    /**
     * Constructor de la clase Direccion.
     * 
     * @param calle nombre de la calle
     * @param numero número de la dirección
     * @param ciudad ciudad donde vive el cliente
     * @param region región donde vive el cliente
     */
    public Direccion(String calle, int numero, String ciudad, String region) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.region = region;
    }

    // Métodos get y set

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
    
    /**
     * Sobreescritura del método toString para representar el objeto como texto.
     * 
     * @return dirección formateada como texto
     */
    @Override
    public String toString() {
        return calle + " #" + numero + ", " + ciudad + ", Region de " + region;
    }
}