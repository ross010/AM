package fachadas;

import java.util.Vector;
import objetosNegocio.*;
import excepciones.*;
import interfaces.IFachada;
import persistencia.*;

/**
 * Implementación de la fachada usando arreglos.
 */
public class FachadaArreglos implements IFachada {
    private Generos catalogoGeneros;
    private Canciones catalogoCanciones;
    private Peliculas catalogoPeliculas;

    public FachadaArreglos() {
        catalogoGeneros = new Generos(50);
        catalogoCanciones = new Canciones(1000);
        catalogoPeliculas = new Peliculas(100);
    }

    // --- Implementación para Canciones ---
    public Cancion obten(Cancion cancion) {
        return catalogoCanciones.obten(cancion);
    }

    public void agrega(Cancion cancion) throws FachadaException {
        Cancion buscada = catalogoCanciones.obten(cancion);
        if (buscada != null) throw new FachadaException("Canción repetida");
        try {
            catalogoCanciones.agrega(cancion);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede agregar la canción", pe);
        }
    }

    public void actualiza(Cancion cancion) throws FachadaException {
        try {
            catalogoCanciones.actualiza(cancion);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar la canción", pe);
        }
    }

    public void elimina(Cancion cancion) throws FachadaException {
        try {
            catalogoCanciones.elimina(cancion);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar la canción", pe);
        }
    }

    public Vector consultaCanciones() { return catalogoCanciones.lista(); }
    public Vector consultaCancionesTitulo(String titulo) { return catalogoCanciones.listaTitulo(titulo); }
    public Vector consultaCancionesInterprete(String interprete) { return catalogoCanciones.listaInterprete(interprete); }
    public Vector consultaCancionesAutor(String autor) { return catalogoCanciones.listaAutor(autor); }
    public Vector consultaCancionesGenero(String cveGenero) { return catalogoCanciones.listaGenero(cveGenero); }
    public Vector consultaCancionesAlbum(String album) { return catalogoCanciones.listaAlbum(album); }


    // --- Implementación para Películas ---
    public Pelicula obten(Pelicula pelicula) {
        return catalogoPeliculas.obten(pelicula);
    }

    public void agrega(Pelicula pelicula) throws FachadaException {
        Pelicula buscada = catalogoPeliculas.obten(pelicula);
        if (buscada != null) throw new FachadaException("Película repetida");
        try {
            catalogoPeliculas.agrega(pelicula);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede agregar la película", pe);
        }
    }

    public void actualiza(Pelicula pelicula) throws FachadaException {
        try {
            catalogoPeliculas.actualiza(pelicula);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar la película", pe);
        }
    }

    public void elimina(Pelicula pelicula) throws FachadaException {
        try {
            catalogoPeliculas.elimina(pelicula);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar la película", pe);
        }
    }

    public Vector consultaPeliculas() { return catalogoPeliculas.lista(); }
    public Vector consultaPeliculasTitulo(String titulo) { return catalogoPeliculas.listaTitulo(titulo); }
    public Vector consultaPeliculasActor(String actor) { return catalogoPeliculas.listaActor(actor); }
    public Vector consultaPeliculasDirector(String director) { return catalogoPeliculas.listaDirector(director); }
    public Vector consultaPeliculasGenero(String cveGenero) { return catalogoPeliculas.listaGenero(cveGenero); }


    // --- Implementación para Géneros ---
    public Genero obten(Genero genero) {
        return catalogoGeneros.obten(genero);
    }

    public void agrega(Genero genero) throws FachadaException {
        Genero buscado = catalogoGeneros.obten(genero);
        if (buscado != null) throw new FachadaException("Género repetido");
        try {
            catalogoGeneros.agrega(genero);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el género", pe);
        }
    }

    public void actualiza(Genero genero) throws FachadaException {
        try {
            catalogoGeneros.actualiza(genero);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el género", pe);
        }
    }

    public void elimina(Genero genero) throws FachadaException {
        try {
            catalogoGeneros.elimina(genero);
        } catch(PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el género", pe);
        }
    }

    public Vector consultaGeneros() { return catalogoGeneros.lista(); }
    public Vector consultaGenerosCanciones() { return catalogoGeneros.listaMedio('C'); }
    public Vector consultaGenerosPeliculas() { return catalogoGeneros.listaMedio('P'); }
}