package tn.edu.faculte.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionDB {
    
    private static ConnexionDB instance;
    private Connection connexion;
    private String url;
    private String utilisateur;
    private String motDePasse;
    
    private ConnexionDB() {
        chargerConfiguration();
    }
    
    public static synchronized ConnexionDB getInstance() {
        if (instance == null) {
            instance = new ConnexionDB();
        }
        return instance;
    }
    
    private void chargerConfiguration() {
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("database.properties")) {
            
            Properties props = new Properties();
            if (input != null) {
                props.load(input);
                String host = props.getProperty("db.host", "localhost");
                String port = props.getProperty("db.port", "3306");
                String dbName = props.getProperty("db.name", "suivi_absences_db");
                
                this.url = "jdbc:mysql://" + host + ":" + port + "/" + dbName + "?useSSL=false&serverTimezone=UTC";
                this.utilisateur = props.getProperty("db.user", "root");
                this.motDePasse = props.getProperty("db.pass", "");
            }
        } catch (Exception e) {
            System.err.println("Impossible de charger la config: " + e.getMessage());
            this.url = "jdbc:mysql://localhost:3306/suivi_absences_db?useSSL=false&serverTimezone=UTC";
            this.utilisateur = "root";
            this.motDePasse = "";
        }
    }
    
    public Connection getConnexion() throws SQLException {
        if (connexion == null || connexion.isClosed()) {
            connexion = DriverManager.getConnection(url, utilisateur, motDePasse);
        }
        return connexion;
    }
    
    public void fermer() {
        try {
            if (connexion != null && !connexion.isClosed()) {
                connexion.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean testerConnexion() {
        try {
            Connection c = getConnexion();
            return c != null && !c.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
