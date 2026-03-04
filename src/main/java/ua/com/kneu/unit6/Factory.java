package ua.com.kneu.unit6;

public class Factory {

    public DriverJdbc getDriver(String db){

        DriverJdbc driver = null;

        switch (db){
            case "mysql": driver = new MySQLDriver();
                          break;
            case "postgres": driver = new PostgresDriver();
                          break;
        }

        return driver;
    }



}
