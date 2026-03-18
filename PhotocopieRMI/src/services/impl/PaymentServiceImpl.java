package services.impl;

import services. PaymentService;
import dto.PaymentDTO;
import dto.DailyCashDTO;
import model.*;
import data.DataStore;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDate;
import java. util.ArrayList;
import java.util.List;

/**
 * Implémentation du service RMI de gestion des paiements
 */
public class PaymentServiceImpl extends UnicastRemoteObject implements PaymentService {
    
    private static final long serialVersionUID = 1L;
    private final DataStore dataStore;
    
    public PaymentServiceImpl() throws RemoteException {
        super();
        this.dataStore = DataStore. getInstance();
    }
    
    @Override
    public PaymentDTO enregistrerPaiementPartiel(String workId, double montant, 
            ModePaiement modePaiement, String employeId, String commentaire) throws RemoteException {
        
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        if (montant <= 0) {
            throw new RemoteException("Le montant doit être positif");
        }
        
        if (montant > work.getMontantRestant()) {
            throw new RemoteException("Le montant dépasse le solde restant (" + work.getMontantRestant() + "€)");
        }
        
        // Créer le paiement
        Payment payment = new Payment(workId, work. getClientId(), work.getCenterId(), 
                                      employeId, montant, modePaiement);
        payment.setCommentaire(commentaire);
        
        dataStore.addPayment(payment);
        
        // Mettre à jour le travail
        work.enregistrerPaiement(montant);
        dataStore.updateWork(work);
        
        // Mettre à jour le solde du client
        User client = dataStore. getUserById(work.getClientId());
        if (client != null) {
            client.payerSolde(montant);
            dataStore.updateUser(client);
        }
        
        System.out.println("Paiement partiel enregistré: " + payment.getNumero() + 
                          " - Montant: " + montant + "€ - Travail: " + work.getNumero());
        
        return convertToDTO(payment);
    }
    
    @Override
    public PaymentDTO enregistrerPaiementComplet(String workId, ModePaiement modePaiement, 
            String employeId, String commentaire) throws RemoteException {
        
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        double montantRestant = work.getMontantRestant();
        if (montantRestant <= 0) {
            throw new RemoteException("Ce travail est déjà entièrement payé");
        }
        
        // Créer le paiement
        Payment payment = new Payment(workId, work.getClientId(), work.getCenterId(), 
                                      employeId, montantRestant, modePaiement);
        payment.setCommentaire(commentaire);
        
        dataStore.addPayment(payment);
        
        // Mettre à jour le travail
        work. enregistrerPaiement(montantRestant);
        dataStore.updateWork(work);
        
        // Mettre à jour le solde du client
        User client = dataStore.getUserById(work.getClientId());
        if (client != null) {
            client.payerSolde(montantRestant);
            
            // Si le travail est terminé, incrémenter la fidélité
            if (work.getEtat() == WorkState.FINISHED) {
                int points = (int) (work.getMontantTotal() / 10);
                client.incrementerFidelite(points);
            }
            
            dataStore. updateUser(client);
        }
        
        System.out. println("Paiement complet enregistré: " + payment. getNumero() + 
                          " - Montant: " + montantRestant + "€ - Travail: " + work.getNumero());
        
        return convertToDTO(payment);
    }
    
    @Override
    public PaymentDTO getPaiementById(String paymentId) throws RemoteException {
        Payment payment = dataStore. getPaymentById(paymentId);
        return payment != null ?  convertToDTO(payment) : null;
    }
    
    @Override
    public List<PaymentDTO> listerPaiements() throws RemoteException {
        List<PaymentDTO> result = new ArrayList<>();
        for (Payment payment : dataStore.getAllPayments()) {
            result.add(convertToDTO(payment));
        }
        return result;
    }
    
    @Override
    public List<PaymentDTO> listerPaiementsParTravail(String workId) throws RemoteException {
        List<PaymentDTO> result = new ArrayList<>();
        for (Payment payment :  dataStore.getPaymentsByWorkId(workId)) {
            result.add(convertToDTO(payment));
        }
        return result;
    }
    
    @Override
    public List<PaymentDTO> listerPaiementsParClient(String clientId) throws RemoteException {
        List<PaymentDTO> result = new ArrayList<>();
        for (Payment payment : dataStore.getPaymentsByClientId(clientId)) {
            result.add(convertToDTO(payment));
        }
        return result;
    }
    
    @Override
    public List<PaymentDTO> listerPaiementsParCentre(String centerId) throws RemoteException {
        List<PaymentDTO> result = new ArrayList<>();
        for (Payment payment : dataStore.getPaymentsByCenterId(centerId)) {
            result.add(convertToDTO(payment));
        }
        return result;
    }
    
    @Override
    public DailyCashDTO getCaisseJournaliere(String centerId, LocalDate date) throws RemoteException {
        Center center = dataStore.getCenterById(centerId);
        if (center == null) {
            throw new RemoteException("Centre non trouvé: " + centerId);
        }
        
        DailyCashDTO caisse = new DailyCashDTO();
        caisse.setDate(date);
        caisse.setCenterId(centerId);
        caisse.setCenterNom(center.getNom());
        
        double totalEspeces = 0;
        double totalCB = 0;
        double totalVirement = 0;
        double totalCheque = 0;
        
        List<Payment> paiements = dataStore.getPaymentsByCenterAndDate(centerId, date);
        List<PaymentDTO> paiementsDTO = new ArrayList<>();
        
        for (Payment payment : paiements) {
            paiementsDTO.add(convertToDTO(payment));
            
            switch (payment.getModePaiement()) {
                case ESPECES:
                    totalEspeces += payment.getMontant();
                    break;
                case CARTE_BANCAIRE:
                    totalCB += payment.getMontant();
                    break;
                case VIREMENT:
                    totalVirement += payment.getMontant();
                    break;
                case CHEQUE:
                    totalCheque += payment.getMontant();
                    break;
            }
        }
        
        caisse.setTotalEspeces(totalEspeces);
        caisse.setTotalCarteBancaire(totalCB);
        caisse.setTotalVirement(totalVirement);
        caisse.setTotalCheque(totalCheque);
        caisse.setTotalGeneral(totalEspeces + totalCB + totalVirement + totalCheque);
        caisse.setNombrePaiements(paiements.size());
        caisse.setPaiements(paiementsDTO);
        
        // Compter les travaux terminés ce jour
        int travauxTermines = 0;
        for (Work work : dataStore.getWorksByCenterId(centerId)) {
            if (work.getEtat() == WorkState.FINISHED && 
                work.getDateModification().toLocalDate().equals(date)) {
                travauxTermines++;
            }
        }
        caisse.setNombreTravauxTermines(travauxTermines);
        
        return caisse;
    }
    
    @Override
    public DailyCashDTO getCaisseJournaliereAujourdhui(String centerId) throws RemoteException {
        return getCaisseJournaliere(centerId, LocalDate.now());
    }
    
    @Override
    public List<PaymentDTO> listerPaiementsParDate(LocalDate date) throws RemoteException {
        List<PaymentDTO> result = new ArrayList<>();
        for (Payment payment : dataStore.getPaymentsByDate(date)) {
            result.add(convertToDTO(payment));
        }
        return result;
    }
    
    @Override
    public double calculerTotalPaiements(String centerId, LocalDate dateDebut, LocalDate dateFin) throws RemoteException {
        double total = 0;
        for (Payment payment : dataStore.getPaymentsByCenterId(centerId)) {
            LocalDate datePayment = payment.getDateJournee();
            if (!datePayment.isBefore(dateDebut) && !datePayment.isAfter(dateFin)) {
                total += payment.getMontant();
            }
        }
        return total;
    }
    
    @Override
    public List<PaymentDTO> getHistoriquePaiementsClient(String clientId) throws RemoteException {
        return listerPaiementsParClient(clientId);
    }
    
    // ============ Méthodes de conversion ============
    
    private PaymentDTO convertToDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment. getId());
        dto.setNumero(payment.getNumero());
        dto.setWorkId(payment.getWorkId());
        dto.setClientId(payment.getClientId());
        dto.setCenterId(payment. getCenterId());
        dto.setEmployeId(payment.getEmployeId());
        dto.setMontant(payment.getMontant());
        dto.setModePaiement(payment.getModePaiement());
        dto.setDatePaiement(payment.getDatePaiement());
        dto.setDateJournee(payment.getDateJournee());
        dto.setCommentaire(payment.getCommentaire());
        
        // Ajouter les noms
        Work work = dataStore.getWorkById(payment.getWorkId());
        if (work != null) {
            dto.setWorkNumero(work.getNumero());
        }
        
        User client = dataStore.getUserById(payment.getClientId());
        if (client != null) {
            dto.setClientNom(client.getNomComplet());
        }
        
        Center center = dataStore.getCenterById(payment.getCenterId());
        if (center != null) {
            dto.setCenterNom(center.getNom());
        }
        
        User employe = dataStore.getUserById(payment.getEmployeId());
        if (employe != null) {
            dto.setEmployeNom(employe.getNomComplet());
        }
        
        return dto;
    }
}