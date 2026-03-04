package ua.com.kneu.unit10.structural.flyweight;

import java.util.List;

public class MySQLDriver implements DriverJDBC {

    @Override
    public Object getConnection(String url, String username, String password) {
        return "connection to MySQL";
    }

    @Override
    public void execute(String sql) {
        System.out.println("Executing SQL: " + sql);
    }

    @Override
    public List<Object> executeQuery(String sql) {
        return List.of("1","2","3");
    }
}
