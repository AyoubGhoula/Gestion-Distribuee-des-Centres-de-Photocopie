package services.impl;

import services.UserService;
import dto. UserDTO;
import model.User;
import model.Role;
import model.Center;
import data.DataStore;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation du service RMI de gestion des utilisateurs
 */
public class UserServiceImpl extends UnicastRemoteObject implements UserService {
    
    private static final long serialVersionUID = 1L;
    private final DataStore dataStore;
    
    public UserServiceImpl() throws RemoteException {
        super();
        this.dataStore = DataStore.getInstance();
    }
    
    @Override
    public UserDTO authentifier(String username, String password) throws RemoteException {
        User user = dataStore.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password) && user.isActif()) {
            return convertToDTO(user);
        }
        return null;
    }
    
    @Override
    public UserDTO creerUtilisateur(UserDTO userDTO) throws RemoteException {
        // Vérifier si le username existe déjà
        if (dataStore.usernameExists(userDTO.getUsername())) {
            throw new RemoteException("Le nom d'utilisateur existe déjà:  " + userDTO.getUsername());
        }
        
        User user = convertToEntity(userDTO);
        dataStore.addUser(user);
        System.out.println("Utilisateur créé:  " + user.getUsername());
        return convertToDTO(user);
    }
    
    @Override
    public UserDTO modifierUtilisateur(UserDTO userDTO) throws RemoteException {
        User existingUser = dataStore.getUserById(userDTO.getId());
        if (existingUser == null) {
            throw new RemoteException("Utilisateur non trouvé: " + userDTO.getId());
        }
        
        // Vérifier si le nouveau username n'est pas déjà pris par un autre utilisateur
        User userWithSameUsername = dataStore.getUserByUsername(userDTO.getUsername());
        if (userWithSameUsername != null && !userWithSameUsername.getId().equals(userDTO.getId())) {
            throw new RemoteException("Le nom d'utilisateur existe déjà: " + userDTO.getUsername());
        }
        
        // Mettre à jour les champs
        existingUser.setUsername(userDTO.getUsername());
        if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
            existingUser. setPassword(userDTO.getPassword());
        }
        existingUser.setNom(userDTO.getNom());
        existingUser.setPrenom(userDTO.getPrenom());
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setRole(userDTO.getRole());
        existingUser.setCenterId(userDTO.getCenterId());
        existingUser.setActif(userDTO.isActif());
        
        dataStore.updateUser(existingUser);
        System.out.println("Utilisateur modifié: " + existingUser.getUsername());
        return convertToDTO(existingUser);
    }
    
    @Override
    public boolean supprimerUtilisateur(String userId) throws RemoteException {
        User user = dataStore.getUserById(userId);
        if (user == null) {
            return false;
        }
        dataStore.deleteUser(userId);
        System.out.println("Utilisateur désactivé: " + user.getUsername());
        return true;
    }
    
    @Override
    public UserDTO getUtilisateurById(String userId) throws RemoteException {
        User user = dataStore.getUserById(userId);
        return user != null ? convertToDTO(user) : null;
    }
    
    @Override
    public UserDTO getUtilisateurByUsername(String username) throws RemoteException {
        User user = dataStore.getUserByUsername(username);
        return user != null ?  convertToDTO(user) : null;
    }
    
    @Override
    public List<UserDTO> listerUtilisateurs() throws RemoteException {
        List<UserDTO> result = new ArrayList<>();
        for (User user : dataStore.getAllUsers()) {
            if (user.isActif()) {
                result. add(convertToDTO(user));
            }
        }
        return result;
    }
    
    @Override
    public List<UserDTO> listerUtilisateursParRole(Role role) throws RemoteException {
        List<UserDTO> result = new ArrayList<>();
        for (User user : dataStore.getUsersByRole(role)) {
            if (user.isActif()) {
                result.add(convertToDTO(user));
            }
        }
        return result;
    }
    
    @Override
    public List<UserDTO> listerUtilisateursParCentre(String centerId) throws RemoteException {
        List<UserDTO> result = new ArrayList<>();
        for (User user : dataStore.getUsersByCenterId(centerId)) {
            if (user.isActif()) {
                result.add(convertToDTO(user));
            }
        }
        return result;
    }
    
    @Override
    public boolean usernameExiste(String username) throws RemoteException {
        return dataStore. usernameExists(username);
    }
    
    @Override
    public void mettreAJourSolde(String clientId, double montant) throws RemoteException {
        User client = dataStore.getUserById(clientId);
        if (client != null && client.getRole() == Role.CLIENT) {
            client.ajouterSolde(montant);
            dataStore.updateUser(client);
            System.out.println("Solde mis à jour pour " + client.getUsername() + ": " + client.getSolde());
        }
    }
    
    @Override
    public void incrementerFidelite(String clientId, int points) throws RemoteException {
        User client = dataStore.getUserById(clientId);
        if (client != null && client.getRole() == Role.CLIENT) {
            client.incrementerFidelite(points);
            dataStore.updateUser(client);
            System.out.println("Fidélité mise à jour pour " + client.getUsername() + ": " + client.getScoreFidelite());
        }
    }
    
    @Override
    public boolean clientASoldeImpaye(String clientId) throws RemoteException {
        User client = dataStore.getUserById(clientId);
        if (client != null && client.getRole() == Role.CLIENT) {
            return client. getSolde() > 0;
        }
        return false;
    }
    
    // ============ Méthodes de conversion ============
    
    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setPassword(user.getPassword());
        dto.setNom(user. getNom());
        dto.setPrenom(user.getPrenom());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setCenterId(user.getCenterId());
        dto.setSolde(user.getSolde());
        dto.setScoreFidelite(user.getScoreFidelite());
        dto.setActif(user. isActif());
        dto.setDateCreation(user.getDateCreation());
        
        // Ajouter le nom du centre si disponible
        if (user. getCenterId() != null) {
            Center center = dataStore.getCenterById(user.getCenterId());
            if (center != null) {
                dto.setCenterNom(center.getNom());
            }
        }
        
        return dto;
    }
    
    private User convertToEntity(UserDTO dto) {
        User user = new User();
        if (dto.getId() != null) {
            user.setId(dto.getId());
        }
        user.setUsername(dto. getUsername());
        user.setPassword(dto.getPassword());
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setCenterId(dto.getCenterId());
        user.setSolde(dto.getSolde());
        user.setScoreFidelite(dto.getScoreFidelite());
        user.setActif(dto.isActif());
        return user;
    }
}