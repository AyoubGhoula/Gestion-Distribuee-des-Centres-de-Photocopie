<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Responsable - Photocopie</title>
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
                <h1>Tableau de bord - Responsable</h1>
                <div class="user-info">
                    <strong>${sessionScope.currentUser.nomComplet}</strong>
                    <c:if test="${not empty center}">
                        | Centre: <strong>${center.nom}</strong>
                    </c:if>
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
            
            <!-- Alerte si pas de centre assigné -->
            <c:if test="${empty center}">
                <div class="alert alert-warning">
                    ⚠️ Vous n'êtes assigné à aucun centre. Contactez l'administrateur.
                </div>
            </c:if>
            
            <!-- Caisse du jour -->
            <c:if test="${not empty caisse}">
                <div class="stats-grid">
                    <div class="stat-card highlight">
                        <div class="stat-icon">💵</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalGeneral}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €</h3>
                            <p>Caisse du jour</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">📋</div>
                        <div class="stat-info">
                            <h3>${caisse.nombrePaiements}</h3>
                            <p>Paiements aujourd'hui</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✅</div>
                        <div class="stat-info">
                            <h3>${caisse.nombreTravauxTermines}</h3>
                            <p>Travaux terminés</p>
                        </div>
                    </div>
                    <div class="stat-card warning">
                        <div class="stat-icon">⏳</div>
                        <div class="stat-info">
                            <h3>${not empty worksNonValides ? worksNonValides.size() : 0}</h3>
                            <p>À valider</p>
                        </div>
                    </div>
                </div>
            </c:if>
            
            <!-- Caisse par défaut si null -->
            <c:if test="${empty caisse}">
                <div class="stats-grid">
                    <div class="stat-card highlight">
                        <div class="stat-icon">💵</div>
                        <div class="stat-info">
                            <h3>0.00 €</h3>
                            <p>Caisse du jour</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">📋</div>
                        <div class="stat-info">
                            <h3>0</h3>
                            <p>Paiements aujourd'hui</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✅</div>
                        <div class="stat-info">
                            <h3>0</h3>
                            <p>Travaux terminés</p>
                        </div>
                    </div>
                    <div class="stat-card warning">
                        <div class="stat-icon">⏳</div>
                        <div class="stat-info">
                            <h3>${not empty worksNonValides ? worksNonValides.size() : 0}</h3>
                            <p>À valider</p>
                        </div>
                    </div>
                </div>
            </c:if>
            
            <!-- Travaux à valider -->
            <c:if test="${not empty worksNonValides}">
                <div class="card alert-card">
                    <div class="card-header">
                        <h2>⚠️ Travaux en attente de validation</h2>
                    </div>
                    <div class="card-body">
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>N°</th>
                                    <th>Client</th>
                                    <th>Montant</th>
                                    <th>État</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="work" items="${worksNonValides}">
                                    <tr>
                                        <td>${work.numero}</td>
                                        <td>${work.clientNom}</td>
                                        <td><fmt:formatNumber value="${work.montantTotal}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €</td>
                                        <td><span class="badge badge-${work.etat}">${work.etat.libelle}</span></td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/works/view/${work.id}" 
                                               class="btn btn-small btn-info">Voir</a>
                                            <a href="${pageContext.request.contextPath}/works/validate/${work.id}" 
                                               class="btn btn-small btn-success">Valider</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </c:if>
            
            <!-- Liste des employés -->
            <div class="card">
                <div class="card-header">
                    <h2>👥 Employés du centre</h2>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty employes}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>Nom</th>
                                        <th>Username</th>
                                        <th>Email</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="emp" items="${employes}">
                                        <tr>
                                            <td>${emp.nomComplet}</td>
                                            <td>${emp.username}</td>
                                            <td>${emp.email}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun employé dans ce centre</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>