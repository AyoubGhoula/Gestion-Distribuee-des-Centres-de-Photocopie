package dto;

import model.Role;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO pour transfert utilisateur via RMI
 */
public class UserDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String username;
    private String password;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    private String centerId;
    private String centerNom;
    private double solde;
    private int scoreFidelite;
    private boolean actif;
    private LocalDateTime dateCreation;

    public UserDTO() {}

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    
    public String getCenterId() { return centerId; }
    public void setCenterId(String centerId) { this.centerId = centerId; }
    
    public String getCenterNom() { return centerNom; }
    public void setCenterNom(String centerNom) { this.centerNom = centerNom; }
    
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    
    public int getScoreFidelite() { return scoreFidelite; }
    public void setScoreFidelite(int scoreFidelite) { this.scoreFidelite = scoreFidelite; }
    
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
    
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public String getNomComplet() {
        return prenom + " " + nom;
    }
}