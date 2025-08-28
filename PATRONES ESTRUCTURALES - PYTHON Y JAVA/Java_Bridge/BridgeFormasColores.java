package Java_Bridge;

// ===== IMPLEMENTADOR =====
interface Color {
    void applyColor(String shape);
}

class RedColor implements Color {
    public void applyColor(String shape) {
        System.out.println("Applying red color to " + shape); 
    }
}

class BlueColor implements Color {
    public void applyColor(String shape) {
        System.out.println("Applying blue color to " + shape); 
    }
}

// ===== ABSTRACTO =====
abstract class Shape {
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    abstract void draw();
}

class Circle extends Shape {
    public Circle(Color color) {
        super(color);
    }

    @Override
    void draw() {
        System.out.println("Dibujando un círculo");
        color.applyColor("Círculo");
    }
}

class Square extends Shape {
    public Square(Color color) {
        super(color);
    }

    @Override
    void draw() {
        System.out.println("Dibujando un cuadrado");
        color.applyColor("Cuadrado");
    }
}

// ===== USO ======
public class BridgeFormasColores {
    public static void main(String[] args) {
        Color red = new RedColor();
        Color blue = new BlueColor();

        Shape circle = new Circle(red);
        circle.draw();

        Shape square = new Square(blue);
        square.draw();
    }
}