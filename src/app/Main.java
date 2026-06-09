package app;

import model.Direccion;
import model.Rut;
import model.Cliente;
import model.Guia;
import model.Proveedor;
import model.Empleado;
import util.RutInvalidoException;

/**
 * Clase principal que ejecuta el prototipo del sistema para Llanquihue Tour,
 * demostrando la centralización de Clientes, Guías y Proveedores bajo una estructura común.
 */
public class Main {

    public static void main(String[] args) {
        
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        
        System.out.println("=== SISTEMA DE GESTIÓN CENTRALIZADO: LLANQUIHUE TOUR ===\n");

        try {
            // 1. Instanciar Direcciones
            Direccion dirCliente = new Direccion("San Martín", 450, "Llanquihue", "Los Lagos");
            Direccion dirGuia = new Direccion("Pérez Rosales", 1025, "Puerto Varas", "Los Lagos");
            Direccion dirProveedor = new Direccion("Costanera", 89 * 2, "Frutillar", "Los Lagos"); 
            Direccion dirEmpleado = new Direccion("O'Higgins", 320, "Llanquihue", "Los Lagos");
            
            // 2. Instanciar y validar RUT de manera unificada
            Rut rutCli = new Rut("15.432.189-7");
            Rut rutGui = new Rut("18.765.432-K");
            Rut rutProv = new Rut("76.543.210-K");
            Rut rutEmp = new Rut("10.987.654-3");

            // 3. Crear los distintos actores usando Herencia
            Cliente cliente = new Cliente("Carlos Pérez", rutCli, 987654321, "carlos@correo.cl", dirCliente, "Paseos Lacustres");
            Guia guia = new Guia("Ana Gómez", rutGui, 912345678, "ana.gomez@llanquihuetour.cl", dirGuia, "Alemán e Inglés");
            Proveedor proveedor = new Proveedor("Transportes del Lago Ltda.", rutProv, 652443322, "contacto@transllanquihue.cl", dirProveedor, "Transporte Marítimo/Lacustre");
            Empleado empleado = new Empleado("Luis Soto", rutEmp, 933445566, "luis.soto@llanquihuetour.cl", dirEmpleado, "Administrador de Operaciones");
            
            // 4. Mostrar la información unificada por consola
            System.out.println(cliente);
            System.out.println("\n---------------------------------------------\n");
            System.out.println(guia);
            System.out.println("\n---------------------------------------------\n");
            System.out.println(proveedor);
            System.out.println("\n---------------------------------------------\n");
            System.out.println(empleado);

        } catch (RutInvalidoException e) {
            System.err.println("Error de validación del negocio: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }
}