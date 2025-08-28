from abc import ABC, abstractmethod

# ===== IMPLEMENTADOR =====
class Color(ABC):
    @abstractmethod
    def apply_color(self, shape):
        pass

class RedColor(Color):
    def apply_color(self, shape):
        print(f"Pintando {shape} de rojo.")
    
class BlueColor(Color):
    def apply_color(self, shape):
        print(f"Pintando {shape} de azul.")

# ===== ABSTRACTO =====
class Shape(ABC):
    def __init__(self, color: Color):
        self.color = color

        @abstractmethod
        def draw(self):
            pass

class Circle(Shape):
    def draw(self):
        print("Dibujando un círculo.")
        self.color.apply_color("circulo")

class Square(Shape):
    def draw(self):
        print("Dibujando un cuadrado.")
        self.color.apply_color("cuadrado")

# ===== USO =====
red = RedColor()
blue= BlueColor()

circle_red = Circle(red)
circle_red.draw()

square_blue = Square(blue)
square_blue.draw()