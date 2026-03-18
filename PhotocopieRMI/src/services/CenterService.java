package services;

import dto.CenterDTO;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interface RMI pour la gestion des centres
 */
public interface CenterService extends Remote {
    
    CenterDTO creerCentre(CenterDTO centerDTO) throws RemoteException;
    
    CenterDTO modifierCentre(CenterDTO centerDTO) throws RemoteException;
    
    boolean supprimerCentre(String centerId) throws RemoteException;
    
    CenterDTO getCentreById(String centerId) throws RemoteException;
    
    List<CenterDTO> listerCentres() throws RemoteException;
    
    List<CenterDTO> listerTousCentres() throws RemoteException;
    
    boolean assignerResponsable(String centerId, String responsableId) throws RemoteException;
    
    CenterDTO getCentreParResponsable(String responsableId) throws RemoteException;
    
    void mettreAJourTarifs(String centerId, double tarifCopieNB, 
            double tarifCopieCouleur, double tarifImpression,
            double tarifReliure, double tarifPlastification) throws RemoteException;
}