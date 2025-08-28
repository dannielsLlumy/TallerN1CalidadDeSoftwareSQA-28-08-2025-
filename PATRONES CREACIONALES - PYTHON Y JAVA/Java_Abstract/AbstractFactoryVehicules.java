package Java_Abstract;

// ===== INTERFACES =====
interface Car {
    String drive();
}

interface Bike {
    String drive();
}

interface MotorCycle {
    String drive();
}

// ===== SPECIFIC CLASSES - CLASES CONCRETAS =====
class ElectricCar implements Car {
    public String drive() {
        return "Conduciendo un carro electrico";
    }
}

class GasCar implements Car {
    public String drive() {
        return "Conduciendo un carro gasolina";
    }
}

class ElectricBike implements Bike {
    public String drive() {
        return "Conduciendo una moto electrica";
    }
}

class GasBike implements Bike {
    public String drive() {
        return "Conduciendo una moto gasolina";
    }
}

class ElectricMotorCycle implements MotorCycle {
    public String drive() {
        return "Conduciendo un motocicleta electrica";
    }
}

class GasMotorCycle implements MotorCycle {
    public String drive() {
        return "Conduciendo un motocicleta gasolina";
    }
}

// ====== ABSTRACT FACTORY - FÁBRICA ABSTRACTA ======
interface VehicleFactory {
    Car createCar();
    Bike createBike();
    MotorCycle createMotorCycle();
}

// ====== CONCRETE FACTORY - FÁBRICAS CONCRETAS ======
class ElectricFactory implements VehicleFactory {
    public Car createCar() {
        return new ElectricCar();
    }
    public Bike createBike() {
        return new ElectricBike();
    }
    public MotorCycle createMotorCycle() {
        return new ElectricMotorCycle();
    }
}

class GasFactory implements VehicleFactory {
    public Car createCar(){
        return new GasCar();
    }
    public Bike createBike() {
        return new GasBike();
    }
    public MotorCycle createMotorCycle() {
        return new GasMotorCycle();
    }
}

// ===== CUSTOMER - CLIENTE =====
public class AbstractFactoryVehicules {
    public static void main(String[] args){
        VehicleFactory factory;

        System.err.println("===== Vehiculos Electricos =====");
        factory = new ElectricFactory();
        System.out.println(factory.createCar().drive());
        System.out.println(factory.createBike().drive());
        System.out.println(factory.createMotorCycle().drive());

        System.err.println("===== Vehiculos Gasolina =====");
        factory = new GasFactory();
        System.out.println(factory.createCar().drive());
        System.out.println(factory.createBike().drive());
        System.out.println(factory.createMotorCycle().drive());
    }
}