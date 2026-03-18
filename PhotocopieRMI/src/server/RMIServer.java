package server;

import services.*;
import services.impl.*;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Serveur RMI - Point d'entrée pour démarrer tous les services
 * Compatible JDK 11 (pas de RMISecurityManager)
 */
public class RMIServer {
    
    public static final int RMI_PORT = 1099;
    public static final String USER_SERVICE = "UserService";
    public static final String CENTER_SERVICE = "CenterService";
    public static final String WORK_SERVICE = "WorkService";
    public static final String PAYMENT_SERVICE = "PaymentService";
    
    public static void main(String[] args) {
        try {
            System.out.println("╔══════════════════════════════════════════════════════════╗");
            System.out. println("║     SERVEUR RMI - GESTION CENTRES PHOTOCOPIE             ║");
            System.out.println("║                   Compatible JDK 11                       ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.println();
            
            // Créer le Registry RMI
            System.out.println("[1/5] Création du Registry RMI sur le port " + RMI_PORT + "...");
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            System.out.println("      ✓ Registry créé avec succès");
            
            // Créer et enregistrer le service Utilisateurs
            System.out.println("[2/5] Démarrage du service UserService...");
            UserService userService = new UserServiceImpl();
            registry.rebind(USER_SERVICE, userService);
            System.out.println("      ✓ UserService enregistré");
            
            // Créer et enregistrer le service Centres
            System.out.println("[3/5] Démarrage du service CenterService...");
            CenterService centerService = new CenterServiceImpl();
            registry.rebind(CENTER_SERVICE, centerService);
            System.out.println("      ✓ CenterService enregistré");
            
            // Créer et enregistrer le service Travaux
            System.out.println("[4/5] Démarrage du service WorkService...");
            WorkService workService = new WorkServiceImpl();
            registry.rebind(WORK_SERVICE, workService);
            System.out.println("      ✓ WorkService enregistré");
            
            // Créer et enregistrer le service Paiements
            System.out.println("[5/5] Démarrage du service PaymentService...");
            PaymentService paymentService = new PaymentServiceImpl();
            registry. rebind(PAYMENT_SERVICE, paymentService);
            System. out.println("      ✓ PaymentService enregistré");
            
            System.out.println();
            System.out.println("╔══════════════════════════════════════════════════════════╗");
            System.out.println("║            SERVEUR RMI DÉMARRÉ AVEC SUCCÈS               ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out. println("║  Services disponibles sur:  rmi://localhost:" + RMI_PORT + "          ║");
            System.out.println("║                                                          ║");
            System.out.println("║  • " + USER_SERVICE + "                                       ║");
            System.out.println("║  • " + CENTER_SERVICE + "                                     ║");
            System.out.println("║  • " + WORK_SERVICE + "                                       ║");
            System. out.println("║  • " + PAYMENT_SERVICE + "                                    ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out. println("║  Comptes de test:                                         ║");
            System.out.println("║  • Admin:        admin / admin123                         ║");
            System.out.println("║  • Responsable: resp1 / resp123                          ║");
            System.out.println("║  • Employé:     emp1 / emp123                            ║");
            System.out.println("║  • Client:      client1 / client123                      ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out. println("║  Appuyez sur Ctrl+C pour arrêter le serveur              ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            
            // Garder le serveur en vie
            Thread. currentThread().join();
            
        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur RMI:  " + e.getMessage());
            e.printStackTrace();
        }
    }
}