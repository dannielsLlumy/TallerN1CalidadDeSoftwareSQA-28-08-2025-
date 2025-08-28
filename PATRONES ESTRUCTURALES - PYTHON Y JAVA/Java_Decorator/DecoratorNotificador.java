package Java_Decorator;

// ===== COMPONENTE ABSTRACTO =====
interface Notifier {
    void send(String message);
}

// ===== COMPONENTE CONCRETO =====
class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Enviando Email: " + message);
    }
}

// ===== DECORADOR ABSTRACTO =====
abstract class NotifierDecorator implements Notifier {
    protected Notifier notifier;

    public NotifierDecorator(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
    }
}

// ===== DECORADOR CONCRETO SMS =====   
class SMSNotifier extends NotifierDecorator {
    public SMSNotifier(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Enviando SMS: " + message);
    }
}

// ===== DECORADOR CONCRETO WHATSAPP =====
class WhatsAppNotifier extends NotifierDecorator {
    public WhatsAppNotifier(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Enviando WhatsApp: " + message);
    }
}

// ===== USO =====
public class DecoratorNotificador {
    public static void main(String[] args) {
        Notifier emailNotifier = new EmailNotifier();

        Notifier smsNotifier = new SMSNotifier(emailNotifier);
        Notifier whatsappNotifier = new WhatsAppNotifier(smsNotifier);

        whatsappNotifier.send("¡Hola, este es un mensaje decorado!");
    }
}
