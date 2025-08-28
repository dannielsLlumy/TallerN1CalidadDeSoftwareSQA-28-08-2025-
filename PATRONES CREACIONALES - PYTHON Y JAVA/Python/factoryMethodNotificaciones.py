from abc import ABC, abstractmethod

# ===== CLASE ABSTRACTA =====
class Notification(ABC):
    @abstractmethod
    def send(self, message):
        pass

# ===== CLASE CONCRETA =====
class EmailNotification(Notification):
    def send(self, message):
        print(f"Enviando email con el mensaje: {message}")
    
class SMSNotification(Notification):
    def send(self, message):
        print(f"Enviando SMS con el mensaje: {message}")

class PushNotification(Notification):
    def send(self, message):
        print(f"Enviando Push con el mensaje: {message}")

# ===== FACTORY =====
class NotificationFactory:
    @staticmethod
    def create_notification(notification_type):
        if notification_type == "email":
            return EmailNotification()
        elif notification_type == "sms":
            return SMSNotification()
        elif notification_type == "push":
            return PushNotification()
        else:
            raise ValueError(f"Tipo de notificación no reconocido: {notification_type}")

# ===== USO =====
notificacion1 = NotificationFactory.create_notification("email")
notificacion1.send("Hola, esto es un email!")

notificacion2 = NotificationFactory.create_notification("sms")
notificacion2.send("Hola, esto es un SMS!")

notificacion3 = NotificationFactory.create_notification("push")
notificacion3.send("Hola, esto es un Push!")