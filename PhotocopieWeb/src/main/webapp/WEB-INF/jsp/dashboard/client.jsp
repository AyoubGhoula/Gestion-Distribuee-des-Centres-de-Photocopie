<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mon espace - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <!-- Main Content -->
        <div class="main-content">
            <header class="header">
                <h1>Mon espace client</h1>
                <div class="user-info">
                    Bienvenue, <strong>${sessionScope.currentUser.nomComplet}</strong>
                </div>
            </header>
            
            <!-- Messages -->
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <!-- Infos client -->
            <div class="stats-grid">
                <div class="stat-card ${clientInfo.solde > 0 ? 'warning' : 'success'}">
                    <div class="stat-icon">💳</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${clientInfo.solde}" type="currency" currencySymbol="€"/></h3>
                        <p>Solde à payer</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">⭐</div>
                    <div class="stat-info">
                        <h3>${clientInfo.scoreFidelite}</h3>
                        <p>Points fidélité</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">📋</div>
                    <div class="stat-info">
                        <h3>${mesTravaux.size()}</h3>
                        <p>Total travaux</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-info">
                        <h3>${mesPaiements.size()}</h3>
                        <p>Paiements effectués</p>
                    </div>
                </div>
            </div>
            
            <!-- Alerte solde impayé -->
            <c:if test="${clientInfo.solde > 0}">
                <div class="alert alert-warning">
                    ⚠️ Vous avez un solde impayé de 
                    <strong><fmt:formatNumber value="${clientInfo.solde}" type="currency" currencySymbol="€"/></strong>. 
                    Veuillez régler pour pouvoir effectuer de nouveaux travaux.
                </div>
            </c:if>
            
            <!-- Mes travaux -->
            <div class="card">
                <div class="card-header">
                    <h2>📋 Mes travaux</h2>
                    <a href="${pageContext.request.contextPath}/works/my-works" class="btn btn-small">Voir tout</a>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty mesTravaux}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Date</th>
                                        <th>Centre</th>
                                        <th>Montant</th>
                                        <th>Payé</th>
                                        <th>État</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="work" items="${mesTravaux}" end="9">
                                        <tr>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/works/view/${work.id}">
                                                    ${work.numero}
                                                </a>
                                            </td>
                                            <td>${work.dateCreation.toLocalDate()}</td>
                                            <td>${work.centerNom}</td>
                                            <td><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></td>
                                            <td><fmt:formatNumber value="${work.montantPaye}" type="currency" currencySymbol="€"/></td>
                                            <td><span class="badge badge-${work.etat}">${work.etat.libelle}</span></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun travail pour le moment</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
            
            <!-- Mes paiements -->
            <div class="card">
                <div class="card-header">
                    <h2>💰 Historique des paiements</h2>
                    <a href="${pageContext.request.contextPath}/payments/my-payments" class="btn btn-small">Voir tout</a>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty mesPaiements}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Date</th>
                                        <th>Travail</th>
                                        <th>Montant</th>
                                        <th>Mode</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="payment" items="${mesPaiements}" end="9">
                                        <tr>
                                            <td>${payment.numero}</td>
                                            <td>${payment.datePaiement.toLocalDate()}</td>
                                            <td>${payment.workNumero}</td>
                                            <td><fmt:formatNumber value="${payment.montant}" type="currency" currencySymbol="€"/></td>
                                            <td>${payment.modePaiement.libelle}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun paiement effectué</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>