package model;

import java.io.Serializable;

/**
 * Modes de paiement acceptés
 */
public enum ModePaiement implements Serializable {
    ESPECES("Espèces"),
    CARTE_BANCAIRE("Carte bancaire"),
    VIREMENT("Virement"),
    CHEQUE("Chèque");

    private final String libelle;

    ModePaiement(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}