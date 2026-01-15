package tn.edu.faculte.dao;

import tn.edu.faculte.entites.Eleve;
import tn.edu.faculte.entites.Groupe;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EleveDAO {
    
    private Connection conn;
    
    public EleveDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public Eleve authentifier(String user, String pass) {
        String sql = "SELECT e.*, g.nom_groupe, g.annee_scolaire, g.specialite " +
                     "FROM eleves e LEFT JOIN groupes g ON e.groupe_id = g.groupe_id " +
                     "WHERE e.username = ? AND e.password = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireEleveAvecGroupe(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Eleve> recupererParGroupe(int groupeId) {
        List<Eleve> liste = new ArrayList<>();
        String sql = "SELECT * FROM eleves WHERE groupe_id = ? ORDER BY nom_eleve, prenom_eleve";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, groupeId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                liste.add(construireEleve(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public Eleve recupererParId(int id) {
        String sql = "SELECT e.*, g.nom_groupe, g.annee_scolaire, g.specialite " +
                     "FROM eleves e LEFT JOIN groupes g ON e.groupe_id = g.groupe_id " +
                     "WHERE e.eleve_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireEleveAvecGroupe(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Eleve construireEleve(ResultSet rs) throws SQLException {
        Eleve e = new Eleve();
        e.setEleveId(rs.getInt("eleve_id"));
        e.setCne(rs.getString("cne"));
        e.setNomEleve(rs.getString("nom_eleve"));
        e.setPrenomEleve(rs.getString("prenom_eleve"));
        
        Date d = rs.getDate("date_naissance");
        if (d != null) {
            e.setDateNaissance(d.toLocalDate());
        }
        
        e.setGroupeId(rs.getInt("groupe_id"));
        e.setUsername(rs.getString("username"));
        e.setPassword(rs.getString("password"));
        return e;
    }
    
    private Eleve construireEleveAvecGroupe(ResultSet rs) throws SQLException {
        Eleve e = construireEleve(rs);
        
        try {
            Groupe g = new Groupe();
            g.setGroupeId(rs.getInt("groupe_id"));
            g.setNomGroupe(rs.getString("nom_groupe"));
            g.setAnneeScolaire(rs.getString("annee_scolaire"));
            g.setSpecialite(rs.getString("specialite"));
            e.setGroupe(g);
        } catch (SQLException ignored) {}
        
        return e;
    }
}
