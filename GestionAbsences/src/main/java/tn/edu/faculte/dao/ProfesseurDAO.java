package tn.edu.faculte.dao;

import tn.edu.faculte.entites.Professeur;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesseurDAO {
    
    private Connection conn;
    
    public ProfesseurDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public Professeur authentifier(String user, String pass) {
        String sql = "SELECT * FROM professeurs WHERE username = ? AND password = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireProf(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public Professeur recupererParId(int id) {
        String sql = "SELECT * FROM professeurs WHERE prof_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireProf(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Professeur> recupererTous() {
        List<Professeur> liste = new ArrayList<>();
        String sql = "SELECT * FROM professeurs ORDER BY nom_prof";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                liste.add(construireProf(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Professeur construireProf(ResultSet rs) throws SQLException {
        Professeur p = new Professeur();
        p.setProfId(rs.getInt("prof_id"));
        p.setCin(rs.getString("cin"));
        p.setNomProf(rs.getString("nom_prof"));
        p.setPrenomProf(rs.getString("prenom_prof"));
        p.setTelephone(rs.getString("telephone"));
        p.setUsername(rs.getString("username"));
        p.setPassword(rs.getString("password"));
        return p;
    }
}
