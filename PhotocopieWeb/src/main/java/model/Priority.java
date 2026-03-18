package model;

import java.io.Serializable;

/**
 * Priorité d'un travail - URGENTE = tarif majoré de 50%
 */
public enum Priority implements Serializable {
    STANDARD(1.0),
    URGENTE(1.5);

    private final double coefficient;

    Priority(double coefficient) {
        this.coefficient = coefficient;
    }

    public double getCoefficient() {
        return coefficient;
    }
}