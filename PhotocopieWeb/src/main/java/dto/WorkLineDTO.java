package dto;

import model.Priority;
import model.TypeTravail;
import model.WorkState;
import java.io.Serializable;

/**
 * DTO pour transfert ligne de travail via RMI
 */
public class WorkLineDTO implements Serializable {
    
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

    public WorkLineDTO() {}

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getWorkId() { return workId; }
    public void setWorkId(String workId) { this.workId = workId; }
    
    public TypeTravail getTypeTravail() { return typeTravail; }
    public void setTypeTravail(TypeTravail typeTravail) { this.typeTravail = typeTravail; }
    
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    
    public double getTarifUnitaire() { return tarifUnitaire; }
    public void setTarifUnitaire(double tarifUnitaire) { this.tarifUnitaire = tarifUnitaire; }
    
    public Priority getPriorite() { return priorite; }
    public void setPriorite(Priority priorite) { this.priorite = priorite; }
    
    public WorkState getEtat() { return etat; }
    public void setEtat(WorkState etat) { this.etat = etat; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
}