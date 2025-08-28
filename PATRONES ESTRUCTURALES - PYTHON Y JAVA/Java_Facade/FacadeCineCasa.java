package Java_Facade;

// ===== SUBSISTEMAS =====
class Pantalla {
    public void bajar() { System.out.println("Pantalla bajada"); }
    public void subir() { System.out.println("Pantalla subida"); }
}

class Proyector {
    public void encender() { System.out.println("Proyector encendido"); }
    public void apagar() { System.out.println("Proyector apagado"); }
}

class SistemaSonido {
    public void encender() { System.out.println("Sistema de sonido encendido"); }
    public void apagar() { System.out.println("Sistema de sonido apagado"); }
}

class ReproductorDVD {
    public void encender() { System.out.println("Reproductor de DVD encendido"); }
    public void apagar() { System.out.println("Reproductor de DVD apagado"); }
}

// ===== FACHADA =====
class CineEnCasa {
    private Pantalla pantalla;
    private Proyector proyector;
    private SistemaSonido sonido;
    private ReproductorDVD dvd;

    public CineEnCasa() {
        pantalla = new Pantalla();
        proyector = new Proyector();
        sonido = new SistemaSonido();
        dvd = new ReproductorDVD();
    }

    public void verPelicula() {
        System.out.println("\n Preparando para ver una película...");
        pantalla.bajar();
        proyector.encender();
        sonido.encender();
        dvd.encender();
        System.out.println("¡Disfruta la película!");
    }

    public void terminarPelicula() {
        System.out.println("\n Terminando la película...");
        dvd.apagar();
        sonido.apagar();
        proyector.apagar();
        pantalla.subir();
        System.out.println("Cine apagado");
    }
}

// ===== USO =====
public class FacadeCineCasa {
    public static void main(String[] args) {
        CineEnCasa cine = new CineEnCasa();
        cine.verPelicula();
        cine.terminarPelicula();
    }
}