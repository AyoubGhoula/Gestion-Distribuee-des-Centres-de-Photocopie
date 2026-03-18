package services;

import dto.WorkDTO;
import dto.WorkLineDTO;
import model.WorkState;
import java. rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interface RMI pour la gestion des travaux
 */
public interface WorkService extends Remote {
    
    /**
     * Crée un travail simple (une seule ligne)
     */
    WorkDTO creerTravailSimple(WorkDTO workDTO, WorkLineDTO ligneDTO) throws RemoteException;
    
    /**
     * Crée un travail composite (plusieurs lignes)
     */
    WorkDTO creerTravailComposite(WorkDTO workDTO, List<WorkLineDTO> lignesDTO) throws RemoteException;
    
    /**
     * Ajoute une ligne à un travail existant
     */
    WorkDTO ajouterLigne(String workId, WorkLineDTO ligneDTO) throws RemoteException;
    
    /**
     * Supprime une ligne d'un travail
     */
    WorkDTO supprimerLigne(String workId, String ligneId) throws RemoteException;
    
    /**
     * Met à jour un travail
     */
    WorkDTO modifierTravail(WorkDTO workDTO) throws RemoteException;
    
    /**
     * Supprime un travail
     */
    boolean supprimerTravail(String workId) throws RemoteException;
    
    /**
     * Récupère un travail par ID
     */
    WorkDTO getTravailById(String workId) throws RemoteException;
    
    /**
     * Récupère un travail par numéro
     */
    WorkDTO getTravailByNumero(String numero) throws RemoteException;
    
    /**
     * Liste tous les travaux
     */
    List<WorkDTO> listerTravaux() throws RemoteException;
    
    /**
     * Liste les travaux d'un client
     */
    List<WorkDTO> listerTravauxParClient(String clientId) throws RemoteException;
    
    /**
     * Liste les travaux d'un centre
     */
    List<WorkDTO> listerTravauxParCentre(String centerId) throws RemoteException;
    
    /**
     * Liste les travaux par état
     */
    List<WorkDTO> listerTravauxParEtat(WorkState etat) throws RemoteException;
    
    /**
     * Liste les travaux d'un employé
     */
    List<WorkDTO> listerTravauxParEmploye(String employeId) throws RemoteException;
    
    /**
     * Valide un travail (par le responsable)
     */
    WorkDTO validerTravail(String workId) throws RemoteException;
    
    /**
     * Change l'état d'un travail
     */
    WorkDTO changerEtatTravail(String workId, WorkState nouvelEtat) throws RemoteException;
    
    /**
     * Vérifie si un client peut créer un nouveau travail (pas de solde impayé)
     */
    boolean clientPeutCreerTravail(String clientId) throws RemoteException;
    
    /**
     * Liste les travaux non validés d'un centre
     */
    List<WorkDTO> listerTravauxNonValides(String centerId) throws RemoteException;
}