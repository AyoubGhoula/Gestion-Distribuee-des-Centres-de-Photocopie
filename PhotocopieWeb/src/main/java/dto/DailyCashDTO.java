package dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO pour la caisse journalière
 */
public class DailyCashDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String centerId;
    private String centerNom;
    private LocalDate date;
    
    private double totalGeneral;
    private double totalEspeces;
    private double totalCarteBancaire;
    private double totalVirement;
    private double totalCheque;
    
    private int nombrePaiements;
    private int nombreTravauxTermines;
    
    private List<PaymentDTO> paiements;
    
    // Constructeur par défaut avec valeurs initiales
    public DailyCashDTO() {
        this.date = LocalDate.now();
        this.totalGeneral = 0;
        this.totalEspeces = 0;
        this.totalCarteBancaire = 0;
        this.totalVirement = 0;
        this.totalCheque = 0;
        this.nombrePaiements = 0;
        this.nombreTravauxTermines = 0;
        this.paiements = new ArrayList<>();
    }
    
    // Getters et Setters
    public String getCenterId() {
        return centerId;
    }
    
    public void setCenterId(String centerId) {
        this.centerId = centerId;
    }
    
    public String getCenterNom() {
        return centerNom;
    }
    
    public void setCenterNom(String centerNom) {
        this.centerNom = centerNom;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public double getTotalGeneral() {
        return totalGeneral;
    }
    
    public void setTotalGeneral(double totalGeneral) {
        this.totalGeneral = totalGeneral;
    }
    
    public double getTotalEspeces() {
        return totalEspeces;
    }
    
    public void setTotalEspeces(double totalEspeces) {
        this.totalEspeces = totalEspeces;
    }
    
    public double getTotalCarteBancaire() {
        return totalCarteBancaire;
    }
    
    public void setTotalCarteBancaire(double totalCarteBancaire) {
        this.totalCarteBancaire = totalCarteBancaire;
    }
    
    public double getTotalVirement() {
        return totalVirement;
    }
    
    public void setTotalVirement(double totalVirement) {
        this.totalVirement = totalVirement;
    }
    
    public double getTotalCheque() {
        return totalCheque;
    }
    
    public void setTotalCheque(double totalCheque) {
        this.totalCheque = totalCheque;
    }
    
    public int getNombrePaiements() {
        return nombrePaiements;
    }
    
    public void setNombrePaiements(int nombrePaiements) {
        this.nombrePaiements = nombrePaiements;
    }
    
    public int getNombreTravauxTermines() {
        return nombreTravauxTermines;
    }
    
    public void setNombreTravauxTermines(int nombreTravauxTermines) {
        this.nombreTravauxTermines = nombreTravauxTermines;
    }
    
    public List<PaymentDTO> getPaiements() {
        if (paiements == null) {
            paiements = new ArrayList<>();
        }
        return paiements;
    }
    
    public void setPaiements(List<PaymentDTO> paiements) {
        this.paiements = paiements != null ? paiements : new ArrayList<>();
    }
}