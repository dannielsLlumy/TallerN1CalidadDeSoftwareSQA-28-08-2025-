package Java_Command;
import java.util.*;
// ===== COMANDO ABSTRACTO =====
interface Command {
    void execute();
    void undo();
}
// ===== RECEPTOR =====
class Plato {
    private String nombre;

    public Plato(String nombre) {
        this.nombre = nombre;
    }

    public void agregar() {
        System.out.println("Plato '" + nombre + "' agregado al pedido");
    }

    public void cancelar() {
        System.out.println("Plato '" + nombre + "' cancelado del pedido");
    }
}
// ===== COMANDOS CONCRETOS =====
class AgregarPlatoCommand implements Command {
    private Plato plato;

    public AgregarPlatoCommand(Plato plato) {
        this.plato = plato;
    }

    public void execute() {
        plato.agregar();
    }

    public void undo() {
        plato.cancelar();
    }
}

class CancelarPlatoCommand implements Command {
    private Plato plato;

    public CancelarPlatoCommand(Plato plato) {
        this.plato = plato;
    }

    public void execute() {
        plato.cancelar();
    }

    public void undo() {
        plato.agregar();
    }
}
// ===== INVOCADOR =====
class Pedido {
    private List<Command> commands = new ArrayList<>();

    public void agregarComando(Command command) {
        commands.add(command);
        System.out.println("Comando agregado: " + command.getClass().getSimpleName());
    }

    public void ejecutarComandos() {
        System.out.println("\nEjecutando comandos del pedido...");
        for (Command c : commands) {
            c.execute();
        }
    }

    public void deshacerUltimo() {
        if (!commands.isEmpty()) {
            System.out.println("\nDeshaciendo último comando...");
            commands.remove(commands.size() - 1).undo();
        }
    }
}
// ===== USO =====
public class CommandRestaurante {
    public static void main(String[] args) {
        Plato plato1 = new Plato("Pizza");
        Plato plato2 = new Plato("Ensalada");

        Pedido pedido = new Pedido();
        pedido.agregarComando(new AgregarPlatoCommand(plato1));
        pedido.agregarComando(new AgregarPlatoCommand(plato2));
        pedido.agregarComando(new CancelarPlatoCommand(plato1));

        pedido.ejecutarComandos();
        pedido.deshacerUltimo();
    }
}
