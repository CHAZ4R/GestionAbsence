package tn.edu.faculte;

import tn.edu.faculte.util.ConnexionDB;
import tn.edu.faculte.vue.FenetreConnexion;

import javax.swing.*;

public class Application {
    
    public static void main(String[] args) {
        
        System.out.println("================================");
        System.out.println("  Suivi des Absences - Faculte ");
        System.out.println("================================");
        
        ConnexionDB db = ConnexionDB.getInstance();
        
        if (db.testerConnexion()) {
            System.out.println("[OK] Connexion a la base reussie");
            
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            
            SwingUtilities.invokeLater(() -> {
                FenetreConnexion fenetre = new FenetreConnexion();
                fenetre.setVisible(true);
            });
            
        } else {
            System.err.println("[ERREUR] Impossible de se connecter a MySQL");
            System.err.println("Verifiez que:");
            System.err.println("  - MySQL est demarre");
            System.err.println("  - La base 'suivi_absences_db' existe");
            System.err.println("  - Le fichier database.properties est correct");
            
            JOptionPane.showMessageDialog(null, 
                "Connexion a la base de donnees impossible.\nVerifiez MySQL et la configuration.", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}
