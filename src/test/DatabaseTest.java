package test;

import main.java.dungeon_manager.bdd.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {
    private Database db;

    @BeforeEach
    void setUp() throws SQLException, ClassNotFoundException {
        db = new Database();
    }

    @Test
    void testCreation() throws SQLException {
        String url_test = "test.db";
        String sql = "CREATE TABLE patate (id INT PRIMARY KEY, espece TEXT)";

        db.newConnection(url_test);
        assertNotNull(db.getConnection());
        Statement stmt = db.createStatement(db.getConnection());
        assertNotNull(stmt);
        ResultSet resultSet =  db.executeQuery(db.getConnection(), stmt, sql);
        assertNotNull(resultSet);
        db.closeStatement(stmt);
        db.closeConnection(db.getConnection());
    }
}