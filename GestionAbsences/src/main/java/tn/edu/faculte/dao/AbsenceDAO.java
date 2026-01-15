package tn.edu.faculte.dao;

import tn.edu.faculte.entites.*;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AbsenceDAO {
    
    private Connection conn;
    
    public AbsenceDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public boolean enregistrer(Absence abs) {
        String sql = "INSERT INTO absences (eleve_id, cours_id, date_absence, creneau, justifiee, remarque) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, abs.getEleveId());
            ps.setInt(2, abs.getCoursId());
            ps.setDate(3, Date.valueOf(abs.getDateAbsence()));
            ps.setString(4, abs.getCreneau());
            ps.setBoolean(5, abs.isJustifiee());
            ps.setString(6, abs.getRemarque());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Absence abs) {
        String sql = "UPDATE absences SET justifiee = ?, remarque = ? WHERE absence_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, abs.isJustifiee());
            ps.setString(2, abs.getRemarque());
            ps.setInt(3, abs.getAbsenceId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int absenceId) {
        String sql = "DELETE FROM absences WHERE absence_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, absenceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Absence> recupererParEleve(int eleveId) {
        List<Absence> liste = new ArrayList<>();
        String sql = "SELECT a.*, m.intitule, g.nom_groupe " +
                     "FROM absences a " +
                     "JOIN cours c ON a.cours_id = c.cours_id " +
                     "JOIN modules m ON c.module_id = m.module_id " +
                     "JOIN groupes g ON c.groupe_id = g.groupe_id " +
                     "WHERE a.eleve_id = ? " +
                     "ORDER BY a.date_absence DESC";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eleveId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                liste.add(construireAbsence(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public List<Absence> recupererParCours(int coursId) {
        List<Absence> liste = new ArrayList<>();
        String sql = "SELECT a.*, e.nom_eleve, e.prenom_eleve, e.cne, m.intitule, g.nom_groupe " +
                     "FROM absences a " +
                     "JOIN eleves e ON a.eleve_id = e.eleve_id " +
                     "JOIN cours c ON a.cours_id = c.cours_id " +
                     "JOIN modules m ON c.module_id = m.module_id " +
                     "JOIN groupes g ON c.groupe_id = g.groupe_id " +
                     "WHERE a.cours_id = ? " +
                     "ORDER BY a.date_absence DESC";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, coursId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Absence a = construireAbsence(rs);
                
                Eleve el = new Eleve();
                el.setEleveId(rs.getInt("eleve_id"));
                el.setNomEleve(rs.getString("nom_eleve"));
                el.setPrenomEleve(rs.getString("prenom_eleve"));
                el.setCne(rs.getString("cne"));
                a.setEleve(el);
                
                liste.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public List<Absence> recupererTout() {
        List<Absence> liste = new ArrayList<>();
        String sql = "SELECT a.*, e.nom_eleve, e.prenom_eleve, e.cne, " +
                     "m.intitule, g.nom_groupe, p.nom_prof, p.prenom_prof " +
                     "FROM absences a " +
                     "JOIN eleves e ON a.eleve_id = e.eleve_id " +
                     "JOIN cours c ON a.cours_id = c.cours_id " +
                     "JOIN modules m ON c.module_id = m.module_id " +
                     "JOIN groupes g ON c.groupe_id = g.groupe_id " +
                     "JOIN professeurs p ON c.prof_id = p.prof_id " +
                     "ORDER BY a.date_absence DESC";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Absence a = construireAbsence(rs);
                
                Eleve el = new Eleve();
                el.setEleveId(rs.getInt("eleve_id"));
                el.setNomEleve(rs.getString("nom_eleve"));
                el.setPrenomEleve(rs.getString("prenom_eleve"));
                el.setCne(rs.getString("cne"));
                a.setEleve(el);
                
                liste.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public int compterAbsencesEleve(int eleveId) {
        String sql = "SELECT COUNT(*) FROM absences WHERE eleve_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eleveId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    private Absence construireAbsence(ResultSet rs) throws SQLException {
        Absence a = new Absence();
        a.setAbsenceId(rs.getInt("absence_id"));
        a.setEleveId(rs.getInt("eleve_id"));
        a.setCoursId(rs.getInt("cours_id"));
        a.setDateAbsence(rs.getDate("date_absence").toLocalDate());
        a.setCreneau(rs.getString("creneau"));
        a.setJustifiee(rs.getBoolean("justifiee"));
        a.setRemarque(rs.getString("remarque"));
        
        try {
            tn.edu.faculte.entites.Module m = new tn.edu.faculte.entites.Module();
            m.setIntitule(rs.getString("intitule"));
            
            Groupe g = new Groupe();
            g.setNomGroupe(rs.getString("nom_groupe"));
            
            Cours c = new Cours();
            c.setCoursId(rs.getInt("cours_id"));
            c.setModule(m);
            c.setGroupe(g);
            a.setCours(c);
        } catch (SQLException ignored) {}
        
        return a;
    }
}
