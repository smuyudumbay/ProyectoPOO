package app;

public class ContenidoAudiovisual {
    protected String titulo;
    protected int duracion;

    public ContenidoAudiovisual(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public void mostrarInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Duración: " + duracion);
    }
}