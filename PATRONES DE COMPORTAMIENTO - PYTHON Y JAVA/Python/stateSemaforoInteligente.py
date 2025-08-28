from abc import ABC, abstractmethod
# ====== INTERFAZ ======
class State(ABC):
    @abstractmethod
    def change(self):
        pass

class RedState(State):
    def change(self):
        print("Semaforo cambiado a rojo. Avanzar con precaucion.")
        return GreenState()

class GreenState(State):
    def change(self):
        print("Semaforo cambiado a verde. Avanzar con normalidad.")
        return YellowState()

class YellowState(State):
    def change(self):
        print("Semaforo cambiado a amarillo. Avanzar con precaucion.")
        return RedState()

class TrafficLight:
    def __init__(self):
        self.state = RedState()

    def next(self):
        self.state = self.state.change()
    
# ===== EJECUCION =====
traffic_light = TrafficLight()
traffic_light.next()
traffic_light.next()
traffic_light.next()
traffic_light.next()
traffic_light.next()
traffic_light.next()
