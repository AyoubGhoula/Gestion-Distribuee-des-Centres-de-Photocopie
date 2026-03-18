package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util. Objects;
import java.util.UUID;

/**
 * Entité Paiement
 */
public class Payment implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String numero;
    private String workId;
    private String clientId;
    private String centerId;
    private String employeId;
    private double montant;
    private ModePaiement modePaiement;
    private LocalDateTime datePaiement;
    private LocalDate dateJournee;
    private String commentaire;

    public Payment() {
        this.id = UUID.randomUUID().toString();
        this.numero = "PAY-" + System.currentTimeMillis() % 100000;
        this.datePaiement = LocalDateTime.now();
        this.dateJournee = LocalDate.now();
    }

    public Payment(String workId, String clientId, String centerId, 
                   String employeId, double montant, ModePaiement modePaiement) {
        this();
        this.workId = workId;
        this. clientId = clientId;
        this.centerId = centerId;
        this.employeId = employeId;
        this. montant = montant;
        this.modePaiement = modePaiement;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getWorkId() { return workId; }
    public void setWorkId(String workId) { this.workId = workId; }
    
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    
    public String getCenterId() { return centerId; }
    public void setCenterId(String centerId) { this.centerId = centerId; }
    
    public String getEmployeId() { return employeId; }
    public void setEmployeId(String employeId) { this.employeId = employeId; }
    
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Objects.equals(id, payment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}