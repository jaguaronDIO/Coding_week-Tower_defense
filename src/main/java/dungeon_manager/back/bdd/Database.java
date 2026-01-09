package dungeon_manager.back.bdd;

import java.io.Serializable;
import java.sql.*;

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
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Connection getConnection() {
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
        try {
            Statement statement = connection.createStatement();
            return statement;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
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

    public ResultSet executeQuerySelect(PreparedStatement statement, String query) throws SQLException {
        try {
            var resultSet = statement.executeQuery();
            System.out.println("Query " + query + " executed successfully");
            // cannot get proper result because it depends on query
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

    public void executeQueryUpdate(Connection connection, PreparedStatement statement, String query) throws SQLException {
        try {
            statement.executeUpdate();
            System.out.println("Query " + query + " executed successfully");
            // no idea of how to get proper result because it depends on query
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createTablePlayers() throws SQLException{
        String player = "CREATE TABLE IF NOT EXISTS Players (player_id INT, username TEXT, password TEXT, PRIMARY KEY (player_id));";
        Statement stmt = this.createStatement(this.getConnection());
        this.executeQueryCreate(this.getConnection(), stmt, player);
        this.closeStatement(stmt);
    }

    public void createTableGames() throws SQLException {
        System.out.println("Creating table Games");
        String games = "CREATE TABLE IF NOT EXISTS Games (game_id TEXT, serialized_session TEXT, player_id INT, FOREIGN KEY (player_id) REFERENCES Players(player_id));";
        Statement stmt = this.createStatement(this.getConnection());
        this.executeQueryCreate(this.getConnection(), stmt, games);
        this.closeStatement(stmt);
    }


    public boolean addPlayer(int player_id, String username, String password) throws SQLException {
        String adder = "INSERT INTO players(player_id, username, password) VALUES (?, ?, ?)";
        var stmt2 = this.getConnection().prepareStatement(adder);
        stmt2.setDouble(1, player_id);
        stmt2.setString(2, username);
        stmt2.setString(3, password); //TODO : hacher les mots de passe !
        this.executeQueryUpdate(this.getConnection(), stmt2, adder);
        this.closeStatement(stmt2);
        return true;
    }

    public void addGame(int game_id, String serialized_session, int player_id) throws SQLException {
        String adder = "INSERT INTO Games(game_id, serialized_session, player_id) VALUES (?, ?, ?)";
        var stmt = this.getConnection().prepareStatement(adder);
        stmt.setInt(1, game_id);
        stmt.setString(2, serialized_session);
        stmt.setInt(3, player_id);
        this.executeQueryUpdate(this.getConnection(), stmt, adder);
        this.closeStatement(stmt);
    }

    public void deleteGame(int game_id) throws SQLException{
        String delete_game = "DELETE FROM Games WHERE game_id = ?;";
        var prep_del_game = this.getConnection().prepareStatement(delete_game);
        prep_del_game.setInt(1, game_id);
        this.executeQueryUpdate(this.getConnection(), prep_del_game, delete_game);

        this.closeStatement(prep_del_game);
    }

    public void deletePlayer(int player_id) throws SQLException {
        String delete_game = "DELETE FROM Games WHERE player_id = ?;";
        var prep_del_game = this.getConnection().prepareStatement(delete_game);
        prep_del_game.setInt(1, player_id);
        this.executeQueryUpdate(this.getConnection(), prep_del_game, delete_game);

        String delete_player = "DELETE FROM players WHERE player_id = ?;";
        var prep_del_player = this.getConnection().prepareStatement(delete_player);
        prep_del_player.setInt(1, player_id);
        this.executeQueryUpdate(this.getConnection(), prep_del_player, delete_player);

        this.closeStatement(prep_del_player);
        this.closeStatement(prep_del_game);
    }

    public boolean checkConnexionPlayer(String username, String password) throws SQLException {
        String searcher = "SELECT * FROM players WHERE username=? AND password=?;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        stmt2.setString(1, username);
        stmt2.setString(2, password); //TODO : hacher les mots de passe !
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res = resultSet.getString("username");
        this.closeStatement(stmt2);
        return res != null;
    }

    public int getIdPLayerFromUsername(String username) throws SQLException {
        String searcher = "SELECT player_id FROM players WHERE username=?;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        stmt2.setString(1, username);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res = resultSet.getInt("player_id");

        System.out.printf("resultat de res %d\n", res);
        this.closeStatement(stmt2);
        return res;
    }

    public int getMaxIdPlayer() throws SQLException {
        String searcher = "SELECT player_id FROM players ORDER BY player_id DESC LIMIT 1;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res = resultSet.getInt("player_id");
        this.closeStatement(stmt2);
        return res;
    }

    public int getMaxIdSession() throws SQLException {
        String searcher = "SELECT game_id FROM Games ORDER BY game_id DESC LIMIT 1;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res = resultSet.getInt("game_id");
        this.closeStatement(stmt2);
        return res;
    }

    public int getLastSessionId(int player_id) throws SQLException {
        String searcher = "SELECT game_id FROM Games WHERE player_id=?;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        stmt2.setInt(1, player_id);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res =  resultSet.getInt("game_id");
        this.closeStatement(stmt2);
        return res;
    }

    public String getLastSession(int player_id) throws SQLException {
        String searcher = "SELECT serialized_session FROM Games WHERE player_id=? ORDER BY serialized_session DESC LIMIT 1;"; //normalement il en existe une seule
        var stmt2 = this.getConnection().prepareStatement(searcher);
        stmt2.setInt(1, player_id);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res =  resultSet.getString("serialized_session");
        this.closeStatement(stmt2);
        return res;
    }
}
