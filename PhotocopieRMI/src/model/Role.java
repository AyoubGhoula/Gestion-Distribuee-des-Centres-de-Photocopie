package model;

import java.io.Serializable;

/**
 * Énumération des rôles utilisateurs
 */
public enum Role implements Serializable {
    SUPER_ADMIN("Super Administrateur"),
    RESPONSABLE("Responsable de centre"),
    EMPLOYE("Employé"),
    CLIENT("Client");

    private final String libelle;

    Role(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}