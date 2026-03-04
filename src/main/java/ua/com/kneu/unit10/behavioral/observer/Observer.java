package ua.com.kneu.unit10.behavioral.observer;


import java.util.List;

public interface Observer {

    void handleEvent(List<String> vacancies);
}
