package app;

public class Cortometraje extends ContenidoAudiovisual {
    private String director;

    public Cortometraje(String titulo, int duracion, String director) {
        super(titulo, duracion);
        this.director = director;
    }
}