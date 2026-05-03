package app;

public class Main {
    public static void main(String[] args) {

        Pelicula p = new Pelicula("Avengers", 120, "Accion");
        SerieDeTV s = new SerieDeTV("Breaking Bad", 50, 5);
        VideoYouTube v = new VideoYouTube("Tutorial Java", 10, "ProgramadorX");

        p.mostrarInfo();
        s.mostrarInfo();
        v.mostrarInfo();
    }
}