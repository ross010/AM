package objetosNegocio;

public class Genero {
    private String cveGenero;
    private String nombre;
    private char tipoMedio;

    public Genero(String cveGenero) {
        this.cveGenero = cveGenero;
    }

    public Genero(String cveGenero, String nombre, char tipoMedio) {
        this.cveGenero = cveGenero;
        this.nombre = nombre;
        this.tipoMedio = tipoMedio;
    }

    public String getCveGenero() { return cveGenero; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public char getTipoMedio() { return tipoMedio; }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Genero) {
            return this.cveGenero.equals(((Genero) obj).cveGenero);
        }
        return false;
    }

    @Override
    public String toString() {
        return cveGenero + ", " + nombre + ", " + tipoMedio;
    }
}