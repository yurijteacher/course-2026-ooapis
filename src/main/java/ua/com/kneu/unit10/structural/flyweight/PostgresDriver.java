package ua.com.kneu.unit10.structural.flyweight;

import java.util.List;

public class PostgresDriver implements DriverJDBC {

    @Override
    public Object getConnection(String url, String username, String password) {
        return "connection to PostgreSQL";
    }

    @Override
    public void execute(String sql) {
        System.out.println("Executing SQL: " + sql);
    }

    @Override
    public List<Object> executeQuery(String sql) {
        return List.of("3","2","1");
    }
}
