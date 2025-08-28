package Java_State;
// ===== INTERFACE =====
interface State {
    State change();
}

// ===== CLASE CONCRETA =====
class RedState implements State {
    public State change() {
        System.out.println("Semáforo en ROJO -> Detenerse");
        return new GreenState();
    }
}

class GreenState implements State {
    public State change() {
        System.out.println("Semáforo en VERDE -> Avanzar");
        return new YellowState();
    }
}

class YellowState implements State {
    public State change() {
        System.out.println("Semáforo en AMARILLO -> Precaución");
        return new RedState();
    }
}
// ===== CONTEXTO =====
class TrafficLight {
    private State state;

    public TrafficLight() {
        state = new RedState();
    }

    public void next() {
        state = state.change();
    }
}

// ===== MAIN =====
public class StateSemaforoInteligente {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight();
        for (int i = 0; i < 5; i++) {
            light.next();
        }
    }
}
