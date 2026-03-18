package dto;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO pour transfert centre via RMI
 */
public class CenterDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nom;
    private String adresse;
    private String telephone;
    private String responsableId;
    private String responsableNom;
    private boolean actif;
    private LocalDateTime dateCreation;
    private double tarifCopieNB;
    private double tarifCopieCouleur;
    private double tarifImpression;
    private double tarifReliure;
    private double tarifPlastification;
    private int nombreEmployes;
    private int nombreTravauxEnCours;
    private double chiffreAffairesMois;

    public CenterDTO() {}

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
    
    public String getResponsableNom() { return responsableNom; }
    public void setResponsableNom(String responsableNom) { this.responsableNom = responsableNom; }
    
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
    
    public int getNombreEmployes() { return nombreEmployes; }
    public void setNombreEmployes(int nombreEmployes) { this.nombreEmployes = nombreEmployes; }
    
    public int getNombreTravauxEnCours() { return nombreTravauxEnCours; }
    public void setNombreTravauxEnCours(int nombreTravauxEnCours) { this.nombreTravauxEnCours = nombreTravauxEnCours; }
    
    public double getChiffreAffairesMois() { return chiffreAffairesMois; }
    public void setChiffreAffairesMois(double chiffreAffairesMois) { this.chiffreAffairesMois = chiffreAffairesMois; }
}