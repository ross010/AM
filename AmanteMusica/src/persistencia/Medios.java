package persistencia;

import java.util.Vector;
import objetosServicio.*;
import objetosNegocio.Medio;
import excepciones.PersistenciaException;

/**
 * Esta clase permite almacenar, actualizar, eliminar y consultar
 * medios (canciones y películas).
 */
public class Medios {
    protected Medio[] medios;
    protected int numMedios = 0;

    public int indice(Medio medio) {
        for(int i=0; i < numMedios; i++) {
            if (medio.equals(medios[i])) return i;
        }
        return -1;
    }

    public Medio obten(Medio medio) {
        int pos = indice(medio);
        if (pos >= 0) return medios[pos];
        return null;
    }

    public void agrega(Medio medio) throws PersistenciaException {
        if (numMedios >= medios.length)
            throw new PersistenciaException("Arreglo lleno");
        medios[numMedios] = medio;
        numMedios++;
    }

    public void actualiza(Medio medio) throws PersistenciaException {
        int pos = indice(medio);
        if (pos < 0) throw new PersistenciaException("Medio inexistente");
        medios[pos] = medio;
    }

    public void elimina(Medio medio) throws PersistenciaException {
        int pos = indice(medio);
        if (pos < 0) throw new PersistenciaException("El Medio no existe");
        medios[pos] = null;
        empaca();
    }

    private void empaca() {
        for(int i=0; i < numMedios; i++) {
            if(medios[i] == null) {
                for(int j=i; j < numMedios-1; j++) {
                    medios[j] = medios[j+1];
                }
                numMedios--;
            }
        }
    }

    public Vector lista() {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            lista.add(medios[i]);
        }
        return lista;
    }

    // --- MÉTODOS QUE FALTABAN

    /**
     * Regresa la lista de los medios del mismo título que el parámetro
     */
    public Vector listaTitulo(String titulo) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if(titulo.equals(medios[i].getTitulo())) {
                lista.add(medios[i]);
            }
        }
        return lista;
    }

    /**
     * Crea la lista de los medios del mismo género que el parámetro
     */
    public Vector listaGenero(String cveGenero) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            if (cveGenero.equals(medios[i].getGenero().getCveGenero())) {
                lista.add(medios[i]);
            }
        }
        return lista;
    }

    /**
     * Crea la lista de los medios del mismo periodo que el parámetro
     */
    public Vector listaPeriodo(Periodo periodo) {
        Vector lista = new Vector();
        for(int i=0; i < numMedios; i++) {
            // Nota: Aquí asumimos que 'contiene' existe en Periodo (ya lo creamos antes)
            if (periodo.contiene(medios[i].getFecha())) {
                lista.add(medios[i]);
            }
        }
        return lista;
    }
}