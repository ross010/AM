package objetosNegocio;
import objetosServicio.Fecha;

public class Cancion extends Medio {
    private String interprete;
    private String autor;
    private String album;

    public Cancion(String clave) { super(clave); }

    public Cancion(String clave, String titulo, Genero genero, String interprete, String autor, String album, int duracion, Fecha fecha) {
        super(clave, titulo, genero, duracion, fecha);
        this.interprete = interprete;
        this.autor = autor;
        this.album = album;
    }

    public String getInterprete() { return interprete; }
    public String getAutor() { return autor; }
    public String getAlbum() { return album; }

    @Override
    public String toString() {
        return super.toString() + ", " + interprete;
    }
}