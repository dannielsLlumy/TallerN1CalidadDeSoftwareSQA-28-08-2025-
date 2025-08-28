import copy 
from abc import ABC, abstractmethod

# ===== CLASE ABSTRACTA =====
class GameCharacter(ABC):
    def __init__(self, name, health, damage, atack_power):
        self.name = name
        self.health = health
        self.damage = damage
        self.atack_power = atack_power
    
    @abstractmethod
    def clone(self):
        pass 

    def __str__(self):
        return f"{self.name} - Health: {self.health}, Power: {self.damage}, Atack Power: {self.atack_power}"
    
# ===== CLASE CONCRETA =====
class Warrior(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

class Mage(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

class Archer(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

class Healer(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

class Knight(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

class Paladin(GameCharacter):
    def clone(self):
        return copy.deepcopy(self)

# ===== PROTOTYPE =====
warrior_proto = Warrior("Conan", 100, 10, 20)
mage_proto = Mage("Gandalf", 100, 10, 20)
archer_proto = Archer("Legolas", 100, 10, 20)
healer_proto = Healer("Walter White", 100, 10, 20)
knight_proto = Knight("Ghost", 100, 10, 20)
paladin_proto = Paladin("Arthas", 100, 10, 20)

# ===== CLONACION Y MODIFICACIÓN =====
warrior1 = warrior_proto.clone()
warrior1.name = "Conan the Barbarian"
warrior1.health = 200
warrior1.damage = 20
warrior1.atack_power = 30

mage1 = mage_proto.clone()
mage1.name = "Gandalf the White"
mage1.health = 200
mage1.damage = 20
mage1.atack_power = 30

archer1 = archer_proto.clone()
archer1.name = "Legolas the Archer"
archer1.health = 200
archer1.damage = 20
archer1.atack_power = 30    

healer1 = healer_proto.clone()
healer1.name = "Walter White the Healer"
healer1.health = 200
healer1.damage = 20
healer1.atack_power = 30

knight1 = knight_proto.clone()
knight1.name = "Ghost the Knight"
knight1.health = 200
knight1.damage = 20
knight1.atack_power = 30

paladin1 = paladin_proto.clone()
paladin1.name = "Arthas the Paladin"
paladin1.health = 200
paladin1.damage = 20
paladin1.atack_power = 30

# ===== RESULTADOS =====
print(warrior1)
print(mage1)
print(archer1)
print(healer1)
print(knight1)
print(paladin1)