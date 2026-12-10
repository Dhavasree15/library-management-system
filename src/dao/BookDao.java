package dao;

import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    public void add(Book book) {
        String sql = "INSERT INTO books (id, title, author) VALUES (?, ?, ?)";
        // try-with-resources closes the connection automatically
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }

    // Returns null if the book does not exist
    public Book findById(int id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }

    public List<Book> searchByTitle(String keyword) {
        String sql = "SELECT * FROM books WHERE LOWER(title) LIKE ?";
        List<Book> result = new ArrayList<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
        return result;
    }

    public List<Book> findAll() {
        List<Book> result = new ArrayList<>();
        try (Connection con = Database.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM books")) {
            while (rs.next()) result.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
        return result;
    }

    // memberId = null means "mark the book as available again"
    public void setIssuedTo(int bookId, Integer memberId) {
        String sql = "UPDATE books SET issued_to = ? WHERE id = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (memberId == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, memberId);
            ps.setInt(2, bookId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }

    // How many books this member currently holds
    public int countIssuedTo(int memberId) {
        String sql = "SELECT COUNT(*) FROM books WHERE issued_to = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }

    // Converts one database row into a Book object
    private Book mapRow(ResultSet rs) throws SQLException {
        int issuedTo = rs.getInt("issued_to");
        boolean isNull = rs.wasNull(); // getInt returns 0 for NULL, so we must check
        return new Book(rs.getInt("id"), rs.getString("title"),
                rs.getString("author"), isNull ? null : issuedTo);
    }
}
