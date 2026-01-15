package tn.edu.faculte.vue;

import tn.edu.faculte.service.Authentification;

import javax.swing.*;
import java.awt.*;

public class FenetreConnexion extends JFrame {
    
    private JTextField champLogin;
    private JPasswordField champMotDePasse;
    private JComboBox<String> listeTypes;
    private JButton boutonConnexion;
    
    private Authentification auth;
    
    public FenetreConnexion() {
        auth = new Authentification();
        initialiserInterface();
    }
    
    private void initialiserInterface() {
        setTitle("Connexion - Suivi des Absences");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panneau = new JPanel();
        panneau.setLayout(new GridBagLayout());
        panneau.setBackground(new Color(240, 248, 255));
        panneau.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titre = new JLabel("Systeme de Suivi des Absences", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 16));
        titre.setForeground(new Color(25, 25, 112));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panneau.add(titre, gbc);
        
        gbc.gridwidth = 1;
        
        gbc.gridx = 0; gbc.gridy = 1;
        panneau.add(new JLabel("Identifiant:"), gbc);
        
        champLogin = new JTextField(15);
        gbc.gridx = 1;
        panneau.add(champLogin, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panneau.add(new JLabel("Mot de passe:"), gbc);
        
        champMotDePasse = new JPasswordField(15);
        gbc.gridx = 1;
        panneau.add(champMotDePasse, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panneau.add(new JLabel("Profil:"), gbc);
        
        String[] types = {"Etudiant", "Professeur", "Administrateur"};
        listeTypes = new JComboBox<>(types);
        gbc.gridx = 1;
        panneau.add(listeTypes, gbc);
        
        boutonConnexion = new JButton("Se connecter");
        boutonConnexion.setBackground(new Color(70, 130, 180));
        boutonConnexion.setForeground(Color.WHITE);
        boutonConnexion.setFocusPainted(false);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panneau.add(boutonConnexion, gbc);
        
        boutonConnexion.addActionListener(e -> traiterConnexion());
        
        champMotDePasse.addActionListener(e -> traiterConnexion());
        
        add(panneau);
    }
    
    private void traiterConnexion() {
        String login = champLogin.getText().trim();
        String mdp = new String(champMotDePasse.getPassword());
        int indexType = listeTypes.getSelectedIndex() + 1;
        
        if (login.isEmpty() || mdp.isEmpty()) {
            afficherErreur("Veuillez remplir tous les champs");
            return;
        }
        
        if (auth.seConnecter(login, mdp, indexType)) {
            ouvrirMenuPrincipal(indexType);
        } else {
            afficherErreur("Identifiants incorrects");
            champMotDePasse.setText("");
        }
    }
    
    private void ouvrirMenuPrincipal(int type) {
        this.setVisible(false);
        
        switch (type) {
            case Authentification.TYPE_ELEVE:
                new FenetreEleve(auth).setVisible(true);
                break;
            case Authentification.TYPE_PROFESSEUR:
                new FenetreProfesseur(auth).setVisible(true);
                break;
            case Authentification.TYPE_ADMIN:
                new FenetreAdmin(auth).setVisible(true);
                break;
        }
        this.dispose();
    }
    
    private void afficherErreur(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
