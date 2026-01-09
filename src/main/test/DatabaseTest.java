import dungeon_manager.back.bdd.Database;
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
    void testPlayer() throws SQLException {
        String url = "dungeon_player.db";

        db.newConnection(url);
        db.createTablePlayers();
        db.addPlayer(1, "Pablo", "mpd14");
        db.addPlayer(2, "Frank", "ceciEst1MotDePasse");
        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM players");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM players");
        Array<String> realNames = {"Pablo", "Franck"};
        int i = 0;
        while (resultSet.next()) {
            System.out.println(resultSet.getString("username"));
            assertEquals(realNames[i], resultSet.getString("username"));
            i = i + 1;
        }
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void testGames() throws SQLException {
        String url = "dungeon_game.db";
        db.newConnection(url);

        db.createTableGames();
        db.addGame("ex45", "aouh", 1);
        db.addGame("lkd8", "bele bele", 1);
        db.addGame("jdgr", "Jason", 2);

        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM games");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM games");
        Array<String> realGame = {"aouh", "bele bele", "Jason"};
        int i = 0;
        while (resultSet.next()) {
            System.out.println(resultSet.getString("serialized_game"));
            assertEquals(realGame[i], resultSet.getString("serialized_game"));
            i = i + 1;
        }
        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void deletePlayer() throws SQLException {
        db.newConnection("dungeon_delete.db");

        db.createTablePlayers();
        db.addPlayer(1, "Pablo", "mpd14");
        db.addPlayer(2, "Frank", "ceciEst1MotDePasse");
        db.createTableGames();
        db.addGame("ex45", "aouh", 1);
        db.addGame("lkd8", "bele bele", 1);
        db.addGame("jdgr", "Jason", 2);

        db.deletePlayer(1);
        PreparedStatement stmt3 = db.getConnection().prepareStatement("SELECT * FROM players WHERE player_id=1");
        ResultSet resultSet =  db.executeQuerySelect(stmt3, "SELECT * FROM players WHERE player_id=1");
        assertNull(resultSet);

        db.closeStatement(stmt3);
        db.closeConnection(db.getConnection());
    }

    @Test
    void testConnexionPlayer() throws SQLException {
        db.newConnection("dungeon_connexion.db");

        db.createTablePlayers();
        db.addPlayer(1, "Pablo", "mpd14", "belebele");
        db.addPlayer(2, "Frank", "ceciEst1MotDePasse", "wft");
        db.createTableGames();
        db.addGame("ex45", "aouh", 1);
        db.addGame("lkd8", "bele bele", 1);
        db.addGame("jdgr", "Jason", 2);

        assertTrue(db.checkConnexionPlayer("Pablo", "mpd14"));
        assertFalse(db.checkConnexionPlayer("Pablo", "ncugireyg"));
    }

}