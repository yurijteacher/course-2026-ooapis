package ua.com.kneu.unit11.configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionToDB {


    public Connection getConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/course_ooaipis_2026",
                    "root",
                    "root1234");
            System.out.println("Connected to database successfully!!!");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }


}
