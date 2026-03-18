<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Employé - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- Sidebar -->
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <!-- Main Content -->
        <div class="main-content">
            <header class="header">
                <h1>Tableau de bord - Employé</h1>
                <div class="user-info">
                    <strong>${sessionScope.currentUser.nomComplet}</strong> | 
                    Centre:  <strong>${center.nom}</strong>
                </div>
            </header>
            
            <!-- Messages -->
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <!-- Actions rapides -->
            <div class="quick-actions">
                <h2>Actions rapides</h2>
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/works/create-simple" class="btn btn-primary btn-large">
                        📝 Nouveau travail simple
                    </a>
                    <a href="${pageContext.request.contextPath}/works/create-composite" class="btn btn-primary btn-large">
                        📋 Nouveau travail composite
                    </a>
                    <a href="${pageContext.request.contextPath}/payments/create" class="btn btn-success btn-large">
                        💰 Encaisser un paiement
                    </a>
                </div>
            </div>
            
            <!-- Mes travaux récents -->
            <div class="card">
                <div class="card-header">
                    <h2>📋 Mes travaux récents</h2>
                    <a href="${pageContext.request.contextPath}/works/my-works" class="btn btn-small">Voir tout</a>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty mesTravaux}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Client</th>
                                        <th>Type</th>
                                        <th>Montant</th>
                                        <th>État</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="work" items="${mesTravaux}" end="9">
                                        <tr>
                                            <td>${work.numero}</td>
                                            <td>${work.clientNom}</td>
                                            <td>${work.composite ? 'Composite' : 'Simple'}</td>
                                            <td><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></td>
                                            <td><span class="badge badge-${work.etat}">${work.etat.libelle}</span></td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/works/view/${work.id}" 
                                                   class="btn btn-small btn-info">Voir</a>
                                                <c:if test="${work.montantRestant > 0}">
                                                    <a href="${pageContext.request.contextPath}/payments/for-work/${work.id}" 
                                                       class="btn btn-small btn-success">Payer</a>
                                                </c:if>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun travail enregistré</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
            
            <!-- Liste des clients -->
            <div class="card">
                <div class="card-header">
                    <h2>👥 Clients</h2>
                </div>
                <div class="card-body">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Nom</th>
                                <th>Email</th>
                                <th>Solde</th>
                                <th>Fidélité</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="client" items="${clients}">
                                <tr class="${client.solde > 0 ? 'warning-row' : ''}">
                                    <td>${client.nomComplet}</td>
                                    <td>${client.email}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${client.solde > 0}">
                                                <span class="text-danger">
                                                    <fmt:formatNumber value="${client.solde}" type="currency" currencySymbol="€"/>
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-success">0 €</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>${client.scoreFidelite} pts</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</body>
</html>