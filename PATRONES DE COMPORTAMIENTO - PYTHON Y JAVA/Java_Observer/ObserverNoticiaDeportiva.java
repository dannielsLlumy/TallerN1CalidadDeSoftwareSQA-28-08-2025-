package Java_Observer;

import java.util.ArrayList;
import java.util.List;

// ===== INTERFAZ OBSERVER =====
interface Observer{
    void update(String match);
}

// ===== SUEJETO (PUBLISHER) =====
class SportsNews{
    private List<Observer> subscribers = new ArrayList<>();
    private String latestMatch;

    public void addSubscriber(Observer o){
        subscribers.add(o);
    }

    public void addMatch(String match){
        this.latestMatch = match;
        System.out.println("\nNuevo partido agregado: " + match);
        notifySubscribers();
    }

    private void notifySubscribers(){
        for(Observer o : subscribers){
            o.update(latestMatch);
        }
    }
}

// ===== OBSERVADOR CONCRETO =====
class User implements Observer{
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String match) {
        System.out.println(name + " recibió la notificación -> Partido nuevo: " + match);
    }
}

// ===== MAIN =====
public class ObserverNoticiaDeportiva{
    public static void main(String[] args) {
        SportsNews news = new SportsNews();
        User u1 = new User("Carlos");
        User u2 = new User("María");

        news.addSubscriber(u1);
        news.addSubscriber(u2);

        news.addMatch("Barcelona vs Real Madrid");
        news.addMatch("Ecuador vs Brasil");
    }
}