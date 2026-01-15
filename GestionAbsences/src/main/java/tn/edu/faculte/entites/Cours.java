package tn.edu.faculte.entites;

public class Cours {
    private int coursId;
    private int profId;
    private int moduleId;
    private int groupeId;
    
    private Professeur professeur;
    private Module module;
    private Groupe groupe;
    
    public Cours() {}
    
    public int getCoursId() { return coursId; }
    public void setCoursId(int coursId) { this.coursId = coursId; }
    
    public int getProfId() { return profId; }
    public void setProfId(int profId) { this.profId = profId; }
    
    public int getModuleId() { return moduleId; }
    public void setModuleId(int moduleId) { this.moduleId = moduleId; }
    
    public int getGroupeId() { return groupeId; }
    public void setGroupeId(int groupeId) { this.groupeId = groupeId; }
    
    public Professeur getProfesseur() { return professeur; }
    public void setProfesseur(Professeur professeur) { this.professeur = professeur; }
    
    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }
    
    public Groupe getGroupe() { return groupe; }
    public void setGroupe(Groupe groupe) { this.groupe = groupe; }
    
    @Override
    public String toString() {
        String m = module != null ? module.getIntitule() : "";
        String g = groupe != null ? groupe.getNomGroupe() : "";
        return m + " - " + g;
    }
}
