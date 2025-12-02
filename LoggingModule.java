package org.example;

public class LoggingModule implements Subscriber{
    @Override
    public void update(String event) {
        System.out.println("Логування події: " + event);
    }
}
