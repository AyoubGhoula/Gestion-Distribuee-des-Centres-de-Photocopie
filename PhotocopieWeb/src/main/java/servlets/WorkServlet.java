package servlets;

import dto.*;
import model.*;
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
 * Servlet de gestion des travaux
 */
@WebServlet(urlPatterns = {"/works", "/works/*"})
public class WorkServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                listWorks(request, response);
            } else if (pathInfo.equals("/create-simple")) {
                showCreateSimpleForm(request, response);
            } else if (pathInfo.equals("/create-composite")) {
                showCreateCompositeForm(request, response);
            } else if (pathInfo.startsWith("/view/")) {
                String workId = pathInfo.substring(6);
                viewWork(request, response, workId);
            } else if (pathInfo.startsWith("/validate/")) {
                String workId = pathInfo.substring(10);
                validateWork(request, response, workId);
            } else if (pathInfo.startsWith("/delete/")) {
                String workId = pathInfo.substring(8);
                deleteWork(request, response, workId);
            } else if (pathInfo.equals("/my-works")) {
                listMyWorks(request, response);
            } else if (pathInfo.equals("/pending")) {
                listPendingWorks(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo != null && pathInfo.equals("/create-simple")) {
                createSimpleWork(request, response);
            } else if (pathInfo != null && pathInfo.equals("/create-composite")) {
                createCompositeWork(request, response);
            } else if (pathInfo != null && pathInfo.startsWith("/add-line/")) {
                String workId = pathInfo.substring(10);
                addLineToWork(request, response, workId);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    private void listWorks(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        
        List<WorkDTO> works;
        
        if (currentUser.getRole() == Role.SUPER_ADMIN) {
            works = workService.listerTravaux();
        } else if (currentUser.getCenterId() != null) {
            works = workService.listerTravauxParCentre(currentUser.getCenterId());
        } else {
            works = new ArrayList<>();
        }
        
        request.setAttribute("works", works);
        request.getRequestDispatcher("/WEB-INF/jsp/works/list.jsp").forward(request, response);
    }
    
    private void listMyWorks(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        
        List<WorkDTO> works;
        
        if (currentUser.getRole() == Role.CLIENT) {
            works = workService.listerTravauxParClient(currentUser.getId());
        } else if (currentUser.getRole() == Role.EMPLOYE) {
            works = workService.listerTravauxParEmploye(currentUser.getId());
        } else {
            works = new ArrayList<>();
        }
        
        request.setAttribute("works", works);
        request.setAttribute("title", "Mes Travaux");
        request.getRequestDispatcher("/WEB-INF/jsp/works/list.jsp").forward(request, response);
    }
    
    private void listPendingWorks(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        
        List<WorkDTO> works;
        
        if (currentUser.getCenterId() != null) {
            works = workService.listerTravauxNonValides(currentUser.getCenterId());
        } else {
            works = new ArrayList<>();
        }
        
        request.setAttribute("works", works);
        request.setAttribute("title", "Travaux à Valider");
        request.getRequestDispatcher("/WEB-INF/jsp/works/list.jsp").forward(request, response);
    }
    
    private void showCreateSimpleForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        UserService userService = RMIClient.getUserService();
        CenterService centerService = RMIClient.getCenterService();
        
        // Vérifier que l'utilisateur a un centre assigné
        if (currentUser.getCenterId() == null) {
            request.setAttribute("error", "Vous n'êtes assigné à aucun centre. Contactez l'administrateur.");
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
            return;
        }
        
        List<UserDTO> clients = userService.listerUtilisateursParRole(Role.CLIENT);
        request.setAttribute("clients", clients);
        request.setAttribute("typesTravail", TypeTravail.values());
        request.setAttribute("priorites", Priority.values());
        
        CenterDTO center = centerService.getCentreById(currentUser.getCenterId());
        request.setAttribute("center", center);
        
        request.getRequestDispatcher("/WEB-INF/jsp/works/create-simple.jsp").forward(request, response);
    }
    
    private void showCreateCompositeForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        UserService userService = RMIClient.getUserService();
        CenterService centerService = RMIClient.getCenterService();
        
        // Vérifier que l'utilisateur a un centre assigné
        if (currentUser.getCenterId() == null) {
            request.setAttribute("error", "Vous n'êtes assigné à aucun centre.Contactez l'administrateur.");
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
            return;
        }
        
        List<UserDTO> clients = userService.listerUtilisateursParRole(Role.CLIENT);
        request.setAttribute("clients", clients);
        request.setAttribute("typesTravail", TypeTravail.values());
        request.setAttribute("priorites", Priority.values());
        
        CenterDTO center = centerService.getCentreById(currentUser.getCenterId());
        request.setAttribute("center", center);
        
        request.getRequestDispatcher("/WEB-INF/jsp/works/create-composite.jsp").forward(request, response);
    }
    
    private void viewWork(HttpServletRequest request, HttpServletResponse response, String workId)
            throws Exception, ServletException, IOException {
        
        WorkService workService = RMIClient.getWorkService();
        PaymentService paymentService = RMIClient.getPaymentService();
        
        WorkDTO work = workService.getTravailById(workId);
        if (work == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Travail non trouvé");
            return;
        }
        
        List<PaymentDTO> payments = paymentService.listerPaiementsParTravail(workId);
        
        request.setAttribute("work", work);
        request.setAttribute("payments", payments);
        request.setAttribute("modesPaiement", ModePaiement.values());
        request.getRequestDispatcher("/WEB-INF/jsp/works/details.jsp").forward(request, response);
    }
    
    private void createSimpleWork(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException, ServletException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        CenterService centerService = RMIClient.getCenterService();
        
        // Vérifier que l'utilisateur a un centre assigné
        if (currentUser.getCenterId() == null) {
            request.setAttribute("error", "Vous n'êtes assigné à aucun centre. Impossible de créer un travail.");
            showCreateSimpleForm(request, response);
            return;
        }
        
        String clientId = request.getParameter("clientId");
        
        // Vérifier si le client peut créer un travail
        if (!workService.clientPeutCreerTravail(clientId)) {
            request.setAttribute("error", "Ce client a un solde impayé.Impossible de créer un nouveau travail.");
            showCreateSimpleForm(request, response);
            return;
        }
        
        // Créer le DTO du travail
        WorkDTO workDTO = new WorkDTO();
        workDTO.setClientId(clientId);
        workDTO.setCenterId(currentUser.getCenterId());
        workDTO.setEmployeId(currentUser.getId());
        workDTO.setCommentaire(request.getParameter("commentaire"));
        
        String prioriteGlobale = request.getParameter("prioriteGlobale");
        workDTO.setPrioriteGlobale(prioriteGlobale != null && !prioriteGlobale.isEmpty() 
                ? Priority.valueOf(prioriteGlobale) : Priority.STANDARD);
        
        // Créer la ligne
        WorkLineDTO ligneDTO = new WorkLineDTO();
        ligneDTO.setTypeTravail(TypeTravail.valueOf(request.getParameter("typeTravail")));
        ligneDTO.setQuantite(Integer.parseInt(request.getParameter("quantite")));
        ligneDTO.setDescription(request.getParameter("description"));
        
        String priorite = request.getParameter("priorite");
        ligneDTO.setPriorite(priorite != null && ! priorite.isEmpty() 
                ? Priority.valueOf(priorite) : Priority.STANDARD);
        
        // Obtenir le tarif du centre
        CenterDTO center = centerService.getCentreById(currentUser.getCenterId());
        if (center != null) {
            double tarif = getTarifForType(center, ligneDTO.getTypeTravail());
            ligneDTO.setTarifUnitaire(tarif);
        } else {
            // Utiliser le tarif par défaut si le centre n'est pas trouvé
            ligneDTO.setTarifUnitaire(ligneDTO.getTypeTravail().getTarifDefaut());
        }
        
        // Créer le travail via RMI
        WorkDTO createdWork = workService.creerTravailSimple(workDTO, ligneDTO);
        
        request.getSession().setAttribute("success", "Travail créé avec succès:  " + createdWork.getNumero());
        response.sendRedirect(request.getContextPath() + "/works/view/" + createdWork.getId());
    }
    
    private void createCompositeWork(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException, ServletException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        CenterService centerService = RMIClient.getCenterService();
        
        // Vérifier que l'utilisateur a un centre assigné
        if (currentUser.getCenterId() == null) {
            request.setAttribute("error", "Vous n'êtes assigné à aucun centre.Impossible de créer un travail.");
            showCreateCompositeForm(request, response);
            return;
        }
        
        String clientId = request.getParameter("clientId");
        
        // Vérifier si le client peut créer un travail
        if (!workService.clientPeutCreerTravail(clientId)) {
            request.setAttribute("error", "Ce client a un solde impayé.Impossible de créer un nouveau travail.");
            showCreateCompositeForm(request, response);
            return;
        }
        
        // Créer le DTO du travail
        WorkDTO workDTO = new WorkDTO();
        workDTO.setClientId(clientId);
        workDTO.setCenterId(currentUser.getCenterId());
        workDTO.setEmployeId(currentUser.getId());
        workDTO.setCommentaire(request.getParameter("commentaire"));
        workDTO.setPrioriteGlobale(Priority.STANDARD);
        
        // Récupérer les lignes
        String[] types = request.getParameterValues("typeTravail[]");
        String[] quantites = request.getParameterValues("quantite[]");
        String[] priorites = request.getParameterValues("priorite[]");
        String[] descriptions = request.getParameterValues("description[]");
        
        if (types == null || types.length == 0) {
            request.setAttribute("error", "Au moins une ligne est requise");
            showCreateCompositeForm(request, response);
            return;
        }
        
        CenterDTO center = centerService.getCentreById(currentUser.getCenterId());
        List<WorkLineDTO> lignes = new ArrayList<>();
        
        for (int i = 0; i < types.length; i++) {
            WorkLineDTO ligne = new WorkLineDTO();
            ligne.setTypeTravail(TypeTravail.valueOf(types[i]));
            ligne.setQuantite(Integer.parseInt(quantites[i]));
            ligne.setPriorite(Priority.valueOf(priorites[i]));
            ligne.setDescription(descriptions != null && i < descriptions.length ? descriptions[i] : "");
            
            if (center != null) {
                ligne.setTarifUnitaire(getTarifForType(center, ligne.getTypeTravail()));
            } else {
                ligne.setTarifUnitaire(ligne.getTypeTravail().getTarifDefaut());
            }
            lignes.add(ligne);
        }
        
        // Créer le travail composite via RMI
        WorkDTO createdWork = workService.creerTravailComposite(workDTO, lignes);
        
        request.getSession().setAttribute("success", "Travail composite créé avec succès: " + createdWork.getNumero());
        response.sendRedirect(request.getContextPath() + "/works/view/" + createdWork.getId());
    }
    
    private void addLineToWork(HttpServletRequest request, HttpServletResponse response, String workId)
            throws Exception, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        CenterService centerService = RMIClient.getCenterService();
        
        CenterDTO center = null;
        if (currentUser.getCenterId() != null) {
            center = centerService.getCentreById(currentUser.getCenterId());
        }
        
        WorkLineDTO ligneDTO = new WorkLineDTO();
        ligneDTO.setTypeTravail(TypeTravail.valueOf(request.getParameter("typeTravail")));
        ligneDTO.setQuantite(Integer.parseInt(request.getParameter("quantite")));
        ligneDTO.setPriorite(Priority.valueOf(request.getParameter("priorite")));
        ligneDTO.setDescription(request.getParameter("description"));
        
        if (center != null) {
            ligneDTO.setTarifUnitaire(getTarifForType(center, ligneDTO.getTypeTravail()));
        } else {
            ligneDTO.setTarifUnitaire(ligneDTO.getTypeTravail().getTarifDefaut());
        }
        
        workService.ajouterLigne(workId, ligneDTO);
        
        request.getSession().setAttribute("success", "Ligne ajoutée avec succès");
        response.sendRedirect(request.getContextPath() + "/works/view/" + workId);
    }
    
    private void validateWork(HttpServletRequest request, HttpServletResponse response, String workId)
            throws Exception, IOException {
        
        WorkService workService = RMIClient.getWorkService();
        workService.validerTravail(workId);
        
        request.getSession().setAttribute("success", "Travail validé avec succès");
        response.sendRedirect(request.getContextPath() + "/works/view/" + workId);
    }
    
    private void deleteWork(HttpServletRequest request, HttpServletResponse response, String workId)
            throws Exception, IOException {
        
        WorkService workService = RMIClient.getWorkService();
        workService.supprimerTravail(workId);
        
        request.getSession().setAttribute("success", "Travail supprimé avec succès");
        response.sendRedirect(request.getContextPath() + "/works");
    }
    
    private double getTarifForType(CenterDTO center, TypeTravail type) {
        if (center == null || type == null) {
            return type != null ? type.getTarifDefaut() : 0.0;
        }
        switch (type) {
            case COPIE_NB:  return center.getTarifCopieNB();
            case COPIE_COULEUR: return center.getTarifCopieCouleur();
            case IMPRESSION: return center.getTarifImpression();
            case RELIURE: return center.getTarifReliure();
            case PLASTIFICATION: return center.getTarifPlastification();
            default: return type.getTarifDefaut();
        }
    }
}