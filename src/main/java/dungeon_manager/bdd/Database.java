package main.java.dungeon_manager.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private Connection connection;

    public Database() {
        connection = null;
    }

    public void newConnection(String name) {
        String url_name = "jdbc:sqlite:" + name;
        try {
            this.connection = DriverManager.getConnection(url_name);
            System.out.println("Connected to " + url_name);
            System.out.println(connection);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Connection getConnection() {
        System.out.println(connection.toString());
        return connection;
    }

    public void closeConnection(Connection connection) {
        try {
            if (connection != null) {
                connection.close();
            }
            System.out.println("Connection closed");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Statement createStatement(Connection connection) {
        System.out.println("Creating statement");
        try {
            Statement statement = connection.createStatement();
            System.out.println("Statement created");
            return statement;
        } catch (SQLException e) {
            System.out.println("noooooooo");
            System.out.println(e.getMessage());
            System.out.println("ok");
            return null;
        }
    }

    public void closeStatement(Statement statement) {
        try {
            if (statement != null) {
                statement.close();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet executeQuerySelect(Connection connection, Statement statement, String query) throws SQLException {
        try {
            ResultSet resultSet = statement.executeQuery(query);
            System.out.println("Query " + query + " executed successfully");
            // no idea of how to get proper result because it depends on query
            return resultSet;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public void executeQueryCreate(Connection connection, Statement statement, String query) throws SQLException {
        try {
            statement.executeQuery(query);
            System.out.println("Query " + query + " executed successfully");
            // no idea of how to get proper result because it depends on query
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet executeQueryUpdate(Connection connection, Statement statement, String query) throws SQLException {
        try {
            ResultSet resultSet = statement.executeQuery(query);
            System.out.println("Query " + query + " executed successfully");
            // no idea of how to get proper result because it depends on query
            return resultSet;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
