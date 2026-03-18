package model;

import java. io.Serializable;

/**
 * Types de travaux disponibles
 */

public enum TypeTravail implements Serializable {
    COPIE_NB("Copie Noir et Blanc", 0.10),
    COPIE_COULEUR("Copie Couleur", 0.50),
    IMPRESSION("Impression", 0.15),
    RELIURE("Reliure", 2.00),
    PLASTIFICATION("Plastification", 1.50),
    SCAN("Scan", 0.20),
    AUTRE("Autre", 1.00);

    private final String libelle;
    private final double tarifDefaut;

    TypeTravail(String libelle, double tarifDefaut) {
        this.libelle = libelle;
        this.tarifDefaut = tarifDefaut;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getTarifDefaut() {
        return tarifDefaut;
    }
}