package tn.edu.faculte.entites;

public class Module {
    private int moduleId;
    private String intitule;
    private int coefficient;
    
    public Module() {}
    
    public Module(int moduleId, String intitule, int coefficient) {
        this.moduleId = moduleId;
        this.intitule = intitule;
        this.coefficient = coefficient;
    }
    
    public int getModuleId() { return moduleId; }
    public void setModuleId(int moduleId) { this.moduleId = moduleId; }
    
    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }
    
    public int getCoefficient() { return coefficient; }
    public void setCoefficient(int coefficient) { this.coefficient = coefficient; }
    
    @Override
    public String toString() {
        return intitule;
    }
}
