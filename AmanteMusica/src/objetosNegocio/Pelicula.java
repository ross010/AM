package objetosNegocio;
import objetosServicio.Fecha;

public class Pelicula extends Medio {
    private String actor1;
    private String actor2;
    private String director;

    public Pelicula(String clave) { super(clave); }

    public Pelicula(String clave, String titulo, Genero genero, String actor1, String actor2, String director, int duracion, Fecha fecha) {
        super(clave, titulo, genero, duracion, fecha);
        this.actor1 = actor1;
        this.actor2 = actor2;
        this.director = director;
    }

    public String getActor1() { return actor1; }
    public String getActor2() { return actor2; }
    public String getDirector() { return director; }

    @Override
    public String toString() {
        return super.toString() + ", " + director;
    }
}