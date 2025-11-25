package persistencia;

import objetosNegocio.Pelicula;
import java.util.Vector;


public class Peliculas extends Medios {
    private Pelicula[] peliculas;

    public Peliculas(int tamCatalogo) {
        peliculas = new Pelicula[tamCatalogo];
        medios = peliculas;
    }

    public Pelicula obten(Pelicula pelicula) {
        return (Pelicula) super.obten(pelicula);
    }


    public Vector listaActor(String actor) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if (peliculas[i].getActor1().equals(actor) || peliculas[i].getActor2().equals(actor))
                lista.add(peliculas[i]);
        }
        return lista;
    }

    public Vector listaDirector(String director) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if (director.equals(peliculas[i].getDirector()))
                lista.add(peliculas[i]);
        }
        return lista;
    }
}