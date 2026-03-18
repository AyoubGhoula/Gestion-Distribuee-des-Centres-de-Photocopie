package utils;

import services.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Client RMI - Utilitaire pour obtenir les services RMI
 * À utiliser dans les Servlets
 */
public class RMIClient {
    
    private static final String RMI_HOST = "localhost";
    private static final int RMI_PORT = 1099;
    
    private static final String USER_SERVICE = "UserService";
    private static final String CENTER_SERVICE = "CenterService";
    private static final String WORK_SERVICE = "WorkService";
    private static final String PAYMENT_SERVICE = "PaymentService";
    
    private static Registry registry;
    
    /**
     * Obtient le Registry RMI
     */
    
    private static Registry getRegistry() throws Exception {
        if (registry == null) {
            registry = LocateRegistry.getRegistry(RMI_HOST, RMI_PORT);
        }
        return registry;
    }
    
    /**
     * Réinitialise la connexion au Registry (en cas d'erreur)
     */
    public static void resetRegistry() {
        registry = null;
    }
    
    /**
     * Obtient le service de gestion des utilisateurs
     */
    public static UserService getUserService() throws Exception {
        return (UserService) getRegistry().lookup(USER_SERVICE);
    }
    
    /**
     * Obtient le service de gestion des centres
     */
    public static CenterService getCenterService() throws Exception {
        return (CenterService) getRegistry().lookup(CENTER_SERVICE);
    }
    
    /**
     * Obtient le service de gestion des travaux
     */
    public static WorkService getWorkService() throws Exception {
        return (WorkService) getRegistry().lookup(WORK_SERVICE);
    }
    
    /**
     * Obtient le service de gestion des paiements
     */
    public static PaymentService getPaymentService() throws Exception {
        return (PaymentService) getRegistry().lookup(PAYMENT_SERVICE);
    }
    
    /**
     * Teste la connexion au serveur RMI
     */
    public static boolean testConnection() {
        try {
            getRegistry().list();
            return true;
        } catch (Exception e) {
            resetRegistry();
            return false;
        }
    }
}