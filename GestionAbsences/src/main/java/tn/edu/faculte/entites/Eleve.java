package tn.edu.faculte.entites;

import java.time.LocalDate;

public class Eleve {
    private int eleveId;
    private String cne;
    private String nomEleve;
    private String prenomEleve;
    private LocalDate dateNaissance;
    private int groupeId;
    private String username;
    private String password;
    
    private Groupe groupe;
    
    public Eleve() {}
    
    public int getEleveId() { return eleveId; }
    public void setEleveId(int eleveId) { this.eleveId = eleveId; }
    
    public String getCne() { return cne; }
    public void setCne(String cne) { this.cne = cne; }
    
    public String getNomEleve() { return nomEleve; }
    public void setNomEleve(String nomEleve) { this.nomEleve = nomEleve; }
    
    public String getPrenomEleve() { return prenomEleve; }
    public void setPrenomEleve(String prenomEleve) { this.prenomEleve = prenomEleve; }
    
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    
    public int getGroupeId() { return groupeId; }
    public void setGroupeId(int groupeId) { this.groupeId = groupeId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Groupe getGroupe() { return groupe; }
    public void setGroupe(Groupe groupe) { this.groupe = groupe; }
    
    public String getNomComplet() {
        return prenomEleve + " " + nomEleve;
    }
}
