package services.impl;

import services.WorkService;
import dto.WorkDTO;
import dto.WorkLineDTO;
import model.*;
import data.DataStore;

import java. rmi.RemoteException;
import java.rmi.server. UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation du service RMI de gestion des travaux
 */
public class WorkServiceImpl extends UnicastRemoteObject implements WorkService {
    
    private static final long serialVersionUID = 1L;
    private final DataStore dataStore;
    
    public WorkServiceImpl() throws RemoteException {
        super();
        this.dataStore = DataStore.getInstance();
    }
    
    @Override
    public WorkDTO creerTravailSimple(WorkDTO workDTO, WorkLineDTO ligneDTO) throws RemoteException {
        // Vérifier si le client peut créer un nouveau travail
        if (! clientPeutCreerTravail(workDTO.getClientId())) {
            throw new RemoteException("Le client a un solde impayé.  Impossible de créer un nouveau travail.");
        }
        
        Work work = new Work();
        work.setClientId(workDTO.getClientId());
        work.setCenterId(workDTO.getCenterId());
        work.setEmployeId(workDTO.getEmployeId());
        work.setPrioriteGlobale(workDTO.getPrioriteGlobale() != null ? workDTO.getPrioriteGlobale() : Priority.STANDARD);
        work.setCommentaire(workDTO.getCommentaire());
        
        // Créer la ligne
        WorkLine ligne = convertLineToEntity(ligneDTO);
        work.ajouterLigne(ligne);
        
        dataStore.addWork(work);
        
        // Mettre à jour le solde du client
        User client = dataStore.getUserById(workDTO.getClientId());
        if (client != null) {
            client.ajouterSolde(work.getMontantTotal());
            dataStore.updateUser(client);
        }
        
        System.out.println("Travail simple créé: " + work.getNumero() + " - Montant: " + work.getMontantTotal());
        return convertToDTO(work);
    }
    
    @Override
    public WorkDTO creerTravailComposite(WorkDTO workDTO, List<WorkLineDTO> lignesDTO) throws RemoteException {
        if (lignesDTO == null || lignesDTO.isEmpty()) {
            throw new RemoteException("Un travail composite doit avoir au moins une ligne");
        }
        
        // Vérifier si le client peut créer un nouveau travail
        if (!clientPeutCreerTravail(workDTO.getClientId())) {
            throw new RemoteException("Le client a un solde impayé. Impossible de créer un nouveau travail.");
        }
        
        Work work = new Work();
        work.setClientId(workDTO. getClientId());
        work.setCenterId(workDTO.getCenterId());
        work.setEmployeId(workDTO.getEmployeId());
        work.setPrioriteGlobale(workDTO.getPrioriteGlobale() != null ? workDTO.getPrioriteGlobale() : Priority.STANDARD);
        work.setCommentaire(workDTO.getCommentaire());
        
        // Créer les lignes
        for (WorkLineDTO ligneDTO : lignesDTO) {
            WorkLine ligne = convertLineToEntity(ligneDTO);
            work.ajouterLigne(ligne);
        }
        
        dataStore. addWork(work);
        
        // Mettre à jour le solde du client
        User client = dataStore.getUserById(workDTO.getClientId());
        if (client != null) {
            client.ajouterSolde(work.getMontantTotal());
            dataStore.updateUser(client);
        }
        
        System.out.println("Travail composite créé: " + work.getNumero() + 
                          " - " + work.getLignes().size() + " lignes - Montant: " + work. getMontantTotal());
        return convertToDTO(work);
    }
    
    @Override
    public WorkDTO ajouterLigne(String workId, WorkLineDTO ligneDTO) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        double ancienMontant = work.getMontantTotal();
        
        WorkLine ligne = convertLineToEntity(ligneDTO);
        work.ajouterLigne(ligne);
        
        dataStore.updateWork(work);
        
        // Mettre à jour le solde du client
        double difference = work.getMontantTotal() - ancienMontant;
        User client = dataStore.getUserById(work.getClientId());
        if (client != null) {
            client.ajouterSolde(difference);
            dataStore. updateUser(client);
        }
        
        System.out. println("Ligne ajoutée au travail: " + work.getNumero());
        return convertToDTO(work);
    }
    
    @Override
    public WorkDTO supprimerLigne(String workId, String ligneId) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        double ancienMontant = work.getMontantTotal();
        
        work.supprimerLigne(ligneId);
        dataStore.updateWork(work);
        
        // Mettre à jour le solde du client
        double difference = work.getMontantTotal() - ancienMontant;
        User client = dataStore. getUserById(work.getClientId());
        if (client != null) {
            client.ajouterSolde(difference);
            dataStore.updateUser(client);
        }
        
        System.out.println("Ligne supprimée du travail: " + work.getNumero());
        return convertToDTO(work);
    }
    
    @Override
    public WorkDTO modifierTravail(WorkDTO workDTO) throws RemoteException {
        Work work = dataStore.getWorkById(workDTO.getId());
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workDTO.getId());
        }
        
        work.setPrioriteGlobale(workDTO.getPrioriteGlobale());
        work.setCommentaire(workDTO.getCommentaire());
        
        dataStore. updateWork(work);
        System.out.println("Travail modifié: " + work. getNumero());
        return convertToDTO(work);
    }
    
    @Override
    public boolean supprimerTravail(String workId) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            return false;
        }
        
        // Rembourser le solde au client si le travail n'est pas payé
        if (work.getMontantRestant() > 0) {
            User client = dataStore.getUserById(work.getClientId());
            if (client != null) {
                client.payerSolde(work.getMontantRestant());
                dataStore.updateUser(client);
            }
        }
        
        dataStore.deleteWork(workId);
        System.out. println("Travail supprimé: " + work.getNumero());
        return true;
    }
    
    @Override
    public WorkDTO getTravailById(String workId) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        return work != null ? convertToDTO(work) : null;
    }
    
    @Override
    public WorkDTO getTravailByNumero(String numero) throws RemoteException {
        Work work = dataStore.getWorkByNumero(numero);
        return work != null ? convertToDTO(work) : null;
    }
    
    @Override
    public List<WorkDTO> listerTravaux() throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getAllWorks()) {
            result.add(convertToDTO(work));
        }
        return result;
    }
    
    @Override
    public List<WorkDTO> listerTravauxParClient(String clientId) throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getWorksByClientId(clientId)) {
            result.add(convertToDTO(work));
        }
        return result;
    }
    
    @Override
    public List<WorkDTO> listerTravauxParCentre(String centerId) throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getWorksByCenterId(centerId)) {
            result. add(convertToDTO(work));
        }
        return result;
    }
    
    @Override
    public List<WorkDTO> listerTravauxParEtat(WorkState etat) throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getWorksByState(etat)) {
            result.add(convertToDTO(work));
        }
        return result;
    }
    
    @Override
    public List<WorkDTO> listerTravauxParEmploye(String employeId) throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getWorksByEmployeId(employeId)) {
            result.add(convertToDTO(work));
        }
        return result;
    }
    
    @Override
    public WorkDTO validerTravail(String workId) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        work.setValideParResponsable(true);
        if (work.estEntierementPaye()) {
            work.setEtat(WorkState.FINISHED);
            
            // Incrémenter la fidélité du client
            User client = dataStore.getUserById(work.getClientId());
            if (client != null) {
                int points = (int) (work.getMontantTotal() / 10); // 1 point par 10€
                client.incrementerFidelite(points);
                dataStore.updateUser(client);
            }
        }
        
        dataStore.updateWork(work);
        System.out. println("Travail validé:  " + work.getNumero());
        return convertToDTO(work);
    }
    
    @Override
    public WorkDTO changerEtatTravail(String workId, WorkState nouvelEtat) throws RemoteException {
        Work work = dataStore.getWorkById(workId);
        if (work == null) {
            throw new RemoteException("Travail non trouvé: " + workId);
        }
        
        work.setEtat(nouvelEtat);
        dataStore.updateWork(work);
        System.out. println("État du travail " + work.getNumero() + " changé en:  " + nouvelEtat);
        return convertToDTO(work);
    }
    
    @Override
    public boolean clientPeutCreerTravail(String clientId) throws RemoteException {
        User client = dataStore.getUserById(clientId);
        if (client == null || client.getRole() != Role.CLIENT) {
            return true; // Si ce n'est pas un client, on autorise
        }
        return client.getSolde() <= 0;
    }
    
    @Override
    public List<WorkDTO> listerTravauxNonValides(String centerId) throws RemoteException {
        List<WorkDTO> result = new ArrayList<>();
        for (Work work : dataStore.getWorksByCenterId(centerId)) {
            if (! work.isValideParResponsable()) {
                result.add(convertToDTO(work));
            }
        }
        return result;
    }
    
    // ============ Méthodes de conversion ============
    
    private WorkDTO convertToDTO(Work work) {
        WorkDTO dto = new WorkDTO();
        dto.setId(work.getId());
        dto.setNumero(work.getNumero());
        dto.setClientId(work.getClientId());
        dto.setCenterId(work.getCenterId());
        dto.setEmployeId(work.getEmployeId());
        dto.setEtat(work.getEtat());
        dto.setPrioriteGlobale(work.getPrioriteGlobale());
        dto.setMontantTotal(work.getMontantTotal());
        dto.setMontantPaye(work.getMontantPaye());
        dto.setMontantRestant(work.getMontantRestant());
        dto.setComposite(work.isComposite());
        dto.setValideParResponsable(work.isValideParResponsable());
        dto.setDateCreation(work.getDateCreation());
        dto.setDateModification(work.getDateModification());
        dto.setCommentaire(work.getCommentaire());
        
        // Ajouter les noms
        User client = dataStore.getUserById(work.getClientId());
        if (client != null) {
            dto.setClientNom(client.getNomComplet());
        }
        
        Center center = dataStore.getCenterById(work.getCenterId());
        if (center != null) {
            dto.setCenterNom(center.getNom());
        }
        
        User employe = dataStore.getUserById(work.getEmployeId());
        if (employe != null) {
            dto.setEmployeNom(employe.getNomComplet());
        }
        
        // Convertir les lignes
        List<WorkLineDTO> lignesDTO = new ArrayList<>();
        for (WorkLine ligne : work.getLignes()) {
            lignesDTO.add(convertLineToDTO(ligne));
        }
        dto.setLignes(lignesDTO);
        
        return dto;
    }
    
    private WorkLineDTO convertLineToDTO(WorkLine ligne) {
        WorkLineDTO dto = new WorkLineDTO();
        dto.setId(ligne. getId());
        dto.setWorkId(ligne.getWorkId());
        dto.setTypeTravail(ligne.getTypeTravail());
        dto.setQuantite(ligne.getQuantite());
        dto.setTarifUnitaire(ligne.getTarifUnitaire());
        dto.setPriorite(ligne.getPriorite());
        dto.setEtat(ligne.getEtat());
        dto.setDescription(ligne.getDescription());
        dto.setMontantTotal(ligne.getMontantTotal());
        return dto;
    }
    
    private WorkLine convertLineToEntity(WorkLineDTO dto) {
        WorkLine ligne = new WorkLine();
        if (dto.getId() != null) {
            ligne.setId(dto.getId());
        }
        ligne.setTypeTravail(dto.getTypeTravail());
        ligne.setQuantite(dto.getQuantite());
        ligne.setTarifUnitaire(dto. getTarifUnitaire());
        ligne.setPriorite(dto.getPriorite() != null ? dto.getPriorite() : Priority.STANDARD);
        ligne.setEtat(dto.getEtat() != null ? dto.getEtat() : WorkState.PENDING);
        ligne.setDescription(dto.getDescription());
        ligne.calculerMontantTotal();
        return ligne;
    }
}