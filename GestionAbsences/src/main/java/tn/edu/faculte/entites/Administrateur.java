package tn.edu.faculte.entites;

public class Administrateur {
    private int adminId;
    private String nomAdmin;
    private String prenomAdmin;
    private String username;
    private String password;
    
    public Administrateur() {}
    
    public int getAdminId() { return adminId; }
    public void setAdminId(int adminId) { this.adminId = adminId; }
    
    public String getNomAdmin() { return nomAdmin; }
    public void setNomAdmin(String nomAdmin) { this.nomAdmin = nomAdmin; }
    
    public String getPrenomAdmin() { return prenomAdmin; }
    public void setPrenomAdmin(String prenomAdmin) { this.prenomAdmin = prenomAdmin; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNomComplet() {
        return prenomAdmin + " " + nomAdmin;
    }
}
