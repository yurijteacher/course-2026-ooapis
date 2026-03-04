package ua.com.kneu.unit6;

public class Test {

    static void main() {

        Factory factory = new Factory();

        DriverJdbc driver = factory.getDriver("mysql");

        System.out.println(driver.getConnection("jdbc:mysql://localhost:3306/test", "root", "root"));
        driver.execute("select * from `user`");

        DriverJdbc driver2 = factory.getDriver("postgres");
        System.out.println(driver2.getConnection("jdbc:postgres://localhost:5432/test", "root", "root"));
        driver2.execute("select * from `user`");

    }

}
