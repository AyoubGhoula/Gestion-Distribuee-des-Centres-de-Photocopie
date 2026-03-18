package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Entité Utilisateur du système
 */
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String username;
    private String password;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    private String centerId;
    private double solde;
    private int scoreFidelite;
    private boolean actif;
    private LocalDateTime dateCreation;

    public User() {
        this.id = UUID.randomUUID().toString();
        this.actif = true;
        this. dateCreation = LocalDateTime.now();
        this.solde = 0.0;
        this.scoreFidelite = 0;
    }

    public User(String username, String password, String nom, String prenom, 
                String email, Role role) {
        this();
        this.username = username;
        this.password = password;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.role = role;
    }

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

    public void ajouterSolde(double montant) {
        this.solde += montant;
    }

    public void payerSolde(double montant) {
        this.solde -= montant;
        if (this.solde < 0) this.solde = 0;
    }

    public void incrementerFidelite(int points) {
        this.scoreFidelite += points;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{id='" + id + "', username='" + username + "', role=" + role + "}";
    }
}