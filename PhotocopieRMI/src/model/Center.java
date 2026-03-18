package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java. util.Objects;
import java.util.UUID;

/**
 * Entité Centre de photocopie
 */
public class Center implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nom;
    private String adresse;
    private String telephone;
    private String responsableId;
    private boolean actif;
    private LocalDateTime dateCreation;
    private double tarifCopieNB;
    private double tarifCopieCouleur;
    private double tarifImpression;
    private double tarifReliure;
    private double tarifPlastification;

    public Center() {
        this.id = UUID.randomUUID().toString();
        this.actif = true;
        this. dateCreation = LocalDateTime.now();
        this.tarifCopieNB = 0.10;
        this.tarifCopieCouleur = 0.50;
        this.tarifImpression = 0.15;
        this.tarifReliure = 2.00;
        this.tarifPlastification = 1.50;
    }

    public Center(String nom, String adresse, String telephone) {
        this();
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public String getResponsableId() { return responsableId; }
    public void setResponsableId(String responsableId) { this.responsableId = responsableId; }
    
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
    
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    
    public double getTarifCopieNB() { return tarifCopieNB; }
    public void setTarifCopieNB(double tarifCopieNB) { this.tarifCopieNB = tarifCopieNB; }
    
    public double getTarifCopieCouleur() { return tarifCopieCouleur; }
    public void setTarifCopieCouleur(double tarifCopieCouleur) { this.tarifCopieCouleur = tarifCopieCouleur; }
    
    public double getTarifImpression() { return tarifImpression; }
    public void setTarifImpression(double tarifImpression) { this.tarifImpression = tarifImpression; }
    
    public double getTarifReliure() { return tarifReliure; }
    public void setTarifReliure(double tarifReliure) { this.tarifReliure = tarifReliure; }
    
    public double getTarifPlastification() { return tarifPlastification; }
    public void setTarifPlastification(double tarifPlastification) { this.tarifPlastification = tarifPlastification; }

    public double getTarifParType(TypeTravail type) {
        switch (type) {
            case COPIE_NB:  return tarifCopieNB;
            case COPIE_COULEUR: return tarifCopieCouleur;
            case IMPRESSION: return tarifImpression;
            case RELIURE: return tarifReliure;
            case PLASTIFICATION: return tarifPlastification;
            default: return type.getTarifDefaut();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Center center = (Center) o;
        return Objects.equals(id, center.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Center{id='" + id + "', nom='" + nom + "'}";
    }
}