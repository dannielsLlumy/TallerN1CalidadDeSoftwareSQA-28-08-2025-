from abc import ABC, abstractmethod
# ===== MEDIATOR ABSTRACTO =====
class GameMediator(ABC):
    @abstractmethod
    def send(self, message, sender):
        pass
# ===== MEDIATOR CONCRETO =====
class GameRoom(GameMediator):
    def __init__(self):
        self.players = []

    def send(self, message, sender):
        for player in self.players:
            if player != sender:
                player.receive(message)
# ===== COLOABORADOR =====
class Player:
    def __init__(self, name, mediator):
        self.name = name
        self.mediator = mediator
        self.mediator.players.append(self)
    
    def send(self, message):
        print(f"{self.name} envía: {message}")
        self.mediator.send(message, self)
    
    def receive(self, message):
        print(f"{self.name} recibe: {message}")
# ===== USO =====
game_room = GameRoom()
player1 = Player("Jugador1", game_room)
player2 = Player("Jugador2", game_room)
player3 = Player("Jugador3", game_room)

player1.send("Hola equipo, vamos a ganar!")
player2.send("¡Estoy listo!")
player3.send("¡Vamos a por todas!")
