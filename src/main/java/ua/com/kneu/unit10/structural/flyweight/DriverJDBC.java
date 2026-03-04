package ua.com.kneu.unit10.structural.flyweight;

import java.util.List;

public interface DriverJDBC {

    Object getConnection(String url, String username, String password);
    void execute(String sql);
    List<Object> executeQuery(String sql);


}
