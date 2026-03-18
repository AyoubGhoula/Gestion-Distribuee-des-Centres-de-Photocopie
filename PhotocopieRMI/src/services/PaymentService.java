package services;

import dto.PaymentDTO;
import dto.DailyCashDTO;
import model.ModePaiement;
import java.rmi.Remote;
import java. rmi.RemoteException;
import java.time.LocalDate;
import java. util.List;

/**
 * Interface RMI pour la gestion des paiements
 */
public interface PaymentService extends Remote {
    
    /**
     * Enregistre un paiement partiel
     */
    PaymentDTO enregistrerPaiementPartiel(String workId, double montant, 
            ModePaiement modePaiement, String employeId, String commentaire) throws RemoteException;
    
    /**
     * Enregistre un paiement complet (solde restant)
     */
    PaymentDTO enregistrerPaiementComplet(String workId, ModePaiement modePaiement, 
            String employeId, String commentaire) throws RemoteException;
    
    /**
     * Récupère un paiement par ID
     */
    PaymentDTO getPaiementById(String paymentId) throws RemoteException;
    
    /**
     * Liste tous les paiements
     */
    List<PaymentDTO> listerPaiements() throws RemoteException;
    
    /**
     * Liste les paiements d'un travail
     */
    List<PaymentDTO> listerPaiementsParTravail(String workId) throws RemoteException;
    
    /**
     * Liste les paiements d'un client
     */
    List<PaymentDTO> listerPaiementsParClient(String clientId) throws RemoteException;
    
    /**
     * Liste les paiements d'un centre
     */
    List<PaymentDTO> listerPaiementsParCentre(String centerId) throws RemoteException;
    
    /**
     * Récupère la caisse journalière d'un centre
     */
    DailyCashDTO getCaisseJournaliere(String centerId, LocalDate date) throws RemoteException;
    
    /**
     * Récupère la caisse journalière du jour pour un centre
     */
    DailyCashDTO getCaisseJournaliereAujourdhui(String centerId) throws RemoteException;
    
    /**
     * Liste les paiements par date
     */
    List<PaymentDTO> listerPaiementsParDate(LocalDate date) throws RemoteException;
    
    /**
     * Calcule le total des paiements d'un centre pour une période
     */
    double calculerTotalPaiements(String centerId, LocalDate dateDebut, LocalDate dateFin) throws RemoteException;
    
    /**
     * Historique des paiements d'un client
     */
    List<PaymentDTO> getHistoriquePaiementsClient(String clientId) throws RemoteException;
}