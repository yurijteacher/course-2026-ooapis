package ua.com.kneu.unit10.structural.flyweight;

public class Factory {

    public DriverJDBC getDriver(String name) {

        DriverJDBC driver = null;

        switch (name) {
            case "mysql":
                driver = new MySQLDriver();
                break;
            case "postgres":
                driver = new PostgresDriver();
                break;
            default:
                driver = null;
        }

        return driver;
    }


}
