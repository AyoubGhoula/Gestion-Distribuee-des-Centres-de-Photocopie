package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Entité Travail - simple ou composite
 */
public class Work implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String numero;
    private String clientId;
    private String centerId;
    private String employeId;
    private List<WorkLine> lignes;
    private WorkState etat;
    private Priority prioriteGlobale;
    private double montantTotal;
    private double montantPaye;
    private boolean composite;
    private boolean valideParResponsable;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String commentaire;

    public Work() {
        this.id = UUID.randomUUID().toString();
        this.numero = "TRV-" + System.currentTimeMillis() % 100000;
        this.lignes = new ArrayList<>();
        this.etat = WorkState. PENDING;
        this.prioriteGlobale = Priority.STANDARD;
        this.montantTotal = 0.0;
        this.montantPaye = 0.0;
        this. composite = false;
        this. valideParResponsable = false;
        this.dateCreation = LocalDateTime.now();
        this.dateModification = LocalDateTime.now();
    }

    public void ajouterLigne(WorkLine ligne) {
        ligne.setWorkId(this.id);
        this.lignes. add(ligne);
        this.composite = this.lignes.size() > 1;
        calculerMontantTotal();
        this.dateModification = LocalDateTime.now();
    }

    public void supprimerLigne(String ligneId) {
        this.lignes.removeIf(l -> l.getId().equals(ligneId));
        this.composite = this.lignes.size() > 1;
        calculerMontantTotal();
        this.dateModification = LocalDateTime. now();
    }

    public void calculerMontantTotal() {
        this.montantTotal = lignes.stream()
                .mapToDouble(WorkLine:: getMontantTotal)
                .sum();
    }

    public double getMontantRestant() {
        return montantTotal - montantPaye;
    }

    public void enregistrerPaiement(double montant) {
        this.montantPaye += montant;
        mettreAJourEtat();
        this.dateModification = LocalDateTime. now();
    }

    public void mettreAJourEtat() {
        if (montantPaye <= 0) {
            this. etat = WorkState.PENDING;
        } else if (montantPaye < montantTotal) {
            this.etat = WorkState. PARTIALLY_PAID;
        } else {
            this.etat = WorkState.PAID;
            if (valideParResponsable) {
                this.etat = WorkState.FINISHED;
            }
        }
    }

    public boolean estEntierementPaye() {
        return montantPaye >= montantTotal;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    
    public String getCenterId() { return centerId; }
    public void setCenterId(String centerId) { this.centerId = centerId; }
    
    public String getEmployeId() { return employeId; }
    public void setEmployeId(String employeId) { this.employeId = employeId; }
    
    public List<WorkLine> getLignes() { return lignes; }
    public void setLignes(List<WorkLine> lignes) { 
        this.lignes = lignes;
        this.composite = lignes.size() > 1;
        calculerMontantTotal();
    }
    
    public WorkState getEtat() { return etat; }
    public void setEtat(WorkState etat) { this.etat = etat; }
    
    public Priority getPrioriteGlobale() { return prioriteGlobale; }
    public void setPrioriteGlobale(Priority prioriteGlobale) { this.prioriteGlobale = prioriteGlobale; }
    
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
    
    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) { this.montantPaye = montantPaye; }
    
    public boolean isComposite() { return composite; }
    public void setComposite(boolean composite) { this.composite = composite; }
    
    public boolean isValideParResponsable() { return valideParResponsable; }
    public void setValideParResponsable(boolean valideParResponsable) { 
        this.valideParResponsable = valideParResponsable;
        if (valideParResponsable && estEntierementPaye()) {
            this.etat = WorkState.FINISHED;
        }
    }
    
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    
    public LocalDateTime getDateModification() { return dateModification; }
    public void setDateModification(LocalDateTime dateModification) { this.dateModification = dateModification; }
    
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Work work = (Work) o;
        return Objects.equals(id, work. id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}