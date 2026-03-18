package services;

import dto.UserDTO;
import model.Role;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interface RMI pour la gestion des utilisateurs
 */
public interface UserService extends Remote {
    
    UserDTO authentifier(String username, String password) throws RemoteException;
    
    UserDTO creerUtilisateur(UserDTO userDTO) throws RemoteException;
    
    UserDTO modifierUtilisateur(UserDTO userDTO) throws RemoteException;
    
    boolean supprimerUtilisateur(String userId) throws RemoteException;
    
    UserDTO getUtilisateurById(String userId) throws RemoteException;
    
    UserDTO getUtilisateurByUsername(String username) throws RemoteException;
    
    List<UserDTO> listerUtilisateurs() throws RemoteException;
    
    List<UserDTO> listerUtilisateursParRole(Role role) throws RemoteException;
    
    List<UserDTO> listerUtilisateursParCentre(String centerId) throws RemoteException;
    
    boolean usernameExiste(String username) throws RemoteException;
    
    void mettreAJourSolde(String clientId, double montant) throws RemoteException;
    
    void incrementerFidelite(String clientId, int points) throws RemoteException;
    
    boolean clientASoldeImpaye(String clientId) throws RemoteException;
}