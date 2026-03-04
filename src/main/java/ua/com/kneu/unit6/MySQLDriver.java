package ua.com.kneu.unit6;

public class MySQLDriver implements DriverJdbc {

    @Override
    public Object getConnection(String url, String username, String password) {
        return "connection to MySQL Server";
    }

    @Override
    public void execute(String sql) {
        System.out.println("Executing: " + sql);
    }
}
