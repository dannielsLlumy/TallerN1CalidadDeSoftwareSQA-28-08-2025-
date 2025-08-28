from abc import ABC, abstractmethod

# ===== COMPONENTE ABSTRACTO =====
class Notifier(ABC):
    @abstractmethod
    def notify(self, message):
        pass

# ===== COMPONENTE CONCRETO =====
class EmailNotifier(Notifier):
    def notify(self, message):
        print(f"Enviando email: {message}")

# ===== DECORADOR =====
class NotifierDecorator(Notifier):
    def __init__(self, notifier: Notifier):
        self.notifier = notifier

    def notify(self, message):
        self.notifier.notify(message)

# ===== DECORADOR CONCRETO SMS =====
class SMSNotifier(NotifierDecorator):
    def notify(self, message):
        super().notify(message)
        print(f"Enviando SMS: {message}")
        
# ======= DECORADOR CONCRETO WHATSAPP =====
class WhatsappNotifier(NotifierDecorator):
    def notify(self, message):
        super().notify(message)
        print(f"Enviando WHATSAPP: {message}")

# ===== USO =====
if __name__ == "__main__":
    basic_notifier = EmailNotifier()

    sms_notifier = SMSNotifier(basic_notifier)
    whatsapp_notifier = WhatsappNotifier(sms_notifier)

    basic_notifier.notify("¡Hola, este es un mensaje básico!")
    sms_notifier.notify("¡Hola, este es un mensaje con SMS!")
    whatsapp_notifier.notify("¡Hola, este es un mensaje decorado!")
