package app;

public class Pelicula extends ContenidoAudiovisual {
    private String genero;

    public Pelicula(String titulo, int duracion, String genero) {
        super(titulo, duracion);
        this.genero = genero;
    }
}