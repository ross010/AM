package persistencia;

import objetosNegocio.Cancion;
import java.util.Vector;


public class Canciones extends Medios {
    private Cancion[] canciones; // Arreglo específico

    public Canciones(int tamCatalogo) {
        // Crea el arreglo
        canciones = new Cancion[tamCatalogo];
        // Hace que la referencia 'medios' de la clase padre mire a este arreglo
        medios = canciones;
    }

    public Cancion obten(Cancion cancion) {
        return (Cancion) super.obten(cancion);
    }


    public Vector listaInterprete(String interprete) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if (interprete.equals(canciones[i].getInterprete()))
                lista.add(canciones[i]);
        }
        return lista;
    }

    public Vector listaAutor(String autor) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if(autor.equals(canciones[i].getAutor()))
                lista.add(canciones[i]);
        }
        return lista;
    }

    public Vector listaAlbum(String album) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if (album.equals(canciones[i].getAlbum()))
                lista.add(canciones[i]);
        }
        return lista;
    }
}