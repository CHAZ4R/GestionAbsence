package tn.edu.faculte.entites;

public class Professeur {
    private int profId;
    private String cin;
    private String nomProf;
    private String prenomProf;
    private String telephone;
    private String username;
    private String password;
    
    public Professeur() {}
    
    public int getProfId() { return profId; }
    public void setProfId(int profId) { this.profId = profId; }
    
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
    
    public String getNomProf() { return nomProf; }
    public void setNomProf(String nomProf) { this.nomProf = nomProf; }
    
    public String getPrenomProf() { return prenomProf; }
    public void setPrenomProf(String prenomProf) { this.prenomProf = prenomProf; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNomComplet() {
        return prenomProf + " " + nomProf;
    }
}
