package org.example;

public class UserInterface implements Subscriber{
    @Override
    public void update(String event){
        System.out.println("Повідомлення користувачу: \"" + event + ". Ласкаво просимо!");
    }
}
