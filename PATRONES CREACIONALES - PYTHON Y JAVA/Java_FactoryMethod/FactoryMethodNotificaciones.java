package Java_FactoryMethod;

// ====== CLASE ABSTRACTA ======
abstract class Notification {
    public abstract void sendNotification(String message);
}

// ===== CLASES CONCRETAS =====
class EmailNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Enviando notificación por correo electrónico: " + message);
    }
}

class SMSNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Enviando notificación por SMS: " + message);
    }
}

class PushNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Enviando notificación por Push: " + message);
    }
}

// ===== FACTORY =====
class NotificationFactory {
    public static Notification createNotification(String type) {
        switch (type.toLowerCase()) {
            case "email": return new EmailNotification();
            case "sms": return new SMSNotification();
            case "push": return new PushNotification();
            default: throw new IllegalArgumentException("Tipo de notificación no válido: " + type);
        }
    }
}

// ===== USO =====
public class FactoryMethodNotificaciones {
    public static void main(String[] args) {
        Notification n1 = NotificationFactory.createNotification("email");
        n1.sendNotification("¡Hola, mundo esto es un email!");

        Notification n2 = NotificationFactory.createNotification("sms");
        n2.sendNotification("¡Hola, mundo esto es un SMS!");

        Notification n3 = NotificationFactory.createNotification("push");
        n3.sendNotification("¡Hola, mundo esto es un Push!");
    }
}
