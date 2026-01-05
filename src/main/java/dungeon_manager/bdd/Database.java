package main.java.dungeon_manager.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    static Connection connection;

    public static Connection getConnection(String name) {
        String url_name = "jdbc:sqlite:" + name;
        try (Connection connection = DriverManager.getConnection(url_name)){
            System.out.println("Connected to " + url_name);
            return connection;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public static void closeConnection(Connection connection) {
        try {
            if (connection != null) {
                connection.close();
            }
            System.out.println("Connection closed");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
