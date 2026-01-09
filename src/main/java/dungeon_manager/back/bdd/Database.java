package dungeon_manager.back.bdd;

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
            System.out.println("aaaaaaah");
            System.out.println(e.getMessage());
        }
    }

    public void createTablePlayers() throws SQLException{
        String player = "CREATE TABLE IF NOT EXISTS Players (player_id INT, username TEXT, password TEXT, serialised_session TEXT, PRIMARY KEY (player_id));";
        Statement stmt = this.createStatement(this.getConnection());
        this.executeQueryCreate(this.getConnection(), stmt, player);
        this.closeStatement(stmt);
    }

    public void createTableGames() throws SQLException {
        String games = "CREATE TABLE IF NOT EXISTS Games (game_id TEXT, score INT, money INT, level INT, player INT, serialised_game TEXT, FOREIGN KEY (player) REFERENCES Players(player_id));";
        Statement stmt = this.createStatement(this.getConnection());
        this.executeQueryCreate(this.getConnection(), stmt, games);
        this.closeStatement(stmt);
    }

    public void createTableMaps() throws SQLException {
        String maps = "CREATE TABLE IF NOT EXISTS Maps (game_id TEXT, num_placement INT, x INT, y INT, serialised_object TEXT, FOREIGN KEY (game_id) REFERENCES Games(game_id), PRIMARY KEY (game_id, num_placement));";
        Statement stmt = this.createStatement(this.getConnection());
        this.executeQueryCreate(this.getConnection(), stmt, maps);
        this.closeStatement(stmt);
    }

    public boolean addPlayer(int player_id, String username, String password, String serialised_session) throws SQLException {
        String adder = "INSERT INTO players(player_id, username, password, serialised_session) VALUES (?, ?, ?, ?)";
        var stmt2 = this.getConnection().prepareStatement(adder);
        stmt2.setDouble(1, player_id);
        stmt2.setString(2, username);
        stmt2.setString(3, password); //TODO : hacher les mots de passe !
        stmt2.setString(4, serialised_session);
        this.executeQueryUpdate(this.getConnection(), stmt2, adder);
        this.closeStatement(stmt2);
        return true;
    }

    public void addGame(String game_id, int score, int money, int level, int player) throws SQLException {
        String adder = "INSERT INTO Games(game_id, score, money, level, player) VALUES (?, ?, ?, ?, ?)";
        var stmt = this.getConnection().prepareStatement(adder);
        stmt.setString(1, game_id);
        stmt.setInt(2, score);
        stmt.setInt(3, money);
        stmt.setInt(4, level);
        stmt.setInt(5, player);
        this.executeQueryUpdate(this.getConnection(), stmt, adder);
        this.closeStatement(stmt);
    }

    public void addMaps(String game_id, int num_placement, int x, int y, String serialised_object) throws SQLException {
        String adder = "INSERT INTO Maps(game_id, num_placement, x, y, serialised_object) VALUES (?, ?, ?, ?, ?)";
        var stmt = this.getConnection().prepareStatement(adder);
        stmt.setString(1, game_id);
        stmt.setInt(2, num_placement);
        stmt.setInt(3, x);
        stmt.setInt(4, y);
        stmt.setString(5, serialised_object);
        this.executeQueryUpdate(this.getConnection(), stmt, adder);
        this.closeStatement(stmt);
    }

    public void deletePlayer(int player) throws SQLException {
        String obtain_game = "SELECT * FROM Games WHERE player = ?;";
        PreparedStatement stmt3 = this.getConnection().prepareStatement(obtain_game);
        stmt3.setInt(1, player);
        var resultSet =  this.executeQuerySelect(stmt3, obtain_game);
        while (resultSet.next()) {
            String delete_map = "DELETE FROM Maps WHERE game_id = ?;"; //TODO : voir si c'est une concatenation ou pas ?  sur SQLite, besoin ''
            var prep_stmt = this.getConnection().prepareStatement(delete_map);
            prep_stmt.setInt(1, resultSet.getInt("game_id"));
            System.out.println(resultSet.getString("game_id"));
            this.executeQueryUpdate(this.getConnection(), prep_stmt, delete_map);
            this.closeStatement(prep_stmt);
        }
        String delete_game = "DELETE FROM Games WHERE player = ?;";
        var prep_del_game = this.getConnection().prepareStatement(delete_game);
        prep_del_game.setInt(1, player);
        this.executeQueryUpdate(this.getConnection(), prep_del_game, delete_game);
        String delete_player = "DELETE FROM players WHERE player_id = ?;";
        var prep_del_player = this.getConnection().prepareStatement(delete_player);
        prep_del_player.setInt(1, player);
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


    public int getMaxIdPlayer() throws SQLException {
        String searcher = "SELECT player_id FROM players ORDER BY player_id DESC LIMIT 1;";
        var stmt2 = this.getConnection().prepareStatement(searcher);
        ResultSet resultSet = this.executeQuerySelect(stmt2, searcher);
        var res = resultSet.getInt("player_id");
        this.closeStatement(stmt2);
        return res;
    }
    //TODO recup l'objet serialise game
}
