package org.example;

public class AuthModule {
    public void loginUser(String username){
        String event = "Користувач \"" + username + "\" авторизувався";
        System.out.println("Генерується подія -> " + event);
        EventManager.getInstance().notifySubscribers(event);
    }
    public void logoutUser(String username){
        String event = "Користувач \"" + username + "\" вийшов";
        System.out.println("Генерується подія -> " + event);
        EventManager.getInstance().notifySubscribers(event);
    }
}
