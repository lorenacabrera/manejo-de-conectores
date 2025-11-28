
public class Juego {

    private int idJuego;
    private String titulo;
    private String plataforma;
    private String genero;
    private boolean disponible;

    public Juego() {}

    public Juego(String titulo, String plataforma, String genero, boolean disponible) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.disponible = disponible;
    }

    public int getIdJuego() { return idJuego; }
    public void setIdJuego(int idJuego) { this.idJuego = idJuego; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "Juego{" +
                "idJuego=" + idJuego +
                ", titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", genero='" + genero + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}
