<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Admin - Photocopie</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <!-- Main Content -->
        <div class="main-content">
            <header class="header">
                <h1>Tableau de bord - Super Administrateur</h1>
                <div class="user-info">
                    Bienvenue, <strong>${sessionScope.currentUser.nomComplet}</strong>
                </div>
            </header>
            
            <!-- Messages -->
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <c:if test="${not empty sessionScope.error}">
                <div class="alert alert-danger">${sessionScope.error}</div>
                <c:remove var="error" scope="session"/>
            </c:if>
            
            <!-- Statistiques -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-icon">👥</div>
                    <div class="stat-info">
                        <h3>${totalUsers}</h3>
                        <p>Utilisateurs</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">🏢</div>
                    <div class="stat-info">
                        <h3>${totalCenters}</h3>
                        <p>Centres</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">📋</div>
                    <div class="stat-info">
                        <h3>${totalWorks}</h3>
                        <p>Travaux</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-info">
                        <h3>${totalPayments}</h3>
                        <p>Paiements</p>
                    </div>
                </div>
            </div>
            
            <!-- Actions rapides -->
            <div class="quick-actions">
                <h2>Actions rapides</h2>
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/users/create" class="btn btn-primary">
                        ➕ Nouvel utilisateur
                    </a>
                    <a href="${pageContext.request.contextPath}/centers/create" class="btn btn-primary">
                        ➕ Nouveau centre
                    </a>
                </div>
            </div>
            
            <!-- Liste des centres -->
            <div class="card">
                <div class="card-header">
                    <h2>🏢 Centres de photocopie</h2>
                    <a href="${pageContext.request.contextPath}/centers" class="btn btn-small">Voir tout</a>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty centers}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>Nom</th>
                                        <th>Adresse</th>
                                        <th>Responsable</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="center" items="${centers}">
                                        <tr>
                                            <td>${center.nom}</td>
                                            <td>${center.adresse}</td>
                                            <td>${center.responsableNom != null ? center.responsableNom : '-'}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/centers/view/${center.id}" 
                                                   class="btn btn-small btn-info">Voir</a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun centre</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>