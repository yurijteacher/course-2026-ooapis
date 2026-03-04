package ua.com.kneu.unit10.behavioral.observer;

public interface Observed {

    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();

}
