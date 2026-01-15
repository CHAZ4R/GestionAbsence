package tn.edu.faculte.entites;

import java.time.LocalDate;

public class Absence {
    private int absenceId;
    private int eleveId;
    private int coursId;
    private LocalDate dateAbsence;
    private String creneau;
    private boolean justifiee;
    private String remarque;
    
    private Eleve eleve;
    private Cours cours;
    
    public Absence() {
        this.justifiee = false;
    }
    
    public int getAbsenceId() { return absenceId; }
    public void setAbsenceId(int absenceId) { this.absenceId = absenceId; }
    
    public int getEleveId() { return eleveId; }
    public void setEleveId(int eleveId) { this.eleveId = eleveId; }
    
    public int getCoursId() { return coursId; }
    public void setCoursId(int coursId) { this.coursId = coursId; }
    
    public LocalDate getDateAbsence() { return dateAbsence; }
    public void setDateAbsence(LocalDate dateAbsence) { this.dateAbsence = dateAbsence; }
    
    public String getCreneau() { return creneau; }
    public void setCreneau(String creneau) { this.creneau = creneau; }
    
    public boolean isJustifiee() { return justifiee; }
    public void setJustifiee(boolean justifiee) { this.justifiee = justifiee; }
    
    public String getRemarque() { return remarque; }
    public void setRemarque(String remarque) { this.remarque = remarque; }
    
    public Eleve getEleve() { return eleve; }
    public void setEleve(Eleve eleve) { this.eleve = eleve; }
    
    public Cours getCours() { return cours; }
    public void setCours(Cours cours) { this.cours = cours; }
}
