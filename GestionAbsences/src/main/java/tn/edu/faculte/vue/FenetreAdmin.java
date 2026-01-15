package tn.edu.faculte.vue;

import tn.edu.faculte.dao.AbsenceDAO;
import tn.edu.faculte.entites.Absence;
import tn.edu.faculte.entites.Administrateur;
import tn.edu.faculte.service.Authentification;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FenetreAdmin extends JFrame {
    
    private Authentification auth;
    private Administrateur adminActuel;
    
    private JTable tableAbsences;
    private DefaultTableModel modeleTable;
    private JTextField champRecherche;
    
    public FenetreAdmin(Authentification auth) {
        this.auth = auth;
        this.adminActuel = (Administrateur) auth.getUtilisateurConnecte();
        construireInterface();
        actualiserDonnees();
    }
    
    private void construireInterface() {
        setTitle("Administration - " + adminActuel.getNomComplet());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
        
        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(248, 248, 255));
        
        JPanel panneauEntete = new JPanel(new BorderLayout());
        panneauEntete.setOpaque(false);
        
        JLabel labelTitre = new JLabel("Gestion des Absences");
        labelTitre.setFont(new Font("Arial", Font.BOLD, 20));
        panneauEntete.add(labelTitre, BorderLayout.WEST);
        
        JPanel panneauActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panneauActions.setOpaque(false);
        
        champRecherche = new JTextField(15);
        champRecherche.setToolTipText("Rechercher par nom...");
        panneauActions.add(champRecherche);
        
        JButton btnRechercher = new JButton("Rechercher");
        btnRechercher.addActionListener(e -> filtrer());
        panneauActions.add(btnRechercher);
        
        JButton btnDeconnexion = new JButton("Deconnexion");
        btnDeconnexion.addActionListener(e -> terminerSession());
        panneauActions.add(btnDeconnexion);
        
        panneauEntete.add(panneauActions, BorderLayout.EAST);
        panneauPrincipal.add(panneauEntete, BorderLayout.NORTH);
        
        String[] colonnes = {"ID", "Etudiant", "CNE", "Module", "Groupe", "Date", "Creneau", "Justifiee", "Remarque"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        
        tableAbsences = new JTable(modeleTable);
        tableAbsences.setRowHeight(24);
        tableAbsences.setAutoCreateRowSorter(true);
        
        JScrollPane scrollPane = new JScrollPane(tableAbsences);
        panneauPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        JPanel panneauBas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panneauBas.setOpaque(false);
        
        JButton btnJustifier = new JButton("Justifier");
        btnJustifier.addActionListener(e -> justifierAbsence());
        panneauBas.add(btnJustifier);
        
        JButton btnSupprimer = new JButton("Supprimer");
        btnSupprimer.addActionListener(e -> supprimerAbsence());
        panneauBas.add(btnSupprimer);
        
        JButton btnActualiser = new JButton("Tout afficher");
        btnActualiser.addActionListener(e -> actualiserDonnees());
        panneauBas.add(btnActualiser);
        
        panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);
        
        add(panneauPrincipal);
    }
    
    private void actualiserDonnees() {
        modeleTable.setRowCount(0);
        
        try {
            AbsenceDAO absDao = new AbsenceDAO();
            List<Absence> toutesAbsences = absDao.recupererTout();
            
            for (Absence a : toutesAbsences) {
                String nomEleve = a.getEleve() != null ? a.getEleve().getNomComplet() : "-";
                String cne = a.getEleve() != null ? a.getEleve().getCne() : "-";
                String module = a.getCours() != null && a.getCours().getModule() != null 
                    ? a.getCours().getModule().getIntitule() : "-";
                String groupe = a.getCours() != null && a.getCours().getGroupe() != null 
                    ? a.getCours().getGroupe().getNomGroupe() : "-";
                
                Object[] ligne = {
                    a.getAbsenceId(),
                    nomEleve,
                    cne,
                    module,
                    groupe,
                    a.getDateAbsence().toString(),
                    a.getCreneau() != null ? a.getCreneau() : "-",
                    a.isJustifiee() ? "Oui" : "Non",
                    a.getRemarque() != null ? a.getRemarque() : ""
                };
                modeleTable.addRow(ligne);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void filtrer() {
        String recherche = champRecherche.getText().trim().toLowerCase();
        if (recherche.isEmpty()) {
            actualiserDonnees();
            return;
        }
        
        for (int i = modeleTable.getRowCount() - 1; i >= 0; i--) {
            String nom = modeleTable.getValueAt(i, 1).toString().toLowerCase();
            String cne = modeleTable.getValueAt(i, 2).toString().toLowerCase();
            if (!nom.contains(recherche) && !cne.contains(recherche)) {
                modeleTable.removeRow(i);
            }
        }
    }
    
    private void justifierAbsence() {
        int ligne = tableAbsences.getSelectedRow();
        if (ligne < 0) {
            JOptionPane.showMessageDialog(this, "Selectionnez une absence");
            return;
        }
        
        int absId = (int) modeleTable.getValueAt(ligne, 0);
        
        String remarque = JOptionPane.showInputDialog(this, "Motif de justification:");
        if (remarque == null) return;
        
        try {
            AbsenceDAO absDao = new AbsenceDAO();
            Absence abs = new Absence();
            abs.setAbsenceId(absId);
            abs.setJustifiee(true);
            abs.setRemarque(remarque);
            
            if (absDao.modifier(abs)) {
                JOptionPane.showMessageDialog(this, "Absence justifiee");
                actualiserDonnees();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void supprimerAbsence() {
        int ligne = tableAbsences.getSelectedRow();
        if (ligne < 0) {
            JOptionPane.showMessageDialog(this, "Selectionnez une absence");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Supprimer cette absence?", "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int absId = (int) modeleTable.getValueAt(ligne, 0);
                AbsenceDAO absDao = new AbsenceDAO();
                
                if (absDao.supprimer(absId)) {
                    modeleTable.removeRow(ligne);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private void terminerSession() {
        auth.seDeconnecter();
        dispose();
        new FenetreConnexion().setVisible(true);
    }
}
