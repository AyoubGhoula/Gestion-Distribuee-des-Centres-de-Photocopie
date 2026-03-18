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
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet de gestion des paiements
 */
@WebServlet(urlPatterns = {"/payments", "/payments/*"})
public class PaymentServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                listPayments(request, response);
            } else if (pathInfo.equals("/create")) {
                showCreateForm(request, response);
            } else if (pathInfo.startsWith("/view/")) {
                String paymentId = pathInfo.substring(6);
                viewPayment(request, response, paymentId);
            } else if (pathInfo.equals("/daily-cash")) {
                showDailyCash(request, response);
            } else if (pathInfo.equals("/my-payments")) {
                listMyPayments(request, response);
            } else if (pathInfo.startsWith("/for-work/")) {
                String workId = pathInfo.substring(10);
                showPaymentFormForWork(request, response, workId);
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
            if (pathInfo != null && pathInfo.equals("/partial")) {
                createPartialPayment(request, response);
            } else if (pathInfo != null && pathInfo.equals("/complete")) {
                createCompletePayment(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    
    private void listPayments(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        PaymentService paymentService = RMIClient.getPaymentService();
        
        List<PaymentDTO> payments;
        
        if (currentUser.getRole() == Role.SUPER_ADMIN) {
            payments = paymentService.listerPaiements();
        } else if (currentUser.getCenterId() != null) {
            payments = paymentService.listerPaiementsParCentre(currentUser.getCenterId());
        } else {
            payments = new ArrayList<>();
        }
        
        request.setAttribute("payments", payments);
        request.getRequestDispatcher("/WEB-INF/jsp/payments/list.jsp").forward(request, response);
    }
    
    private void listMyPayments(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        PaymentService paymentService = RMIClient.getPaymentService();
        
        List<PaymentDTO> payments = paymentService.getHistoriquePaiementsClient(currentUser.getId());
        
        request.setAttribute("payments", payments);
        request.setAttribute("title", "Mes Paiements");
        request.getRequestDispatcher("/WEB-INF/jsp/payments/list.jsp").forward(request, response);
    }
    
    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        WorkService workService = RMIClient.getWorkService();
        
        List<WorkDTO> works;
        if (currentUser.getCenterId() != null) {
            works = workService.listerTravauxParCentre(currentUser.getCenterId());
        } else {
            works = workService.listerTravaux();
        }
        
        // Filtrer les travaux non entièrement payés
        List<WorkDTO> unpaidWorks = new ArrayList<>();
        for (WorkDTO work : works) {
            if (work.getMontantRestant() > 0) {
                unpaidWorks.add(work);
            }
        }
        
        request.setAttribute("works", unpaidWorks);
        request.setAttribute("modesPaiement", ModePaiement.values());
        request.getRequestDispatcher("/WEB-INF/jsp/payments/create.jsp").forward(request, response);
    }
    
    private void showPaymentFormForWork(HttpServletRequest request, HttpServletResponse response, String workId)
            throws Exception, ServletException, IOException {
        
        WorkService workService = RMIClient.getWorkService();
        WorkDTO work = workService.getTravailById(workId);
        
        if (work == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Travail non trouvé");
            return;
        }
        
        request.setAttribute("work", work);
        request.setAttribute("modesPaiement", ModePaiement.values());
        request.getRequestDispatcher("/WEB-INF/jsp/payments/create-for-work.jsp").forward(request, response);
    }
    
    private void viewPayment(HttpServletRequest request, HttpServletResponse response, String paymentId)
            throws Exception, ServletException, IOException {
        
        PaymentService paymentService = RMIClient.getPaymentService();
        PaymentDTO payment = paymentService.getPaiementById(paymentId);
        
        if (payment == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Paiement non trouvé");
            return;
        }
        
        request.setAttribute("payment", payment);
        request.getRequestDispatcher("/WEB-INF/jsp/payments/view.jsp").forward(request, response);
    }
    
    private void showDailyCash(HttpServletRequest request, HttpServletResponse response)
            throws Exception, ServletException, IOException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        PaymentService paymentService = RMIClient.getPaymentService();
        CenterService centerService = RMIClient.getCenterService();
        
        String centerId = currentUser.getCenterId();
        
        // Pour le super admin, permettre de choisir un centre
        if (currentUser.getRole() == Role.SUPER_ADMIN) {
            String selectedCenterId = request.getParameter("centerId");
            if (selectedCenterId != null && ! selectedCenterId.isEmpty()) {
                centerId = selectedCenterId;
            }
            List<CenterDTO> centers = centerService.listerCentres();
            request.setAttribute("centers", centers);
        }
        
        if (centerId == null) {
            request.setAttribute("error", "Aucun centre sélectionné");
            request.getRequestDispatcher("/WEB-INF/jsp/payments/daily-cash.jsp").forward(request, response);
            return;
        }
        
        // Récupérer la date (par défaut aujourd'hui)
        String dateStr = request.getParameter("date");
        LocalDate date;
        if (dateStr != null && !dateStr.isEmpty()) {
            date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
        } else {
            date = LocalDate.now();
        }
        
        // Récupérer la caisse journalière
        DailyCashDTO caisse = paymentService.getCaisseJournaliere(centerId, date);
        
        request.setAttribute("caisse", caisse);
        request.setAttribute("selectedDate", date.toString());
        request.setAttribute("selectedCenterId", centerId);
        request.getRequestDispatcher("/WEB-INF/jsp/payments/daily-cash.jsp").forward(request, response);
    }
    
    private void createPartialPayment(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException, ServletException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        PaymentService paymentService = RMIClient.getPaymentService();
        
        String workId = request.getParameter("workId");
        double montant = Double.parseDouble(request.getParameter("montant"));
        ModePaiement modePaiement = ModePaiement.valueOf(request.getParameter("modePaiement"));
        String commentaire = request.getParameter("commentaire");
        
        // Validation
        if (montant <= 0) {
            request.setAttribute("error", "Le montant doit être positif");
            showPaymentFormForWork(request, response, workId);
            return;
        }
        
        PaymentDTO payment = paymentService.enregistrerPaiementPartiel(
                workId, montant, modePaiement, currentUser.getId(), commentaire);
        
        request.getSession().setAttribute("success", 
                "Paiement partiel enregistré:  " + payment.getNumero() + " - " + montant + "€");
        response.sendRedirect(request.getContextPath() + "/works/view/" + workId);
    }
    
    private void createCompletePayment(HttpServletRequest request, HttpServletResponse response)
            throws Exception, IOException, ServletException {
        
        UserDTO currentUser = (UserDTO) request.getSession().getAttribute("currentUser");
        PaymentService paymentService = RMIClient.getPaymentService();
        
        String workId = request.getParameter("workId");
        ModePaiement modePaiement = ModePaiement.valueOf(request.getParameter("modePaiement"));
        String commentaire = request.getParameter("commentaire");
        
        PaymentDTO payment = paymentService.enregistrerPaiementComplet(
                workId, modePaiement, currentUser.getId(), commentaire);
        
        request.getSession().setAttribute("success", 
                "Paiement complet enregistré: " + payment.getNumero() + " - " + payment.getMontant() + "€");
        response.sendRedirect(request.getContextPath() + "/works/view/" + workId);
    }
}