package DAO;

import DB.DBConnection;
import Entites.Cat;

import java.sql.*;

public class CatDAO {

    public Cat findById(int id) throws SQLException {
        String sql = "SELECT * FROM categories WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Cat(
                    rs.getInt("id"),
                    rs.getString("designation"),
                    rs.getString("description")
                );
            }
        }
        return null;
    }

    public void save(Cat c) throws SQLException {
        String sql = "INSERT INTO categories(designation, description) VALUES(?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getDesignation());
            ps.setString(2, c.getDescription());
            ps.executeUpdate();
        }
    }

    public void update(Cat c) throws SQLException {
        String sql = "UPDATE categories SET designation=?, description=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getDesignation());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getId());
            ps.executeUpdate();
        }
    }
}