package services.impl;

import services. CenterService;
import dto. CenterDTO;
import model. Center;
import model.User;
import model.Role;
import model.Work;
import model.WorkState;
import data. DataStore;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation du service RMI de gestion des centres
 */
public class CenterServiceImpl extends UnicastRemoteObject implements CenterService {
    
    private static final long serialVersionUID = 1L;
    private final DataStore dataStore;
    
    public CenterServiceImpl() throws RemoteException {
        super();
        this.dataStore = DataStore.getInstance();
    }
    
    @Override
    public CenterDTO creerCentre(CenterDTO centerDTO) throws RemoteException {
        Center center = convertToEntity(centerDTO);
        dataStore.addCenter(center);
        System.out.println("Centre créé: " + center.getNom());
        return convertToDTO(center);
    }
    
    @Override
    public CenterDTO modifierCentre(CenterDTO centerDTO) throws RemoteException {
        Center existingCenter = dataStore.getCenterById(centerDTO.getId());
        if (existingCenter == null) {
            throw new RemoteException("Centre non trouvé:  " + centerDTO.getId());
        }
        
        existingCenter.setNom(centerDTO.getNom());
        existingCenter.setAdresse(centerDTO.getAdresse());
        existingCenter.setTelephone(centerDTO.getTelephone());
        existingCenter. setActif(centerDTO.isActif());
        existingCenter.setTarifCopieNB(centerDTO.getTarifCopieNB());
        existingCenter.setTarifCopieCouleur(centerDTO.getTarifCopieCouleur());
        existingCenter.setTarifImpression(centerDTO.getTarifImpression());
        existingCenter.setTarifReliure(centerDTO.getTarifReliure());
        existingCenter.setTarifPlastification(centerDTO.getTarifPlastification());
        
        dataStore.updateCenter(existingCenter);
        System.out.println("Centre modifié:  " + existingCenter.getNom());
        return convertToDTO(existingCenter);
    }
    
    @Override
    public boolean supprimerCentre(String centerId) throws RemoteException {
        Center center = dataStore.getCenterById(centerId);
        if (center == null) {
            return false;
        }
        dataStore.deleteCenter(centerId);
        System.out.println("Centre désactivé: " + center.getNom());
        return true;
    }
    
    @Override
    public CenterDTO getCentreById(String centerId) throws RemoteException {
        Center center = dataStore.getCenterById(centerId);
        return center != null ? convertToDTO(center) : null;
    }
    
    @Override
    public List<CenterDTO> listerCentres() throws RemoteException {
        List<CenterDTO> result = new ArrayList<>();
        for (Center center : dataStore.getActiveCenters()) {
            result.add(convertToDTO(center));
        }
        return result;
    }
    
    @Override
    public List<CenterDTO> listerTousCentres() throws RemoteException {
        List<CenterDTO> result = new ArrayList<>();
        for (Center center : dataStore. getAllCenters()) {
            result.add(convertToDTO(center));
        }
        return result;
    }
    
    @Override
    public boolean assignerResponsable(String centerId, String responsableId) throws RemoteException {
        Center center = dataStore.getCenterById(centerId);
        User responsable = dataStore.getUserById(responsableId);
        
        if (center == null || responsable == null) {
            return false;
        }
        
        if (responsable.getRole() != Role.RESPONSABLE) {
            throw new RemoteException("L'utilisateur n'est pas un responsable");
        }
        
        // Retirer l'ancien responsable du centre si existant
        if (center.getResponsableId() != null) {
            User ancienResponsable = dataStore. getUserById(center.getResponsableId());
            if (ancienResponsable != null) {
                ancienResponsable. setCenterId(null);
                dataStore.updateUser(ancienResponsable);
            }
        }
        
        // Assigner le nouveau responsable
        center.setResponsableId(responsableId);
        responsable.setCenterId(centerId);
        
        dataStore.updateCenter(center);
        dataStore.updateUser(responsable);
        
        System.out. println("Responsable " + responsable.getUsername() + " assigné au centre " + center.getNom());
        return true;
    }
    
    @Override
    public CenterDTO getCentreParResponsable(String responsableId) throws RemoteException {
        Center center = dataStore.getCenterByResponsableId(responsableId);
        return center != null ?  convertToDTO(center) : null;
    }
    
    @Override
    public void mettreAJourTarifs(String centerId, double tarifCopieNB, 
            double tarifCopieCouleur, double tarifImpression,
            double tarifReliure, double tarifPlastification) throws RemoteException {
        
        Center center = dataStore.getCenterById(centerId);
        if (center == null) {
            throw new RemoteException("Centre non trouvé: " + centerId);
        }
        
        center.setTarifCopieNB(tarifCopieNB);
        center.setTarifCopieCouleur(tarifCopieCouleur);
        center.setTarifImpression(tarifImpression);
        center.setTarifReliure(tarifReliure);
        center.setTarifPlastification(tarifPlastification);
        
        dataStore. updateCenter(center);
        System.out.println("Tarifs mis à jour pour le centre:  " + center.getNom());
    }
    
    // ============ Méthodes de conversion ============
    
    private CenterDTO convertToDTO(Center center) {
        CenterDTO dto = new CenterDTO();
        dto.setId(center. getId());
        dto.setNom(center.getNom());
        dto.setAdresse(center.getAdresse());
        dto.setTelephone(center. getTelephone());
        dto.setResponsableId(center.getResponsableId());
        dto.setActif(center.isActif());
        dto.setDateCreation(center.getDateCreation());
        dto.setTarifCopieNB(center.getTarifCopieNB());
        dto.setTarifCopieCouleur(center.getTarifCopieCouleur());
        dto.setTarifImpression(center.getTarifImpression());
        dto.setTarifReliure(center.getTarifReliure());
        dto.setTarifPlastification(center.getTarifPlastification());
        
        // Ajouter le nom du responsable
        if (center.getResponsableId() != null) {
            User responsable = dataStore. getUserById(center.getResponsableId());
            if (responsable != null) {
                dto.setResponsableNom(responsable.getNomComplet());
            }
        }
        
        // Calculer les statistiques
        List<User> employes = dataStore.getUsersByCenterId(center.getId());
        dto.setNombreEmployes((int) employes.stream()
                .filter(u -> u.getRole() == Role.EMPLOYE)
                .count());
        
        List<Work> travaux = dataStore.getWorksByCenterId(center.getId());
        dto.setNombreTravauxEnCours((int) travaux.stream()
                .filter(w -> w.getEtat() != WorkState.FINISHED)
                .count());
        
        return dto;
    }
    
    private Center convertToEntity(CenterDTO dto) {
        Center center = new Center();
        if (dto.getId() != null) {
            center.setId(dto.getId());
        }
        center.setNom(dto.getNom());
        center.setAdresse(dto.getAdresse());
        center.setTelephone(dto.getTelephone());
        center.setResponsableId(dto.getResponsableId());
        center.setActif(dto.isActif());
        center.setTarifCopieNB(dto.getTarifCopieNB());
        center.setTarifCopieCouleur(dto.getTarifCopieCouleur());
        center.setTarifImpression(dto.getTarifImpression());
        center.setTarifReliure(dto.getTarifReliure());
        center.setTarifPlastification(dto.getTarifPlastification());
        return center;
    }
}