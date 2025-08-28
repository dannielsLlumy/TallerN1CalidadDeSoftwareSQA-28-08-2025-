# VEHÍCULOS ABSTRACT FACTORY
from abc import ABC, abstractmethod

# ===== INTERFACES =====
class Car(ABC):
    @abstractmethod
    def drive(self):
        pass

class Bike(ABC):
    @abstractmethod
    def drive(self):
        pass

class Motorcycle(ABC):
    @abstractmethod
    def drive(self):
        pass

# ===== SPECIFIC CLASSES - CLASES CONCRETAS =====
class ElectricCar(Car):
    def drive(self):
        return "Conduciendo un auto eléctrico"

class GasCar(Car):
    def drive(self):
        return "Conduciendo un auto de gasolina"

class ElectricBike(Bike):
    def drive(self):
        return "Conduciendo una bicicleta eléctrica"
    
class GasBike(Bike):
    def drive(self):
        return "Conduciendo una bicicleta de gasolina"

class ElectricMotorcycle(Motorcycle):
    def drive(self):
        return "Conduciendo una motocicleta eléctrica"

class GasMotorcycle(Motorcycle):
    def drive(self):
        return "Conduciendo una motocicleta de gasolina"

# ====== ABSTRACT FACTORY - FÁBRICA ABSTRACTA ======
class VehicleFactory(ABC):
    @abstractmethod
    def create_car(self) -> Car:
        pass

    @abstractmethod
    def create_bike(self) -> Bike:
        pass

    @abstractmethod
    def create_motorcycle(self) -> Motorcycle:
        pass

# ====== CONCRETE FACTORY - FÁBRICAS CONCRETAS ======
class ElectricFactory(VehicleFactory):
    def create_car(self):
        return ElectricCar()

    def create_bike(self):
        return ElectricBike()

    def create_motorcycle(self):
        return ElectricMotorcycle()

class GasFactory(VehicleFactory):

    def create_car(self):
        return GasCar()

    def create_bike(self):
        return GasBike()

    def create_motorcycle(self):
        return GasMotorcycle()

# ===== CUSTOMER - CLIENTE =====
def client_code(factory: VehicleFactory):
    car = factory.create_car()
    print(car.drive())

    bike = factory.create_bike()
    print(bike.drive())

    motorcycle = factory.create_motorcycle()
    print(motorcycle.drive())

# ===== USE - USO =====ç
print("===== Vehículos eléctricos =====")
client_code(ElectricFactory())

print("===== Vehículos de gasolina =====")
client_code(GasFactory())