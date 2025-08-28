from collections.abc import Iterable, Iterator
# ===== ELEMENTO =====
class Plato:
    def __init__(self, nombre, precio):
        self.nombre = nombre
        self.precio = precio
    
    def __str__(self):
        return f"{self.nombre} - ${self.precio:.2f}"
# ===== ITERADOR =====
class MenuIterator(Iterator):
    def __init__(self, platos):
        self.platos = platos
        self.index = 0
    
    def __next__(self):
        if self.index >= len(self.platos):
            raise StopIteration
        plato = self.platos[self.index]
        self.index += 1
        return plato
# ===== AGREGADO =====
class Menu(Iterable):
    def __init__(self):
        self.platos = []
    
    def agregar_plato(self, plato):
        self.platos.append(plato)
    
    def __iter__(self):
        return MenuIterator(self.platos)
# ===== USO =====
menu = Menu()
menu.agregar_plato(Plato("Pizza Margherita", 8.50))
menu.agregar_plato(Plato("Ensalada César", 5.25))
menu.agregar_plato(Plato("Spaghetti Carbonara", 9.75))
menu.agregar_plato(Plato("Tiramisu", 4.50))

print("----- Menú del Restaurante -----")
for plato in menu:
    print(plato)
