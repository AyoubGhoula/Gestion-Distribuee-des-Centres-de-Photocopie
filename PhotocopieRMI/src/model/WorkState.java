package model;

import java.io. Serializable;

/**
 * États possibles d'un travail
 */
public enum WorkState implements Serializable {
    PENDING("En attente"),
    IN_PROGRESS("En cours"),
    PARTIALLY_PAID("Partiellement payé"),
    PAID("Payé"),
    FINISHED("Terminé");

    private final String libelle;

    WorkState(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}