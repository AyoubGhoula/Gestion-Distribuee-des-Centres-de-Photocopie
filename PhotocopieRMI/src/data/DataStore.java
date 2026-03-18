package data;

import model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Stockage en mémoire - Simule une base de données
 * Singleton thread-safe
 */
public class DataStore {
    
    private static DataStore instance;
    
    // Collections pour stocker les données
    private final Map<String, User> users;
    private final Map<String, Center> centers;
    private final Map<String, Work> works;
    private final Map<String, Payment> payments;
    
    private DataStore() {
        this.users = new ConcurrentHashMap<>();
        this.centers = new ConcurrentHashMap<>();
        this.works = new ConcurrentHashMap<>();
        this.payments = new ConcurrentHashMap<>();
        
        // Initialiser avec des données de test
        initialiserDonneesTest();
    }
    
    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }
    
    /**
     * Initialise des données de test
     */
    private void initialiserDonneesTest() {
        // Créer le Super Admin
        User admin = new User("admin", "admin123", "Admin", "Super", 
                              "admin@photocopie.com", Role.SUPER_ADMIN);
        users.put(admin.getId(), admin);
        
        // Créer un centre
        Center centre1 = new Center("Centre Paris", "123 Rue de Paris", "0123456789");
        centers.put(centre1.getId(), centre1);
        
        // Créer un responsable
        User responsable = new User("resp1", "resp123", "Dupont", "Jean", 
                                    "jean. dupont@photocopie.com", Role.RESPONSABLE);
        responsable.setCenterId(centre1.getId());
        users.put(responsable.getId(), responsable);
        centre1.setResponsableId(responsable.getId());
        
        // Créer un employé
        User employe = new User("emp1", "emp123", "Martin", "Marie", 
                                "marie.martin@photocopie.com", Role.EMPLOYE);
        employe.setCenterId(centre1.getId());
        users.put(employe.getId(), employe);
        
        // Créer un client
        User client = new User("client1", "client123", "Bernard", "Pierre", 
                               "pierre.bernard@email.com", Role.CLIENT);
        users.put(client.getId(), client);
        
        // Créer un second centre
        Center centre2 = new Center("Centre Lyon", "456 Avenue de Lyon", "0987654321");
        centers.put(centre2.getId(), centre2);
        
        System.out.println("=== Données de test initialisées ===");
        System.out.println("Admin:  admin / admin123");
        System.out.println("Responsable: resp1 / resp123");
        System.out.println("Employé: emp1 / emp123");
        System.out.println("Client: client1 / client123");
        System.out. println("===================================");
    }
    
    // ============ USERS ============
    
    public void addUser(User user) {
        users.put(user.getId(), user);
    }
    
    public User getUserById(String id) {
        return users.get(id);
    }
    
    public User getUserByUsername(String username) {
        return users.values().stream()
                . filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public List<User> getUsersByRole(Role role) {
        List<User> result = new ArrayList<>();
        for (User u : users.values()) {
            if (u.getRole() == role) {
                result.add(u);
            }
        }
        return result;
    }
    
    public List<User> getUsersByCenterId(String centerId) {
        List<User> result = new ArrayList<>();
        for (User u : users.values()) {
            if (centerId.equals(u.getCenterId())) {
                result. add(u);
            }
        }
        return result;
    }
    
    public void updateUser(User user) {
        users.put(user.getId(), user);
    }
    
    public void deleteUser(String id) {
        User user = users.get(id);
        if (user != null) {
            user.setActif(false);
        }
    }
    
    public boolean usernameExists(String username) {
        return users.values().stream()
                .anyMatch(u -> u.getUsername().equals(username));
    }
    
    // ============ CENTERS ============
    
    public void addCenter(Center center) {
        centers.put(center.getId(), center);
    }
    
    public Center getCenterById(String id) {
        return centers. get(id);
    }
    
    public List<Center> getAllCenters() {
        return new ArrayList<>(centers.values());
    }
    
    public List<Center> getActiveCenters() {
        List<Center> result = new ArrayList<>();
        for (Center c : centers.values()) {
            if (c.isActif()) {
                result. add(c);
            }
        }
        return result;
    }
    
    public Center getCenterByResponsableId(String responsableId) {
        return centers.values().stream()
                .filter(c -> responsableId.equals(c.getResponsableId()))
                .findFirst()
                .orElse(null);
    }
    
    public void updateCenter(Center center) {
        centers.put(center.getId(), center);
    }
    
    public void deleteCenter(String id) {
        Center center = centers.get(id);
        if (center != null) {
            center. setActif(false);
        }
    }
    
    // ============ WORKS ============
    
    public void addWork(Work work) {
        works.put(work.getId(), work);
    }
    
    public Work getWorkById(String id) {
        return works.get(id);
    }
    
    public Work getWorkByNumero(String numero) {
        return works.values().stream()
                .filter(w -> w.getNumero().equals(numero))
                .findFirst()
                .orElse(null);
    }
    
    public List<Work> getAllWorks() {
        return new ArrayList<>(works.values());
    }
    
    public List<Work> getWorksByClientId(String clientId) {
        List<Work> result = new ArrayList<>();
        for (Work w : works.values()) {
            if (clientId.equals(w.getClientId())) {
                result. add(w);
            }
        }
        return result;
    }
    
    public List<Work> getWorksByCenterId(String centerId) {
        List<Work> result = new ArrayList<>();
        for (Work w : works.values()) {
            if (centerId.equals(w.getCenterId())) {
                result.add(w);
            }
        }
        return result;
    }
    
    public List<Work> getWorksByState(WorkState state) {
        List<Work> result = new ArrayList<>();
        for (Work w :  works.values()) {
            if (w.getEtat() == state) {
                result.add(w);
            }
        }
        return result;
    }
    
    public List<Work> getWorksByEmployeId(String employeId) {
        List<Work> result = new ArrayList<>();
        for (Work w : works.values()) {
            if (employeId.equals(w.getEmployeId())) {
                result.add(w);
            }
        }
        return result;
    }
    
    public void updateWork(Work work) {
        works.put(work.getId(), work);
    }
    
    public void deleteWork(String id) {
        works.remove(id);
    }
    
    // ============ PAYMENTS ============
    
    public void addPayment(Payment payment) {
        payments.put(payment.getId(), payment);
    }
    
    public Payment getPaymentById(String id) {
        return payments.get(id);
    }
    
    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }
    
    public List<Payment> getPaymentsByWorkId(String workId) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments.values()) {
            if (workId.equals(p.getWorkId())) {
                result.add(p);
            }
        }
        return result;
    }
    
    public List<Payment> getPaymentsByClientId(String clientId) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments.values()) {
            if (clientId.equals(p.getClientId())) {
                result.add(p);
            }
        }
        return result;
    }
    
    public List<Payment> getPaymentsByCenterId(String centerId) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments.values()) {
            if (centerId.equals(p.getCenterId())) {
                result.add(p);
            }
        }
        return result;
    }
    
    public List<Payment> getPaymentsByDate(java.time.LocalDate date) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments.values()) {
            if (date.equals(p.getDateJournee())) {
                result.add(p);
            }
        }
        return result;
    }
    
    public List<Payment> getPaymentsByCenterAndDate(String centerId, java.time.LocalDate date) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments.values()) {
            if (centerId.equals(p.getCenterId()) && date.equals(p.getDateJournee())) {
                result.add(p);
            }
        }
        return result;
    }
    
    public void updatePayment(Payment payment) {
        payments.put(payment. getId(), payment);
    }
}