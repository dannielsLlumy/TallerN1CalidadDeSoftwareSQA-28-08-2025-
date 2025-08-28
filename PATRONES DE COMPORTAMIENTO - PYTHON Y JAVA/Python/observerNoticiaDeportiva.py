from abc import ABC, abstractmethod
# ===== INTERFAZ OBSERVABLE =====
class Observer(ABC):
    @abstractmethod
    def update(self, subject):
        pass

# ===== CLASE SUJETO ======
class SportsNews:
    def __init__(self):
        self.subscribers = []
        self.latest_match = None
    
    def add_susbcriber(self, observer):
        self.subscribers.append(observer)
    
    def notify_subscribers(self):
        for obs in self.subscribers:
            obs.update(self)
    
    def add_match(self, match):
        self.latest_match = match
        print(f"Nueva noticia: {match}")
        self.notify_subscribers()

# ===== OBSERVADOR CONCRETO =====
class User(Observer):
    def __init__(self, name):
        self.name = name

    def update(self, subject):
        print(f"{self.name} recibio la notificación -> Partido nuevo {subject.latest_match}")

# ===== USO =====
news = SportsNews()
user1 = User("Carlos")
user2 = User("Maria")

news.add_susbcriber(user1)
news.add_susbcriber(user2)

news.add_match("Real Madrid vs Barcelona")
news.add_match("Ecuador vs Brasil")