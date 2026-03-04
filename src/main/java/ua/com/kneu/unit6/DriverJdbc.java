package ua.com.kneu.unit6;

public interface DriverJdbc {

    Object getConnection(String url, String username, String password);

    void execute(String sql);


}
