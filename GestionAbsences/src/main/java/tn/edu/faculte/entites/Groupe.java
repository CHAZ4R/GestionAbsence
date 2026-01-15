package tn.edu.faculte.entites;

public class Groupe {
    private int groupeId;
    private String nomGroupe;
    private String anneeScolaire;
    private String specialite;
    
    public Groupe() {}
    
    public Groupe(int groupeId, String nomGroupe, String anneeScolaire, String specialite) {
        this.groupeId = groupeId;
        this.nomGroupe = nomGroupe;
        this.anneeScolaire = anneeScolaire;
        this.specialite = specialite;
    }
    
    public int getGroupeId() { return groupeId; }
    public void setGroupeId(int groupeId) { this.groupeId = groupeId; }
    
    public String getNomGroupe() { return nomGroupe; }
    public void setNomGroupe(String nomGroupe) { this.nomGroupe = nomGroupe; }
    
    public String getAnneeScolaire() { return anneeScolaire; }
    public void setAnneeScolaire(String anneeScolaire) { this.anneeScolaire = anneeScolaire; }
    
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    
    @Override
    public String toString() {
        return nomGroupe + " - " + specialite;
    }
}
