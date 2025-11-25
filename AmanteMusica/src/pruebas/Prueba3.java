package pruebas;

import java.util.Vector;
import objetosServicio.*;
import objetosNegocio.*;
import excepciones.FachadaException;
import interfaces.IFachada;
import fachadas.FachadaArreglos;

/**
 * Clase para probar la FachadaArreglos.
 */
public class Prueba3 {

    /**
     * Método main() para ejecutar las pruebas
     */
    public static void main(String[] args) {
        // Creamos la fachada (nuestro acceso al sistema)
        IFachada fachada = new FachadaArreglos();

        Vector lista = null;
        Genero genero = null;
        Cancion cancion = null;

        // --- PRUEBA DE GÉNEROS ---
        // Se crean tres géneros de canciones
        Genero genero1 = new Genero("GC001", "Balada", 'C');
        Genero genero2 = new Genero("GC002", "Bossanova", 'C');
        Genero genero3 = new Genero("GC003", "Rock", 'C');

        // Se agrega el género 1
        try {
            fachada.agrega(genero1);
            System.out.println("Se agrego el género 1 al catálogo de géneros");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se agrega el género 2
        try {
            fachada.agrega(genero2);
            System.out.println("Se agrego el género 2 al catálogo de géneros");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se intenta agregar repetido el género 1 (Debe fallar)
        try {
            fachada.agrega(genero1);
            System.out.println("Se agrego el género 1 otra vez");
        } catch (FachadaException fe) {
            System.out.println("Error esperado (Repetido): " + fe.getMessage());
        }

        // Se crean géneros de películas
        Genero genero4 = new Genero("GP001", "Drama", 'P');
        Genero genero5 = new Genero("GP002", "Ciencia Ficción", 'P');

        try {
            fachada.agrega(genero4);
            fachada.agrega(genero5);
            System.out.println("Se agregaron géneros de películas");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Listar géneros
        System.out.println("\n--- Lista de géneros ---");
        try {
            System.out.println(fachada.consultaGeneros());
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }


        // --- PRUEBA DE CANCIONES ---
        System.out.println("\n--- Pruebas de Canciones ---");

        // Creamos canciones (usando la clase Fecha que creamos)
        Cancion cancion1 = new Cancion("C0001", "The long and winding road",
                genero1, "The Beatles", "John Lennon",
                "Let it be", 3, new Fecha(24, 3, 1970));

        Cancion cancion2 = new Cancion("C0002", "Garota de Ipanema",
                genero2, "Los Indios Tabajaras", "Antonio Carlos Jobim",
                "Bossanova Jazz Vol. 1", 3, new Fecha(1, 12, 1970));

        // Agregar canción 1
        try {
            fachada.agrega(cancion1);
            System.out.println("Se agrego la cancion 1");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Agregar canción 2
        try {
            fachada.agrega(cancion2);
            System.out.println("Se agrego la cancion 2");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Listar canciones
        System.out.println("Lista de todas las canciones:");
        try {
            System.out.println(fachada.consultaCanciones());
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Buscar por intérprete
        System.out.println("\nCanciones de 'The Beatles':");
        try {
            System.out.println(fachada.consultaCancionesInterprete("The Beatles"));
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }


        // --- PRUEBA DE PELÍCULAS ---
        System.out.println("\n--- Pruebas de Películas ---");

        Pelicula pelicula1 = new Pelicula("P001", "Casablanca", genero4,
                "Humphrey Bogart", "Ingrid Bergman", "Michael Curtiz",
                102, new Fecha(1, 1, 1942));

        try {
            fachada.agrega(pelicula1);
            System.out.println("Se agrego la película Casablanca");
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        System.out.println("Lista de películas:");
        try {
            System.out.println(fachada.consultaPeliculas());
        } catch (FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }
    }
}