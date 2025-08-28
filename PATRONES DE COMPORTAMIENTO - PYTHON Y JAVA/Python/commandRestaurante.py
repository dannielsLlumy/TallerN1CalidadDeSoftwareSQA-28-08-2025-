from abc import ABC, abstractmethod
# ===== COMANDO ABSTRACTO =====
class Command(ABC):
    @abstractmethod
    def execute(self):
        pass
    
    @abstractmethod
    def undo(self):
        pass
# ===== RECEPTOR =====
class Plato:
    def __init__(self, nombre):
        self.nombre = nombre
    
    def agregar(self):
        print(f"Plato '{self.nombre}' agregado al pedido")
    
    def cancelar(self):
        print(f"Plato '{self.nombre}' cancelado del pedido")
# ===== COMANDOS CONCRETOS =====
class AgregarPlatoCommand(Command):
    def __init__(self, plato):
        self.plato = plato
    
    def execute(self):
        self.plato.agregar()
    
    def undo(self):
        self.plato.cancelar()

class CancelarPlatoCommand(Command):
    def __init__(self, plato):
        self.plato = plato
    
    def execute(self):
        self.plato.cancelar()
    
    def undo(self):
        self.plato.agregar()
# ===== INVOCADOR =====
class Pedido:
    def __init__(self):
        self.commands = []
    
    def agregar_comando(self, command):
        self.commands.append(command)
        print(f"Comando agregado: {command.__class__.__name__}")
    
    def ejecutar_comandos(self):
        print("\nEjecutando comandos del pedido...")
        for command in self.commands:
            command.execute()
    
    def deshacer_ultimo(self):
        if self.commands:
            print("\nDeshaciendo último comando...")
            self.commands.pop().undo()
# ===== USO =====
if __name__ == "__main__":
    plato1 = Plato("Pizza")
    plato2 = Plato("Ensalada")

    pedido = Pedido()
    pedido.agregar_comando(AgregarPlatoCommand(plato1))
    pedido.agregar_comando(AgregarPlatoCommand(plato2))
    pedido.agregar_comando(CancelarPlatoCommand(plato1))

    pedido.ejecutar_comandos()
    pedido.deshacer_ultimo()
