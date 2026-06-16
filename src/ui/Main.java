package ui;

import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Ruta del archivo de texto
        String rutaArchivo = "files/tours.txt";

        // Se crea un objeto de la clase GestorDatos
        GestorDatos gestor = new GestorDatos();

        // Se carga la lista de tours desde el archivo
        ArrayList<Tour> tours = gestor.cargarTours(rutaArchivo);

        // Mostrar todos los tours cargados
        System.out.println("===== CATALOGO COMPLETO DE LLANQUIHUE TOUR =====");

        // Recorrer una lista de objetos
        for (Tour tour : tours) {
            System.out.println(tour);
        }

        // Filtrar tours de tipo gastronomico
        System.out.println("\n===== TOURS GASTRONOMICOS =====");
        for (Tour tour : tours) {
            if (tour.getTipo().equalsIgnoreCase("gastronomico")) {
                System.out.println(tour);
            }
        }

        // Filtrar tours con precio menor o igual a 40000
        System.out.println("\n===== TOURS CON PRECIO MENOR O IGUAL A $40000 =====");
        for (Tour tour : tours) {
            if (tour.getPrecio() <= 40000) {
                System.out.println(tour);
            }
        }
    }
}
