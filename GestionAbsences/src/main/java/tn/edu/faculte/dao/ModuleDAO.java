package tn.edu.faculte.dao;

import tn.edu.faculte.entites.Module;
import tn.edu.faculte.util.ConnexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleDAO {
    
    private Connection conn;
    
    public ModuleDAO() throws SQLException {
        this.conn = ConnexionDB.getInstance().getConnexion();
    }
    
    public List<Module> recupererTous() {
        List<Module> liste = new ArrayList<>();
        String sql = "SELECT * FROM modules ORDER BY intitule";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                liste.add(extraireModule(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    public Module recupererParId(int id) {
        String sql = "SELECT * FROM modules WHERE module_id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return extraireModule(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Module extraireModule(ResultSet rs) throws SQLException {
        Module m = new Module();
        m.setModuleId(rs.getInt("module_id"));
        m.setIntitule(rs.getString("intitule"));
        m.setCoefficient(rs.getInt("coefficient"));
        return m;
    }
}
