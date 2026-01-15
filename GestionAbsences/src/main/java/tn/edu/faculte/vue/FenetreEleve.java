package tn.edu.faculte.vue;

import tn.edu.faculte.dao.AbsenceDAO;
import tn.edu.faculte.entites.Absence;
import tn.edu.faculte.entites.Eleve;
import tn.edu.faculte.service.Authentification;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FenetreEleve extends JFrame {
    
    private Authentification auth;
    private Eleve eleveActuel;
    
    private JTable tableAbsences;
    private DefaultTableModel modeleTable;
    private JLabel labelInfo;
    
    public FenetreEleve(Authentification auth) {
        this.auth = auth;
        this.eleveActuel = (Eleve) auth.getUtilisateurConnecte();
        creerInterface();
        chargerAbsences();
    }
    
    private void creerInterface() {
        setTitle("Espace Etudiant - " + eleveActuel.getNomComplet());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        
        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(245, 245, 250));
        
        JPanel panneauHaut = new JPanel(new BorderLayout());
        panneauHaut.setOpaque(false);
        
        JLabel labelBienvenue = new JLabel("Bienvenue, " + eleveActuel.getPrenomEleve());
        labelBienvenue.setFont(new Font("Arial", Font.BOLD, 18));
        panneauHaut.add(labelBienvenue, BorderLayout.WEST);
        
        JButton boutonDeconnexion = new JButton("Deconnexion");
        boutonDeconnexion.addActionListener(e -> deconnecter());
        panneauHaut.add(boutonDeconnexion, BorderLayout.EAST);
        
        panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
        
        String[] colonnes = {"Date", "Module", "Creneau", "Justifiee", "Remarque"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tableAbsences = new JTable(modeleTable);
        tableAbsences.setRowHeight(25);
        tableAbsences.getTableHeader().setReorderingAllowed(false);
        
        JScrollPane scrollPane = new JScrollPane(tableAbsences);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Mes Absences"));
        panneauPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        JPanel panneauBas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panneauBas.setOpaque(false);
        
        labelInfo = new JLabel();
        labelInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        panneauBas.add(labelInfo);
        
        JButton boutonActualiser = new JButton("Actualiser");
        boutonActualiser.addActionListener(e -> chargerAbsences());
        panneauBas.add(boutonActualiser);
        
        panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);
        
        add(panneauPrincipal);
    }
    
    private void chargerAbsences() {
        modeleTable.setRowCount(0);
        
        try {
            AbsenceDAO absDao = new AbsenceDAO();
            List<Absence> mesAbsences = absDao.recupererParEleve(eleveActuel.getEleveId());
            
            for (Absence a : mesAbsences) {
                String module = a.getCours() != null && a.getCours().getModule() != null 
                    ? a.getCours().getModule().getIntitule() : "-";
                
                Object[] ligne = {
                    a.getDateAbsence().toString(),
                    module,
                    a.getCreneau() != null ? a.getCreneau() : "-",
                    a.isJustifiee() ? "Oui" : "Non",
                    a.getRemarque() != null ? a.getRemarque() : ""
                };
                modeleTable.addRow(ligne);
            }
            
            int total = mesAbsences.size();
            long justifiees = mesAbsences.stream().filter(Absence::isJustifiee).count();
            labelInfo.setText("Total: " + total + " absence(s) dont " + justifiees + " justifiee(s)");
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur de chargement", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deconnecter() {
        auth.seDeconnecter();
        this.dispose();
        new FenetreConnexion().setVisible(true);
    }
}
