package servlets;

import dto.UserDTO;
import dto.CenterDTO;
import model.Role;
import services.UserService;
import services.CenterService;
import utils.RMIClient;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Servlet de gestion des utilisateurs (CRUD)
 */
@WebServlet(urlPatterns = {"/users", "/users/*"})
public class UserServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Liste des utilisateurs
                listUsers(request, response);
            } else if (pathInfo.equals("/create")) {
                // Formulaire de création
                showCreateForm(request, response);
            } else if (pathInfo.startsWith("/edit/")) {
                // Formulaire d'édition
                String userId = pathInfo.substring(6);
                showEditForm(request, response, userId);
            } else if (pathInfo.startsWith("/view/")) {
                // Détails d'un utilisateur
                String userId = pathInfo.substring(6);
                viewUser(request, response, userId);
            } else if (pathInfo.startsWith("/delete/")) {
                // Suppression
                String userId = pathInfo.substring(8);
                deleteUser(request, response, userId);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur:  " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo != null && pathInfo.equals("/create")) {
                createUser(request, response);
            } else if (pathInfo != null && pathInfo.startsWith("/edit/")) {
                String userId = pathInfo.substring(6);
                updateUser(request, response, userId);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    private void listUsers(HttpServletRequest request, HttpServletResponse response) 
            throws Exception, ServletException, IOException {
        
        UserService userService = RMIClient.getUserService();
        List<UserDTO> users = userService.listerUtilisateurs();
        
        request.setAttribute("users", users);
        request.getRequestDispatcher("/WEB-INF/jsp/users/list.jsp").forward(request, response);
    }
    
    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        CenterService centerService = RMIClient.getCenterService();
        List<CenterDTO> centers = centerService.listerCentres();
        
        request.setAttribute("centers", centers);
        request.setAttribute("roles", Role.values());
        request.getRequestDispatcher("/WEB-INF/jsp/users/create.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response, String userId)
            throws Exception, ServletException, IOException {
        
        UserService userService = RMIClient.getUserService();
        CenterService centerService = RMIClient.getCenterService();
        
        UserDTO user = userService.getUtilisateurById(userId);
        if (user == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Utilisateur non trouvé");
            return;
        }
        
        List<CenterDTO> centers = centerService.listerCentres();
        
        request.setAttribute("user", user);
        request.setAttribute("centers", centers);
        request.setAttribute("roles", Role.values());
        request.getRequestDispatcher("/WEB-INF/jsp/users/edit.jsp").forward(request, response);
    }
    
    private void viewUser(HttpServletRequest request, HttpServletResponse response, String userId)
            throws Exception, ServletException, IOException {
        
        UserService userService = RMIClient.getUserService();
        UserDTO user = userService.getUtilisateurById(userId);
        
        if (user == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Utilisateur non trouvé");
            return;
        }
        
        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/jsp/users/view.jsp").forward(request, response);
    }
    
    private void createUser(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername(request.getParameter("username"));
        userDTO.setPassword(request.getParameter("password"));
        userDTO.setNom(request.getParameter("nom"));
        userDTO.setPrenom(request.getParameter("prenom"));
        userDTO.setEmail(request.getParameter("email"));
        userDTO.setRole(Role.valueOf(request.getParameter("role")));
        userDTO.setActif(true);
        
        String centerId = request.getParameter("centerId");
        if (centerId != null && !centerId.isEmpty()) {
            userDTO.setCenterId(centerId);
        }
        
        // Validation
        if (userDTO.getUsername() == null || userDTO.getUsername().trim().isEmpty()) {
            request.setAttribute("error", "Le nom d'utilisateur est obligatoire");
            showCreateForm(request, response);
            return;
        }
        
        UserService userService = RMIClient.getUserService();
        
        // Vérifier si le username existe
        if (userService.usernameExiste(userDTO.getUsername())) {
            request.setAttribute("error", "Ce nom d'utilisateur existe déjà");
            showCreateForm(request, response);
            return;
        }
        
        userService.creerUtilisateur(userDTO);
        
        request.getSession().setAttribute("success", "Utilisateur créé avec succès");
        response.sendRedirect(request.getContextPath() + "/users");
    }
    
    private void updateUser(HttpServletRequest request, HttpServletResponse response, String userId)
            throws Exception, ServletException, IOException {
        
        UserService userService = RMIClient.getUserService();
        UserDTO existingUser = userService.getUtilisateurById(userId);
        
        if (existingUser == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Utilisateur non trouvé");
            return;
        }
        
        existingUser.setUsername(request.getParameter("username"));
        String password = request.getParameter("password");
        if (password != null && !password.isEmpty()) {
            existingUser.setPassword(password);
        }
        existingUser.setNom(request.getParameter("nom"));
        existingUser.setPrenom(request.getParameter("prenom"));
        existingUser.setEmail(request.getParameter("email"));
        existingUser.setRole(Role.valueOf(request.getParameter("role")));
        
        String centerId = request.getParameter("centerId");
        existingUser.setCenterId(centerId != null && !centerId.isEmpty() ? centerId : null);
        
        String actif = request.getParameter("actif");
        existingUser.setActif("on".equals(actif) || "true".equals(actif));
        
        userService.modifierUtilisateur(existingUser);
        
        request.getSession().setAttribute("success", "Utilisateur modifié avec succès");
        response.sendRedirect(request.getContextPath() + "/users");
    }
    
    private void deleteUser(HttpServletRequest request, HttpServletResponse response, String userId)
            throws Exception, IOException {
        
        UserService userService = RMIClient.getUserService();
        userService.supprimerUtilisateur(userId);
        
        request.getSession().setAttribute("success", "Utilisateur supprimé avec succès");
        response.sendRedirect(request.getContextPath() + "/users");
    }
}