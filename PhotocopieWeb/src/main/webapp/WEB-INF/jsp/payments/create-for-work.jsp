<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Paiement - ${work.numero} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>💳 Paiement pour ${work.numero}</h1>
                <a href="${pageContext.request.contextPath}/works/view/${work.id}" class="btn btn-secondary">
                    ← Retour au travail
                </a>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <!-- Résumé du travail -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-icon">👤</div>
                    <div class="stat-info">
                        <h3>${work.clientNom}</h3>
                        <p>Client</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></h3>
                        <p>Montant total</p>
                    </div>
                </div>
                <div class="stat-card success">
                    <div class="stat-icon">✅</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantPaye}" type="currency" currencySymbol="€"/></h3>
                        <p>Déjà payé</p>
                    </div>
                </div>
                <div class="stat-card warning">
                    <div class="stat-icon">⏳</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantRestant}" type="currency" currencySymbol="€"/></h3>
                        <p>Reste à payer</p>
                    </div>
                </div>
            </div>
            
            <!-- Formulaire de paiement -->
            <div class="card">
                <div class="card-header">
                    <h2>💵 Enregistrer un paiement</h2>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/payments/partial" method="post" id="paymentForm">
                        <input type="hidden" name="workId" value="${work.id}">
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="montant">Montant à payer *</label>
                                <input type="number" id="montant" name="montant" class="form-control"
                                       step="0.01" min="0.01" max="${work.montantRestant}"
                                       value="${work.montantRestant}" required>
                                <small class="form-help">Maximum: ${work.montantRestant}€</small>
                            </div>
                            <div class="form-group">
                                <label for="modePaiement">Mode de paiement *</label>
                                <select id="modePaiement" name="modePaiement" class="form-control" required>
                                    <c:forEach var="mode" items="${modesPaiement}">
                                        <option value="${mode}">${mode.libelle}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label for="commentaire">Commentaire</label>
                            <textarea id="commentaire" name="commentaire" class="form-control" rows="2"
                                      placeholder="Commentaire sur le paiement..."></textarea>
                        </div>
                        
                        <div class="form-actions payment-buttons">
                            <button type="submit" class="btn btn-success btn-large">
                                💵 Paiement partiel
                            </button>
                            <button type="submit" formaction="${pageContext.request.contextPath}/payments/complete" 
                                    class="btn btn-primary btn-large">
                                💳 Payer tout (${work.montantRestant}€)
                            </button>
                            <a href="${pageContext.request.contextPath}/payments" class="btn btn-secondary">
                                Annuler
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>