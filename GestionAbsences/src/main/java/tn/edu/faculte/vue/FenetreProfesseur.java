package tn.edu.faculte.vue;

import tn.edu.faculte.dao.*;
import tn.edu.faculte.entites.*;
import tn.edu.faculte.service.Authentification;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class FenetreProfesseur extends JFrame {
    
    private Authentification auth;
    private Professeur profActuel;
    
    private JComboBox<Cours> listeCours;
    private JTable tableEleves;
    private DefaultTableModel modeleEleves;
    private JTable tableAbsences;
    private DefaultTableModel modeleAbsences;
    
    public FenetreProfesseur(Authentification auth) {
        this.auth = auth;
        this.profActuel = (Professeur) auth.getUtilisateurConnecte();
        construireInterface();
        chargerCours();
    }
    
    private void construireInterface() {
        setTitle("Espace Professeur - " + profActuel.getNomComplet());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel panneauHaut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panneauHaut.add(new JLabel("Selectionner un cours:"));
        
        listeCours = new JComboBox<>();
        listeCours.setPreferredSize(new Dimension(300, 25));
        listeCours.addActionListener(e -> selectionnerCours());
        panneauHaut.add(listeCours);
        
        JButton btnDeconnexion = new JButton("Quitter");
        btnDeconnexion.addActionListener(e -> fermerSession());
        panneauHaut.add(Box.createHorizontalStrut(20));
        panneauHaut.add(btnDeconnexion);
        
        panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(400);
        
        JPanel panneauGauche = creerPanneauEleves();
        JPanel panneauDroit = creerPanneauAbsences();
        
        splitPane.setLeftComponent(panneauGauche);
        splitPane.setRightComponent(panneauDroit);
        
        panneauPrincipal.add(splitPane, BorderLayout.CENTER);
        
        add(panneauPrincipal);
    }
    
    private JPanel creerPanneauEleves() {
        JPanel panneau = new JPanel(new BorderLayout(5, 5));
        panneau.setBorder(BorderFactory.createTitledBorder("Liste des Etudiants"));
        
        String[] cols = {"ID", "CNE", "Nom", "Prenom"};
        modeleEleves = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableEleves = new JTable(modeleEleves);
        tableEleves.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
        panneau.add(new JScrollPane(tableEleves), BorderLayout.CENTER);
        
        JPanel panneauBoutons = new JPanel(new FlowLayout());
        
        JButton btnMarquer = new JButton("Marquer Absent");
        btnMarquer.addActionListener(e -> marquerAbsence());
        panneauBoutons.add(btnMarquer);
        
        panneau.add(panneauBoutons, BorderLayout.SOUTH);
        
        return panneau;
    }
    
    private JPanel creerPanneauAbsences() {
        JPanel panneau = new JPanel(new BorderLayout(5, 5));
        panneau.setBorder(BorderFactory.createTitledBorder("Absences enregistrees"));
        
        String[] cols = {"ID", "Etudiant", "Date", "Creneau", "Justifiee"};
        modeleAbsences = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableAbsences = new JTable(modeleAbsences);
        
        panneau.add(new JScrollPane(tableAbsences), BorderLayout.CENTER);
        
        JPanel panneauBoutons = new JPanel(new FlowLayout());
        
        JButton btnSupprimer = new JButton("Supprimer");
        btnSupprimer.addActionListener(e -> supprimerAbsence());
        panneauBoutons.add(btnSupprimer);
        
        JButton btnActualiser = new JButton("Rafraichir");
        btnActualiser.addActionListener(e -> chargerAbsencesCours());
        panneauBoutons.add(btnActualiser);
        
        panneau.add(panneauBoutons, BorderLayout.SOUTH);
        
        return panneau;
    }
    
    private void chargerCours() {
        try {
            CoursDAO coursDao = new CoursDAO();
            List<Cours> mesCours = coursDao.recupererParProfesseur(profActuel.getProfId());
            
            listeCours.removeAllItems();
            for (Cours c : mesCours) {
                listeCours.addItem(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void selectionnerCours() {
        Cours coursChoisi = (Cours) listeCours.getSelectedItem();
        if (coursChoisi == null) return;
        
        chargerElevesDuGroupe(coursChoisi.getGroupeId());
        chargerAbsencesCours();
    }
    
    private void chargerElevesDuGroupe(int groupeId) {
        modeleEleves.setRowCount(0);
        
        try {
            EleveDAO eleveDao = new EleveDAO();
            List<Eleve> eleves = eleveDao.recupererParGroupe(groupeId);
            
            for (Eleve e : eleves) {
                Object[] ligne = {e.getEleveId(), e.getCne(), e.getNomEleve(), e.getPrenomEleve()};
                modeleEleves.addRow(ligne);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void chargerAbsencesCours() {
        modeleAbsences.setRowCount(0);
        Cours c = (Cours) listeCours.getSelectedItem();
        if (c == null) return;
        
        try {
            AbsenceDAO absDao = new AbsenceDAO();
            List<Absence> absences = absDao.recupererParCours(c.getCoursId());
            
            for (Absence a : absences) {
                String nomEleve = a.getEleve() != null ? a.getEleve().getNomComplet() : "-";
                Object[] ligne = {
                    a.getAbsenceId(),
                    nomEleve,
                    a.getDateAbsence().toString(),
                    a.getCreneau() != null ? a.getCreneau() : "-",
                    a.isJustifiee() ? "Oui" : "Non"
                };
                modeleAbsences.addRow(ligne);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void marquerAbsence() {
        int[] lignesSelectionnees = tableEleves.getSelectedRows();
        if (lignesSelectionnees.length == 0) {
            JOptionPane.showMessageDialog(this, "Selectionnez au moins un etudiant");
            return;
        }
        
        Cours coursActuel = (Cours) listeCours.getSelectedItem();
        if (coursActuel == null) return;
        
        String[] creneaux = {"08h00-10h00", "10h00-12h00", "14h00-16h00", "16h00-18h00"};
        String creneau = (String) JOptionPane.showInputDialog(
            this, "Creneau horaire:", "Marquer Absence",
            JOptionPane.QUESTION_MESSAGE, null, creneaux, creneaux[0]
        );
        
        if (creneau == null) return;
        
        try {
            AbsenceDAO absDao = new AbsenceDAO();
            int compteur = 0;
            
            for (int ligne : lignesSelectionnees) {
                int eleveId = (int) modeleEleves.getValueAt(ligne, 0);
                
                Absence abs = new Absence();
                abs.setEleveId(eleveId);
                abs.setCoursId(coursActuel.getCoursId());
                abs.setDateAbsence(LocalDate.now());
                abs.setCreneau(creneau);
                abs.setJustifiee(false);
                
                if (absDao.enregistrer(abs)) compteur++;
            }
            
            JOptionPane.showMessageDialog(this, compteur + " absence(s) enregistree(s)");
            chargerAbsencesCours();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void supprimerAbsence() {
        int ligne = tableAbsences.getSelectedRow();
        if (ligne < 0) {
            JOptionPane.showMessageDialog(this, "Selectionnez une absence");
            return;
        }
        
        int id = (int) modeleAbsences.getValueAt(ligne, 0);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Confirmer la suppression?", "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                AbsenceDAO absDao = new AbsenceDAO();
                if (absDao.supprimer(id)) {
                    chargerAbsencesCours();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private void fermerSession() {
        auth.seDeconnecter();
        dispose();
        new FenetreConnexion().setVisible(true);
    }
}
