package servlets;

import dto.*;
import model.Role;
import services.*;
import utils.RMIClient;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet du tableau de bord - Redirige selon le rôle
 */
@WebServlet(urlPatterns = {"/dashboard", "/dashboard/*"})
public class DashboardServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        UserDTO currentUser = (UserDTO) session.getAttribute("currentUser");
        
        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            String jspPage;
            
            switch (currentUser.getRole()) {
                case SUPER_ADMIN:
                    prepareAdminDashboard(request);
                    jspPage = "/WEB-INF/jsp/dashboard/admin.jsp";
                    break;
                    
                case RESPONSABLE: 
                    prepareResponsableDashboard(request, currentUser);
                    jspPage = "/WEB-INF/jsp/dashboard/responsable.jsp";
                    break;
                    
                case EMPLOYE:
                    prepareEmployeDashboard(request, currentUser);
                    jspPage = "/WEB-INF/jsp/dashboard/employe.jsp";
                    break;
                    
                case CLIENT:
                    prepareClientDashboard(request, currentUser);
                    jspPage = "/WEB-INF/jsp/dashboard/client.jsp";
                    break;
                    
                default:
                    request.setAttribute("error", "Rôle non reconnu:  " + currentUser.getRole());
                    jspPage = "/WEB-INF/jsp/error.jsp";
            }
            
            request.getRequestDispatcher(jspPage).forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors du chargement du dashboard:  " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    private void prepareAdminDashboard(HttpServletRequest request) throws Exception {
        UserService userService = RMIClient.getUserService();
        CenterService centerService = RMIClient.getCenterService();
        WorkService workService = RMIClient.getWorkService();
        PaymentService paymentService = RMIClient.getPaymentService();
        
        // Statistiques globales
        List<UserDTO> users = userService.listerUtilisateurs();
        List<CenterDTO> centers = centerService.listerCentres();
        List<WorkDTO> works = workService.listerTravaux();
        List<PaymentDTO> payments = paymentService.listerPaiements();
        
        request.setAttribute("totalUsers", users != null ? users.size() : 0);
        request.setAttribute("totalCenters", centers != null ? centers.size() : 0);
        request.setAttribute("totalWorks", works != null ? works.size() : 0);
        request.setAttribute("totalPayments", payments != null ? payments.size() : 0);
        
        // Listes pour affichage
        request.setAttribute("users", users != null ? users : new ArrayList<>());
        request.setAttribute("centers", centers != null ? centers : new ArrayList<>());
        
        if (works != null && !works.isEmpty()) {
            request.setAttribute("recentWorks", works.size() > 10 ? works.subList(0, 10) : works);
        } else {
            request.setAttribute("recentWorks", new ArrayList<>());
        }
    }
    
    private void prepareResponsableDashboard(HttpServletRequest request, UserDTO currentUser) throws Exception {
        CenterService centerService = RMIClient.getCenterService();
        WorkService workService = RMIClient.getWorkService();
        PaymentService paymentService = RMIClient.getPaymentService();
        UserService userService = RMIClient.getUserService();
        
        // Récupérer le centre du responsable
        CenterDTO center = null;
        if (currentUser.getCenterId() != null) {
            center = centerService.getCentreById(currentUser.getCenterId());
        }
        request.setAttribute("center", center);
        
        // Initialiser les listes vides par défaut
        List<WorkDTO> works = new ArrayList<>();
        List<WorkDTO> worksNonValides = new ArrayList<>();
        DailyCashDTO caisse = null;
        List<UserDTO> employes = new ArrayList<>();
        
        if (center != null) {
            // Travaux du centre
            works = workService.listerTravauxParCentre(center.getId());
            if (works == null) works = new ArrayList<>();
            
            // Travaux non validés
            worksNonValides = workService.listerTravauxNonValides(center.getId());
            if (worksNonValides == null) worksNonValides = new ArrayList<>();
            
            // Caisse du jour
            try {
                caisse = paymentService.getCaisseJournaliereAujourdhui(center.getId());
            } catch (Exception e) {
                System.err.println("Erreur récupération caisse:  " + e.getMessage());
                // Créer une caisse vide
                caisse = new DailyCashDTO();
                caisse.setTotalGeneral(0);
                caisse.setNombrePaiements(0);
                caisse.setNombreTravauxTermines(0);
            }
            
            // Employés du centre
            employes = userService.listerUtilisateursParCentre(center.getId());
            if (employes == null) employes = new ArrayList<>();
        }
        
        request.setAttribute("works", works);
        request.setAttribute("worksNonValides", worksNonValides);
        request.setAttribute("caisse", caisse);
        request.setAttribute("employes", employes);
    }
    
    private void prepareEmployeDashboard(HttpServletRequest request, UserDTO currentUser) throws Exception {
        CenterService centerService = RMIClient.getCenterService();
        WorkService workService = RMIClient.getWorkService();
        UserService userService = RMIClient.getUserService();
        
        // Centre de l'employé
        CenterDTO center = null;
        if (currentUser.getCenterId() != null) {
            center = centerService.getCentreById(currentUser.getCenterId());
        }
        request.setAttribute("center", center);
        
        // Travaux de l'employé
        List<WorkDTO> mesTravaux = workService.listerTravauxParEmploye(currentUser.getId());
        request.setAttribute("mesTravaux", mesTravaux != null ? mesTravaux : new ArrayList<>());
        
        // Liste des clients
        List<UserDTO> clients = userService.listerUtilisateursParRole(Role.CLIENT);
        request.setAttribute("clients", clients != null ? clients : new ArrayList<>());
    }
    
    private void prepareClientDashboard(HttpServletRequest request, UserDTO currentUser) throws Exception {
        WorkService workService = RMIClient.getWorkService();
        PaymentService paymentService = RMIClient.getPaymentService();
        UserService userService = RMIClient.getUserService();
        
        // Rafraîchir les données du client
        UserDTO clientActuel = userService.getUtilisateurById(currentUser.getId());
        request.setAttribute("clientInfo", clientActuel != null ? clientActuel : currentUser);
        
        // Travaux du client
        List<WorkDTO> mesTravaux = workService.listerTravauxParClient(currentUser.getId());
        request.setAttribute("mesTravaux", mesTravaux != null ? mesTravaux : new ArrayList<>());
        
        // Historique des paiements
        List<PaymentDTO> mesPaiements = paymentService.getHistoriquePaiementsClient(currentUser.getId());
        request.setAttribute("mesPaiements", mesPaiements != null ?  mesPaiements : new ArrayList<>());
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}