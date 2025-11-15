package dao;

import model.Airline;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AirlineDAO {
    
    public List<Airline> getAllAirlines() throws SQLException {
        List<Airline> airlines = new ArrayList<>();
        String sql = "SELECT id, name, code FROM airlines ORDER BY name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Airline airline = new Airline(rs.getString("name"), rs.getString("code"));
                airline.setId(rs.getInt("id"));
                airlines.add(airline);
            }
        }
        return airlines;
    }
    
    public Airline getAirlineById(int id) throws SQLException {
        String sql = "SELECT id, name, code FROM airlines WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Airline airline = new Airline(rs.getString("name"), rs.getString("code"));
                    airline.setId(rs.getInt("id"));
                    return airline;
                }
            }
        }
        return null;
    }
    
    public Airline addAirline(Airline airline) throws SQLException {
        String sql = "INSERT INTO airlines (name, code) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, airline.getName());
            ps.setString(2, airline.getCode());
            
            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating airline failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    airline.setId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating airline failed, no ID obtained.");
                }
            }
        }
        return airline;
    }
    
    public boolean updateAirline(Airline airline) throws SQLException {
        String sql = "UPDATE airlines SET name = ?, code = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, airline.getName());
            ps.setString(2, airline.getCode());
            ps.setInt(3, airline.getId());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteAirline(int id) throws SQLException {
        String sql = "DELETE FROM airlines WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean airlineExists(String name, String code) throws SQLException {
        String sql = "SELECT COUNT(*) FROM airlines WHERE name = ? OR code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            ps.setString(2, code);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
    
    public int getAirlineCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM airlines";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}
