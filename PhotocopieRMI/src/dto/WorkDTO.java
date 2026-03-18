package dto;

import model.Priority;
import model.WorkState;
import java.io. Serializable;
import java. time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO pour transfert travail via RMI
 */
public class WorkDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String numero;
    private String clientId;
    private String clientNom;
    private String centerId;
    private String centerNom;
    private String employeId;
    private String employeNom;
    private List<WorkLineDTO> lignes;
    private WorkState etat;
    private Priority prioriteGlobale;
    private double montantTotal;
    private double montantPaye;
    private double montantRestant;
    private boolean composite;
    private boolean valideParResponsable;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String commentaire;

    public WorkDTO() {
        this.lignes = new ArrayList<>();
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    
    public String getClientNom() { return clientNom; }
    public void setClientNom(String clientNom) { this.clientNom = clientNom; }
    
    public String getCenterId() { return centerId; }
    public void setCenterId(String centerId) { this.centerId = centerId; }
    
    public String getCenterNom() { return centerNom; }
    public void setCenterNom(String centerNom) { this.centerNom = centerNom; }
    
    public String getEmployeId() { return employeId; }
    public void setEmployeId(String employeId) { this.employeId = employeId; }
    
    public String getEmployeNom() { return employeNom; }
    public void setEmployeNom(String employeNom) { this.employeNom = employeNom; }
    
    public List<WorkLineDTO> getLignes() { return lignes; }
    public void setLignes(List<WorkLineDTO> lignes) { this.lignes = lignes; }
    
    public WorkState getEtat() { return etat; }
    public void setEtat(WorkState etat) { this.etat = etat; }
    
    public Priority getPrioriteGlobale() { return prioriteGlobale; }
    public void setPrioriteGlobale(Priority prioriteGlobale) { this.prioriteGlobale = prioriteGlobale; }
    
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
    
    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) { this.montantPaye = montantPaye; }
    
    public double getMontantRestant() { return montantRestant; }
    public void setMontantRestant(double montantRestant) { this.montantRestant = montantRestant; }
    
    public boolean isComposite() { return composite; }
    public void setComposite(boolean composite) { this.composite = composite; }
    
    public boolean isValideParResponsable() { return valideParResponsable; }
    public void setValideParResponsable(boolean valideParResponsable) { this.valideParResponsable = valideParResponsable; }
    
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    
    public LocalDateTime getDateModification() { return dateModification; }
    public void setDateModification(LocalDateTime dateModification) { this.dateModification = dateModification; }
    
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}