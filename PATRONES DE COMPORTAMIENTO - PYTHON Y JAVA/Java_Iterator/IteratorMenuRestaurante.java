package Java_Iterator;

import java.util.*;
// ===== ELEMENTO =====
class Plato {
    private String nombre;
    private double precio;

    public Plato(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String toString() {
        return nombre + " - $" + String.format("%.2f", precio);
    }
}
// ===== AGREGADO =====
class Menu implements Iterable<Plato> {
    private List<Plato> platos = new ArrayList<>();

    public void agregarPlato(Plato plato) {
        platos.add(plato);
    }

    public Iterator<Plato> iterator() {
        return platos.iterator();
    }
}
// ===== USO =====
public class IteratorMenuRestaurante {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.agregarPlato(new Plato("Pizza Margherita", 8.50));
        menu.agregarPlato(new Plato("Ensalada César", 5.25));
        menu.agregarPlato(new Plato("Spaghetti Carbonara", 9.75));
        menu.agregarPlato(new Plato("Tiramisu", 4.50));

        System.out.println("----- Menú del Restaurante -----");
        for (Plato plato : menu) {
            System.out.println(plato);
        }
    }
}
