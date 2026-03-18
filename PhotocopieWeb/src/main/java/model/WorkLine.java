package model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * Ligne de travail - représente une tâche spécifique
 */
public class WorkLine implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String workId;
    private TypeTravail typeTravail;
    private int quantite;
    private double tarifUnitaire;
    private Priority priorite;
    private WorkState etat;
    private String description;
    private double montantTotal;

    public WorkLine() {
        this.id = UUID.randomUUID().toString();
        this.etat = WorkState.PENDING;
        this.priorite = Priority.STANDARD;
    }

    public WorkLine(TypeTravail typeTravail, int quantite, double tarifUnitaire, 
                    Priority priorite, String description) {
        this();
        this.typeTravail = typeTravail;
        this.quantite = quantite;
        this.tarifUnitaire = tarifUnitaire;
        this.priorite = priorite;
        this.description = description;
        calculerMontantTotal();
    }

    public void calculerMontantTotal() {
        this.montantTotal = quantite * tarifUnitaire * priorite.getCoefficient();
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getWorkId() { return workId; }
    public void setWorkId(String workId) { this.workId = workId; }
    
    public TypeTravail getTypeTravail() { return typeTravail; }
    public void setTypeTravail(TypeTravail typeTravail) { this.typeTravail = typeTravail; }
    
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { 
        this.quantite = quantite; 
        calculerMontantTotal();
    }
    
    public double getTarifUnitaire() { return tarifUnitaire; }
    public void setTarifUnitaire(double tarifUnitaire) { 
        this.tarifUnitaire = tarifUnitaire; 
        calculerMontantTotal();
    }
    
    public Priority getPriorite() { return priorite; }
    public void setPriorite(Priority priorite) { 
        this.priorite = priorite; 
        calculerMontantTotal();
    }
    
    public WorkState getEtat() { return etat; }
    public void setEtat(WorkState etat) { this.etat = etat; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorkLine workLine = (WorkLine) o;
        return Objects.equals(id, workLine.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}