package com.narxoz.rpg.observer;

import java.util.ArrayList;
import java.util.List;

public class EventBus {

    private final List<GameObserver> observers = new ArrayList<>();

    public void registerObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void publish(GameEvent event) {
        List<GameObserver> snapshot = new ArrayList<>(observers);
        for (GameObserver observer : snapshot) {
            observer.onEvent(event);
        }
    }
}
