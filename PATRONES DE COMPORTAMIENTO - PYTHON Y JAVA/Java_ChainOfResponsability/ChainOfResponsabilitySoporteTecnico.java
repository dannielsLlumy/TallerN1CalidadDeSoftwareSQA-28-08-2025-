// ===== CADENA DE RESPONSABILIDAD =====
abstract class Handler {
    protected Handler nextHandler;

    public Handler setNext(Handler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public abstract String handle(SupportRequest request);
}

// ===== CLASE DE SOLICITUD =====
class SupportRequest {
    public int level;
    public String issue;

    public SupportRequest(int level, String issue) {
        this.level = level;
        this.issue = issue;
    }
}

// ===== MANEJADORES CONCRETOS =====
class Level1Support extends Handler {
    @Override
    public String handle(SupportRequest request) {
        if (request.level == 1) return "Nivel 1 atendió: " + request.issue;
        if (nextHandler != null) return nextHandler.handle(request);
        return "Solicitud no atendida";
    }
}

class Level2Support extends Handler {
    @Override
    public String handle(SupportRequest request) {
        if (request.level == 2) return "Nivel 2 atendió: " + request.issue;
        if (nextHandler != null) return nextHandler.handle(request);
        return "Solicitud no atendida";
    }
}

class Level3Support extends Handler {
    @Override
    public String handle(SupportRequest request) {
        if (request.level == 3) return "Nivel 3 atendió: " + request.issue;
        if (nextHandler != null) return nextHandler.handle(request);
        return "Solicitud no atendida";
    }
}

// ===== USO =====
public class ChainOfResponsabilitySoporteTecnico {
    public static void main(String[] args) {
        Handler l1 = new Level1Support();
        l1.setNext(new Level2Support()).setNext(new Level3Support());

        SupportRequest[] requests = {
            new SupportRequest(1, "Problema con la contraseña"),
            new SupportRequest(2, "Error de software"),
            new SupportRequest(3, "Fallo en el servidor"),
            new SupportRequest(4, "Problema desconocido")
        };

        for (SupportRequest r : requests) {
            System.out.println(l1.handle(r));
        }
    }
}
