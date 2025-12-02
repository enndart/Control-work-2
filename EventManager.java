package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow;

public class EventManager {
    private static EventManager instance;
    private final List<Subscriber> subscribers = new ArrayList<>();
    private EventManager(){}
    public static synchronized EventManager getInstance(){
        if(instance == null){
            instance = new EventManager();
        }
        return instance;
    }
    public void subscribe(Subscriber subscriber){
        subscribers.add(subscriber);
    }
    public void notifySubscribers(String event){
        System.out.println("\nРозсилка події: \"" + event + "\"");
        for(Subscriber s : subscribers){
            s.update(event);
        }
    }
}
