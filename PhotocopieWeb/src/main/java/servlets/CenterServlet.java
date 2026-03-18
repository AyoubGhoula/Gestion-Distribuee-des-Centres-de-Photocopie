package servlets;

import dto.CenterDTO;
import dto.UserDTO;
import model.Role;
import services.CenterService;
import services.UserService;
import utils.RMIClient;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet de gestion des centres (CRUD)
 */
@WebServlet(urlPatterns = {"/centers", "/centers/*"})
public class CenterServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                listCenters(request, response);
            } else if (pathInfo.equals("/create")) {
                showCreateForm(request, response);
            } else if (pathInfo.startsWith("/edit/")) {
                String centerId = pathInfo.substring(6);
                showEditForm(request, response, centerId);
            } else if (pathInfo.startsWith("/view/")) {
                String centerId = pathInfo.substring(6);
                viewCenter(request, response, centerId);
            } else if (pathInfo.startsWith("/delete/")) {
                String centerId = pathInfo.substring(8);
                deleteCenter(request, response, centerId);
            } else if (pathInfo.equals("/tarifs")) {
                showTarifsForm(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo != null && pathInfo.equals("/create")) {
                createCenter(request, response);
            } else if (pathInfo != null && pathInfo.startsWith("/edit/")) {
                String centerId = pathInfo.substring(6);
                updateCenter(request, response, centerId);
            } else if (pathInfo != null && pathInfo.equals("/assign-responsable")) {
                assignResponsable(request, response);
            } else if (pathInfo != null && pathInfo.equals("/update-tarifs")) {
                updateTarifs(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    private void listCenters(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        CenterService centerService = RMIClient.getCenterService();
        List<CenterDTO> centers = centerService.listerCentres();
        
        request.setAttribute("centers", centers);
        request.getRequestDispatcher("/WEB-INF/jsp/centers/list.jsp").forward(request, response);
    }
    
    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserService userService = RMIClient.getUserService();
        List<UserDTO> responsables = userService.listerUtilisateursParRole(Role.RESPONSABLE);
        
        request.setAttribute("responsables", responsables);
        request.getRequestDispatcher("/WEB-INF/jsp/centers/create.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response, String centerId)
            throws Exception, ServletException, IOException {
        
        CenterService centerService = RMIClient.getCenterService();
        UserService userService = RMIClient.getUserService();
        
        CenterDTO center = centerService.getCentreById(centerId);
        if (center == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Centre non trouvé");
            return;
        }
        
        List<UserDTO> responsables = userService.listerUtilisateursParRole(Role.RESPONSABLE);
        
        request.setAttribute("center", center);
        request.setAttribute("responsables", responsables);
        request.getRequestDispatcher("/WEB-INF/jsp/centers/edit.jsp").forward(request, response);
    }
    
    private void viewCenter(HttpServletRequest request, HttpServletResponse response, String centerId)
            throws Exception, ServletException, IOException {
        
        CenterService centerService = RMIClient.getCenterService();
        UserService userService = RMIClient.getUserService();
        
        CenterDTO center = centerService.getCentreById(centerId);
        if (center == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Centre non trouvé");
            return;
        }
        
        List<UserDTO> employes = userService.listerUtilisateursParCentre(centerId);
        
        request.setAttribute("center", center);
        request.setAttribute("employes", employes);
        request.getRequestDispatcher("/WEB-INF/jsp/centers/details.jsp").forward(request, response);
    }
    
    private void createCenter(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException, ServletException {
        
        CenterDTO centerDTO = new CenterDTO();
        centerDTO.setNom(request.getParameter("nom"));
        centerDTO.setAdresse(request.getParameter("adresse"));
        centerDTO.setTelephone(request.getParameter("telephone"));
        centerDTO.setActif(true);
        
        // Tarifs par défaut
        centerDTO.setTarifCopieNB(parseDouble(request.getParameter("tarifCopieNB"), 0.10));
        centerDTO.setTarifCopieCouleur(parseDouble(request.getParameter("tarifCopieCouleur"), 0.50));
        centerDTO.setTarifImpression(parseDouble(request.getParameter("tarifImpression"), 0.15));
        centerDTO.setTarifReliure(parseDouble(request.getParameter("tarifReliure"), 2.00));
        centerDTO.setTarifPlastification(parseDouble(request.getParameter("tarifPlastification"), 1.50));
        
        // Validation
        if (centerDTO.getNom() == null || centerDTO.getNom().trim().isEmpty()) {
            request.setAttribute("error", "Le nom du centre est obligatoire");
            showCreateForm(request, response);
            return;
        }
        
        CenterService centerService = RMIClient.getCenterService();
        CenterDTO createdCenter = centerService.creerCentre(centerDTO);
        
        // Assigner un responsable si sélectionné
        String responsableId = request.getParameter("responsableId");
        if (responsableId != null && ! responsableId.isEmpty()) {
            centerService.assignerResponsable(createdCenter.getId(), responsableId);
        }
        
        request.getSession().setAttribute("success", "Centre créé avec succès");
        response.sendRedirect(request.getContextPath() + "/centers");
    }
    
    private void updateCenter(HttpServletRequest request, HttpServletResponse response, String centerId)
            throws Exception, IOException, ServletException {
        
        CenterService centerService = RMIClient.getCenterService();
        CenterDTO existingCenter = centerService.getCentreById(centerId);
        
        if (existingCenter == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Centre non trouvé");
            return;
        }
        
        existingCenter.setNom(request.getParameter("nom"));
        existingCenter.setAdresse(request.getParameter("adresse"));
        existingCenter.setTelephone(request.getParameter("telephone"));
        
        String actif = request.getParameter("actif");
        existingCenter.setActif("on".equals(actif) || "true".equals(actif));
        
        centerService.modifierCentre(existingCenter);
        
        // Assigner un responsable si changé
        String responsableId = request.getParameter("responsableId");
        if (responsableId != null && !responsableId.isEmpty()) {
            centerService.assignerResponsable(centerId, responsableId);
        }
        
        request.getSession().setAttribute("success", "Centre modifié avec succès");
        response.sendRedirect(request.getContextPath() + "/centers");
    }
    
    private void deleteCenter(HttpServletRequest request, HttpServletResponse response, String centerId)
            throws Exception, IOException {
        
        CenterService centerService = RMIClient.getCenterService();
        centerService.supprimerCentre(centerId);
        
        request.getSession().setAttribute("success", "Centre supprimé avec succès");
        response.sendRedirect(request.getContextPath() + "/centers");
    }
    
    private void showTarifsForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        CenterService centerService = RMIClient.getCenterService();
        
        CenterDTO center = centerService.getCentreById(currentUser.getCenterId());
        request.setAttribute("center", center);
        request.getRequestDispatcher("/WEB-INF/jsp/centers/tarifs.jsp").forward(request, response);
    }
    
    private void assignResponsable(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException {
        
        String centerId = request.getParameter("centerId");
        String responsableId = request.getParameter("responsableId");
        
        CenterService centerService = RMIClient.getCenterService();
        centerService.assignerResponsable(centerId, responsableId);
        
        request.getSession().setAttribute("success", "Responsable assigné avec succès");
        response.sendRedirect(request.getContextPath() + "/centers/view/" + centerId);
    }
    
    private void updateTarifs(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException {
        
        String centerId = request.getParameter("centerId");
        
        double tarifCopieNB = parseDouble(request.getParameter("tarifCopieNB"), 0.10);
        double tarifCopieCouleur = parseDouble(request.getParameter("tarifCopieCouleur"), 0.50);
        double tarifImpression = parseDouble(request.getParameter("tarifImpression"), 0.15);
        double tarifReliure = parseDouble(request.getParameter("tarifReliure"), 2.00);
        double tarifPlastification = parseDouble(request.getParameter("tarifPlastification"), 1.50);
        
        CenterService centerService = RMIClient.getCenterService();
        centerService.mettreAJourTarifs(centerId, tarifCopieNB, tarifCopieCouleur, 
                                        tarifImpression, tarifReliure, tarifPlastification);
        
        request.getSession().setAttribute("success", "Tarifs mis à jour avec succès");
        response.sendRedirect(request.getContextPath() + "/centers/view/" + centerId);
    }
    
    private double parseDouble(String value, double defaultValue) {
        try {
            return value != null && !value.isEmpty() ? Double.parseDouble(value) : defaultValue;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
