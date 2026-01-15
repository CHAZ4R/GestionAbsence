package tn.edu.faculte.dao;

import tn.edu.faculte.entites.Administrateur;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;

public class AdministrateurDAO {
    
    private Connection conn;
    
    public AdministrateurDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public Administrateur authentifier(String user, String pass) {
        String sql = "SELECT * FROM administrateurs WHERE username = ? AND password = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireAdmin(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public Administrateur recupererParId(int id) {
        String sql = "SELECT * FROM administrateurs WHERE admin_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireAdmin(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Administrateur construireAdmin(ResultSet rs) throws SQLException {
        Administrateur a = new Administrateur();
        a.setAdminId(rs.getInt("admin_id"));
        a.setNomAdmin(rs.getString("nom_admin"));
        a.setPrenomAdmin(rs.getString("prenom_admin"));
        a.setUsername(rs.getString("username"));
        a.setPassword(rs.getString("password"));
        return a;
    }
}
