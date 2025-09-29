package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseHelper {
    private Connection connection;

    public DatabaseHelper(String url, String username, String password) throws SQLException {
        this.connection = DriverManager.getConnection(url, username, password);
    }

    public ResultSet executeQuery(String query) throws SQLException {
        ResultSet resultSet = connection.createStatement().executeQuery(query);
        return  resultSet;
    }

    public void closeConnection() throws SQLException{
        if (connection != null)
        {
            connection.close();
        }
    }
}
