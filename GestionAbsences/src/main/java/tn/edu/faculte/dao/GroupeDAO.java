package tn.edu.faculte.dao;

import tn.edu.faculte.entites.Groupe;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GroupeDAO {
    
    private Connection conn;
    
    public GroupeDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public List<Groupe> recupererTous() {
        List<Groupe> liste = new ArrayList<>();
        String sql = "SELECT * FROM groupes ORDER BY nom_groupe";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Groupe g = extraireGroupe(rs);
                liste.add(g);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public Groupe recupererParId(int id) {
        String sql = "SELECT * FROM groupes WHERE groupe_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return extraireGroupe(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Groupe extraireGroupe(ResultSet rs) throws SQLException {
        Groupe g = new Groupe();
        g.setGroupeId(rs.getInt("groupe_id"));
        g.setNomGroupe(rs.getString("nom_groupe"));
        g.setAnneeScolaire(rs.getString("annee_scolaire"));
        g.setSpecialite(rs.getString("specialite"));
        return g;
    }
}
