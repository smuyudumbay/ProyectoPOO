package app;

public class VideoYouTube extends ContenidoAudiovisual {
    private String canal;

    public VideoYouTube(String titulo, int duracion, String canal) {
        super(titulo, duracion);
        this.canal = canal;
    }
}