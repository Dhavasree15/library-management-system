package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    // Creates library.db in the folder you run the program from
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Creates the tables only if they don't exist yet
    public static void init() {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS books ("
                    + "id INTEGER PRIMARY KEY, "
                    + "title TEXT NOT NULL, "
                    + "author TEXT NOT NULL, "
                    + "issued_to INTEGER)");
            st.execute("CREATE TABLE IF NOT EXISTS members ("
                    + "id INTEGER PRIMARY KEY, "
                    + "name TEXT NOT NULL)");
        } catch (SQLException e) {
            throw new RuntimeException("Could not set up database: " + e.getMessage(), e);
        }
    }
}