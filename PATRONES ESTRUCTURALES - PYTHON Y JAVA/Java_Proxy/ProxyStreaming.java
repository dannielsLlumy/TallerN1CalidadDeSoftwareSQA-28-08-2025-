package Java_Proxy;

// ===== INTERFAZ =====
interface Video {
    void reproducir();
}
// ===== OBJETO REAL =====
class VideoReal implements Video {
    private String nombre;

    public VideoReal(String nombre) {
        this.nombre = nombre;
        cargarDesdeDisco();
    }

    private void cargarDesdeDisco() {
        System.out.println("Cargando el video '" + nombre + "' desde el disco...");
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo el video: " + nombre);
    }
}
// ===== PROXY =====
class ProxyVideo implements Video {
    private String nombre;
    private VideoReal videoReal;

    public ProxyVideo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void reproducir() {
        if (videoReal == null) {
            videoReal = new VideoReal(nombre);
        }
        videoReal.reproducir();
    }
}
// ===== USO =====
public class ProxyStreaming {
    public static void main(String[] args) {
        Video video1 = new ProxyVideo("pelicula1.mp4");
        Video video2 = new ProxyVideo("pelicula2.mp4");

        video1.reproducir(); 
        video1.reproducir(); 
        video2.reproducir(); 
    }
}