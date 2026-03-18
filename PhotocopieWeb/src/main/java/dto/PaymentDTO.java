package dto;

import model.ModePaiement;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO pour transfert paiement via RMI
 */
public class PaymentDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String numero;
    private String workId;
    private String workNumero;
    private String clientId;
    private String clientNom;
    private String centerId;
    private String centerNom;
    private String employeId;
    private String employeNom;
    private double montant;
    private ModePaiement modePaiement;
    private LocalDateTime datePaiement;
    private LocalDate dateJournee;
    private String commentaire;

    public PaymentDTO() {}

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getWorkId() { return workId; }
    public void setWorkId(String workId) { this.workId = workId; }
    
    public String getWorkNumero() { return workNumero; }
    public void setWorkNumero(String workNumero) { this.workNumero = workNumero; }
    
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
    
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }
    
    public LocalDateTime getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDateTime datePaiement) { this.datePaiement = datePaiement; }
    
    public LocalDate getDateJournee() { return dateJournee; }
    public void setDateJournee(LocalDate dateJournee) { this.dateJournee = dateJournee; }
    
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}