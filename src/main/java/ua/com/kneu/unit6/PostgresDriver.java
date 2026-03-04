package ua.com.kneu.unit6;

public class PostgresDriver implements DriverJdbc{
    @Override
    public Object getConnection(String url, String username, String password) {
        return "connection to PostgreSQL server";
    }

    @Override
    public void execute(String sql) {
        System.out.println("Executing: " + sql);
    }
}
