package ua.com.kneu.unit10.creational.factory;

import java.util.HashMap;
import java.util.Map;

public class Factory {

    Map<String, DriverJDBC> drivers = new HashMap<>();

    public DriverJDBC getDriver(String name) {

        DriverJDBC driver = drivers.get(name);

        if (driver == null) {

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

            drivers.put(name, driver);
        }

        return driver;
    }


}
