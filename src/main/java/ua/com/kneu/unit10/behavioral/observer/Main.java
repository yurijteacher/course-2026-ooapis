package ua.com.kneu.unit10.behavioral.observer;

public class Main {

    public static void main(String[] args) {

        WebSiteJavaDeveloper webSiteVacancy = new WebSiteJavaDeveloper();
        Observer observer1 = new Subscriber("Vasya Pypkin");
        Observer observer2 = new Subscriber("Iva Pypkina");

        webSiteVacancy.addObserver(observer1);
        webSiteVacancy.addObserver(observer2);

        webSiteVacancy.addNewVacancy("Java Developer 5 років стажу");
        webSiteVacancy.addNewVacancy("C# Developer ");

        webSiteVacancy.removeVacancy("C# Developer ");
        webSiteVacancy.addNewVacancy("C++ Developer ");
    }

}
