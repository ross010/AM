package objetosNegocio;
import objetosServicio.Fecha;

public class Medio {
    protected String clave;
    protected String titulo;
    protected Genero genero;
    protected int duracion;
    protected Fecha fecha;

    public Medio(String clave) {
        this.clave = clave;
    }

    public Medio(String clave, String titulo, Genero genero, int duracion, Fecha fecha) {
        this.clave = clave;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.fecha = fecha;
    }

    public String getTitulo() { return titulo; }
    public Genero getGenero() { return genero; }
    public Fecha getFecha() { return fecha; }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Medio) {
            return this.clave.equals(((Medio) obj).clave);
        }
        return false;
    }

    @Override
    public String toString() {
        return clave + ", " + titulo + ", " + genero.getNombre();
    }
}