package Java_Mediator;

import java.util.*;
// ===== MEDIATOR ABSTRACTO =====
interface GameMediator {
    void send(String message, Player sender);
}
// ===== MEDIATOR CONCRETO =====
class GameRoom implements GameMediator {
    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
    }

    @Override
    public void send(String message, Player sender) {
        for (Player player : players) {
            if (player != sender) {
                player.receive(message);
            }
        }
    }
}
// ===== COLOABORADOR =====
class Player {
    private String name;
    private GameMediator mediator;

    public Player(String name, GameMediator mediator) {
        this.name = name;
        this.mediator = mediator;
        if (mediator instanceof GameRoom) {
            ((GameRoom) mediator).addPlayer(this);
        }
    }

    public void send(String message) {
        System.out.println(name + " envía: " + message);
        mediator.send(message, this);
    }

    public void receive(String message) {
        System.out.println(name + " recibe: " + message);
    }
}
// ===== USO =====
public class MediatorVideojuegos {
    public static void main(String[] args) {
        GameRoom room = new GameRoom();
        Player p1 = new Player("Jugador1", room);
        Player p2 = new Player("Jugador2", room);
        Player p3 = new Player("Jugador3", room);

        p1.send("Hola equipo, vamos a ganar!");
        p2.send("¡Estoy listo!");
        p3.send("¡Vamos a por todas!");
    }
}
