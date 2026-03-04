package ua.com.kneu.unit10.creational.factory;

public class Main {

    public static void main(String[] args) {

        Factory factory = new Factory();
        DriverJDBC driver = factory.getDriver("postgres");

        System.out.println(driver.getConnection("jdbc:posgres://localhost:5432/test", "posgres", "1234"));
        driver.execute("INSERT INTO test VALUES (?, ?, ?)");


    }

}
