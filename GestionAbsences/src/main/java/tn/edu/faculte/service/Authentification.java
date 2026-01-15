package tn.edu.faculte.service;

import tn.edu.faculte.dao.*;
import tn.edu.faculte.entites.*;

public class Authentification {
    
    public static final int TYPE_ELEVE = 1;
    public static final int TYPE_PROFESSEUR = 2;
    public static final int TYPE_ADMIN = 3;
    
    private Object utilisateurConnecte;
    private int typeUtilisateur;
    
    public Authentification() {}
    
    public boolean seConnecter(String username, String password, int type) {
        try {
            switch (type) {
                case TYPE_ELEVE:
                    EleveDAO eleveDao = new EleveDAO();
                    Eleve eleve = eleveDao.authentifier(username, password);
                    if (eleve != null) {
                        utilisateurConnecte = eleve;
                        typeUtilisateur = TYPE_ELEVE;
                        return true;
                    }
                    break;
                    
                case TYPE_PROFESSEUR:
                    ProfesseurDAO profDao = new ProfesseurDAO();
                    Professeur prof = profDao.authentifier(username, password);
                    if (prof != null) {
                        utilisateurConnecte = prof;
                        typeUtilisateur = TYPE_PROFESSEUR;
                        return true;
                    }
                    break;
                    
                case TYPE_ADMIN:
                    AdministrateurDAO adminDao = new AdministrateurDAO();
                    Administrateur admin = adminDao.authentifier(username, password);
                    if (admin != null) {
                        utilisateurConnecte = admin;
                        typeUtilisateur = TYPE_ADMIN;
                        return true;
                    }
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public void seDeconnecter() {
        utilisateurConnecte = null;
        typeUtilisateur = 0;
    }
    
    public Object getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
    
    public int getTypeUtilisateur() {
        return typeUtilisateur;
    }
    
    public String getNomUtilisateur() {
        if (utilisateurConnecte == null) return "";
        
        if (utilisateurConnecte instanceof Eleve) {
            return ((Eleve) utilisateurConnecte).getNomComplet();
        } else if (utilisateurConnecte instanceof Professeur) {
            return ((Professeur) utilisateurConnecte).getNomComplet();
        } else if (utilisateurConnecte instanceof Administrateur) {
            return ((Administrateur) utilisateurConnecte).getNomComplet();
        }
        return "";
    }
}
