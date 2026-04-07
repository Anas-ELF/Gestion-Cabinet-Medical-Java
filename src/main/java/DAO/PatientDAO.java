package DAO;

import DB.DBConnection;
import Entites.Patient;

import java.sql.*;
import java.util.*;

public class PatientDAO {

    public void save(Patient p) throws SQLException {
        String sql = "INSERT INTO patients(nom, Telephone, email) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getTelephone());
            ps.setString(3, p.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Patient> findAll() throws SQLException {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("Telephone"),
                    rs.getString("email")
                ));
            }
        }
        return list;
    }

    public Patient findById(int id) throws SQLException {
        String sql = "SELECT * FROM patients WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Patient(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("Telephone"),
                    rs.getString("email")
                );
            }
        }
        return null;
    }
}