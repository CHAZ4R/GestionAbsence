package tn.edu.faculte.dao;

import tn.edu.faculte.entites.*;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoursDAO {
    
    private Connection conn;
    
    public CoursDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public List<Cours> recupererParProfesseur(int profId) {
        List<Cours> liste = new ArrayList<>();
        String sql = "SELECT c.*, m.intitule, m.coefficient, g.nom_groupe, g.annee_scolaire, g.specialite " +
                     "FROM cours c " +
                     "JOIN modules m ON c.module_id = m.module_id " +
                     "JOIN groupes g ON c.groupe_id = g.groupe_id " +
                     "WHERE c.prof_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, profId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                liste.add(construireCours(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public Cours recupererParId(int id) {
        String sql = "SELECT c.*, m.intitule, m.coefficient, g.nom_groupe, g.annee_scolaire, g.specialite " +
                     "FROM cours c " +
                     "JOIN modules m ON c.module_id = m.module_id " +
                     "JOIN groupes g ON c.groupe_id = g.groupe_id " +
                     "WHERE c.cours_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return construireCours(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Cours construireCours(ResultSet rs) throws SQLException {
        Cours c = new Cours();
        c.setCoursId(rs.getInt("cours_id"));
        c.setProfId(rs.getInt("prof_id"));
        c.setModuleId(rs.getInt("module_id"));
        c.setGroupeId(rs.getInt("groupe_id"));
        
        tn.edu.faculte.entites.Module m = new tn.edu.faculte.entites.Module();
        m.setModuleId(rs.getInt("module_id"));
        m.setIntitule(rs.getString("intitule"));
        m.setCoefficient(rs.getInt("coefficient"));
        c.setModule(m);
        
        Groupe g = new Groupe();
        g.setGroupeId(rs.getInt("groupe_id"));
        g.setNomGroupe(rs.getString("nom_groupe"));
        g.setAnneeScolaire(rs.getString("annee_scolaire"));
        g.setSpecialite(rs.getString("specialite"));
        c.setGroupe(g);
        
        return c;
    }
}
