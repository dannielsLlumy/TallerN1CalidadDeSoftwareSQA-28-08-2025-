# ===== PRODUCTE - PRODUCTO ======
class House:
    
    def __init__(self):
        self.parts = []
    
    def add_part(self, part):
        self.parts.append(part)

    def show(self):
        return "Casa construida con: " + ", ".join(self.parts)

# ===== BUILDER - CONSTRUCTOR ======    
class HouseBuilder:
    def __init__(self):
        self.house = House()
    
    def build_walls(self):
        self.house.add_part("Paredes")
        return self
    
    def build_roof(self):
        self.house.add_part("Techo")
        return self
    
    def build_doors(self):
        self.house.add_part("Puertas")
        return self
    
    def build_windows(self):
        self.house.add_part("Ventanas")
        return self
    
    def get_result(self):
        return self.house

# ===== CUSTOMER - CLIENTE =====
builder = HouseBuilder()
house = builder.build_walls().build_roof().build_doors().build_windows().get_result()
print(house.show())
