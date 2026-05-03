package app;

public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadas;

    public SerieDeTV(String titulo, int duracion, int temporadas) {
        super(titulo, duracion);
        this.temporadas = temporadas;
    }
}