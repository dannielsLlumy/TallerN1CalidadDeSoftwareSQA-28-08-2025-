package Java_Flyweight;

// ===== FLYWEIGHT =====
class TreeType {
    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x, int y) {
        System.out.println("Dibujando " + name + " de color " + color +
                " con textura " + texture + " en (" + x + ", " + y + ")");
    }
}
// ===== FLYWEIGHT FACTORY =====
class TreeFactory {
    private static java.util.Map<String, TreeType> types = new java.util.HashMap<>();

    public static TreeType getType(String name, String color, String texture) {
        String key = name + "-" + color + "-" + texture;
        if (!types.containsKey(key)) {
            types.put(key, new TreeType(name, color, texture));
        }
        return types.get(key);
    }
}
// ===== CONTEXTO =====
class Tree {
    private int x;
    private int y;
    private TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y);
    }
}
// ===== USO =====
public class FlyweightArbolesBosque {
    public static void main(String[] args) {
        java.util.List<Tree> forest = new java.util.ArrayList<>();

        TreeType oakType = TreeFactory.getType("Roble", "Verde", "rugosa.png");
        TreeType pineType = TreeFactory.getType("Pino", "Oscuro", "fina.png");

        forest.add(new Tree(10, 20, oakType));
        forest.add(new Tree(15, 25, pineType));
        forest.add(new Tree(30, 40, oakType)); 
        forest.add(new Tree(50, 60, pineType)); 

        for (Tree t : forest) {
            t.draw();
        }
    }
}