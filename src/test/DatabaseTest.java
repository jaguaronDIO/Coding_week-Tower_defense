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

    /*
    @Test
    void testCreation() throws SQLException {

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver SQLite non trouvé ! Vérifiez le JAR.");
        }

        String url_test = "test.db";
        String sql1 = "CREATE TABLE IF NOT EXISTS patate (id INT PRIMARY KEY, espece TEXT)";
        String sql2 = "INSERT INTO patate VALUES (1, 'rose')";
        String sql3 = "SELECT * FROM patate";

        db.newConnection(url_test);
        assertNotNull(db.getConnection());
        Statement stmt = db.createStatement(db.getConnection());
        assertNotNull(stmt);
        db.executeQueryCreate(db.getConnection(), stmt, sql1);
        Statement stmt2 = db.createStatement(db.getConnection());
        assertNotNull(stmt2);
        db.executeQueryUpdate(db.getConnection(), stmt2, sql2);
        Statement stmt3 = db.createStatement(db.getConnection());
        assertNotNull(stmt3);
        ResultSet resultSet =  db.executeQuerySelect(db.getConnection(), stmt3, sql3);
        assertNotNull(resultSet);
        System.out.println(resultSet.getInt("id"));
        System.out.println(resultSet.getString("espece"));
        db.closeStatement(stmt);
        db.closeStatement(stmt2);
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }
    */

    @Test
    void testPlayer() throws SQLException {
        String url = "dungeon_player.db";

        db.newConnection(url);
        db.createTablePlayers();
        db.addPlayer(1, "Pablo", "mpd14", "belebele");
        db.addPlayer(2, "Frank", "ceciEst1MotDePasse", "wft");
        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM players");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM players");
        while (resultSet.next()) {
            System.out.println(resultSet.getString("username"));
        }
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void testGames() throws SQLException {
        String url = "dungeon_game.db";
        db.newConnection(url);

        db.createTableGames();
        db.addGame("ex45", 12, 60, 2, 1);
        db.addGame("lkd8", 62, 20, 4, 1);
        db.addGame("jdgr", 82, 360, 3, 2);

        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM games");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM games");
        while (resultSet.next()) {
            System.out.println(resultSet.getString("score"));
        }
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void testMaps() throws SQLException {
        String url = "dungeon_map.db";
        db.newConnection(url);

        db.createTableMaps();
        db.addMaps("lkd8", 3, 12, 18, "aouh");
        db.addMaps("15ea", 15, 1, 1, "chips");
        db.addMaps("bhad", 6, 5, 30, "jjjjjsjdkhd");

        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM maps");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM maps");
        while (resultSet.next()) {
            System.out.println(resultSet.getString("serialised_object"));
        }
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void deletePlayer() throws SQLException {
        db.newConnection("dungeon_delete.db");

        db.createTablePlayers();
        db.addPlayer(1, "Pablo", "mpd14", "belebele");
        db.addPlayer(2, "Frank", "ceciEst1MotDePasse", "wft");
        db.createTableGames();
        db.addGame("ex45", 12, 60, 2, 1);
        db.addGame("lkd8", 62, 20, 4, 1);
        db.addGame("jdgr", 82, 360, 3, 2);
        db.createTableMaps();
        db.addMaps("lkd8", 3, 12, 18, "aouh");
        db.addMaps("15ea", 15, 1, 1, "chips");
        db.addMaps("bhad", 6, 5, 30, "jjjjjsjdkhd");

        db.deletePlayer(1);

        db.closeConnection(db.getConnection());
    }
}