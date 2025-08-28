package Java_Builder;

// ===== PRODUCT - PRODUCTO =====
class House {
    private String parts = "";

    public void addPart(String part) {
        parts += part + ", ";
    }

    public String show(){
        if (parts.isEmpty()) return "Casa construida: (vacia)";
        return "Casa construida: " + parts.substring(0, parts.length() - 2);
    }
}

// ===== BUILDER - CONSTRUCTOR =====
class HouseBuilder {
    private House house = new House();

    public HouseBuilder buildWalls() {
        house.addPart("Paredes");
        return this;
    }

    public HouseBuilder buildRoof() {
        house.addPart("Techo");
        return this;
    }

    public HouseBuilder buildDoor() {
        house.addPart("Puerta");
        return this;
    }

    public HouseBuilder buildWindows() {
        house.addPart("Ventanas");
        return this;
    }

    public House getResult() {
        return house;
    }   
}

// ===== CUSTOMER - CLIENTE =====
public class BuilderHouse {
    public static void main(String[] args) {
        HouseBuilder builder = new HouseBuilder();
        House house = builder.buildWalls().buildRoof().buildDoor().buildWindows().getResult();
        System.out.println(house.show());
    }
}