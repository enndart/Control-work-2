package org.example;
public class Main {
    public static void main(String[] args) {
        EventManager eventManager = EventManager.getInstance();
        LoggingModule logger = new LoggingModule();
        UserInterface ui = new UserInterface();

        eventManager.subscribe(logger);
        eventManager.subscribe(ui);

        AuthModule auth = new AuthModule();
        auth.loginUser("Сергій");
        auth.loginUser("Роман");
    }
}