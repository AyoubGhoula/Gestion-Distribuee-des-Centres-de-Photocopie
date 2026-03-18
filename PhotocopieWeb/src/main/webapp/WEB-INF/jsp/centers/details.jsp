<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${center.nom} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>🏢 ${center.nom}</h1>
                <div class="header-actions">
                    <a href="${pageContext.request.contextPath}/centers/edit/${center.id}" class="btn btn-warning">
                        ✏️ Modifier
                    </a>
                    <a href="${pageContext.request.contextPath}/centers" class="btn btn-secondary">
                        ← Retour
                    </a>
                </div>
            </header>
            
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <div class="details-grid">
                <!-- Informations générales -->
                <div class="card">
                    <div class="card-header">
                        <h2>📍 Informations</h2>
                    </div>
                    <div class="card-body">
                        <div class="detail-item">
                            <span class="label">Adresse :</span>
                            <span class="value">${center.adresse}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Téléphone :</span>
                            <span class="value">${center.telephone}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Responsable :</span>
                            <span class="value">${center.responsableNom != null ? center.responsableNom : 'Non assigné'}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Statut :</span>
                            <span class="badge ${center.actif ? 'badge-success' : 'badge-danger'}">
                                ${center.actif ? 'Actif' : 'Inactif'}
                            </span>
                        </div>
                    </div>
                </div>
                
                <!-- Tarifs -->
                <div class="card">
                    <div class="card-header">
                        <h2>💰 Tarifs</h2>
                    </div>
                    <div class="card-body">
                        <table class="table table-compact">
                            <tr>
                                <td>Copie N&B</td>
                                <td><strong><fmt:formatNumber value="${center.tarifCopieNB}" type="currency" currencySymbol="€"/></strong></td>
                            </tr>
                            <tr>
                                <td>Copie Couleur</td>
                                <td><strong><fmt:formatNumber value="${center.tarifCopieCouleur}" type="currency" currencySymbol="€"/></strong></td>
                            </tr>
                            <tr>
                                <td>Impression</td>
                                <td><strong><fmt:formatNumber value="${center.tarifImpression}" type="currency" currencySymbol="€"/></strong></td>
                            </tr>
                            <tr>
                                <td>Reliure</td>
                                <td><strong><fmt:formatNumber value="${center.tarifReliure}" type="currency" currencySymbol="€"/></strong></td>
                            </tr>
                            <tr>
                                <td>Plastification</td>
                                <td><strong><fmt:formatNumber value="${center.tarifPlastification}" type="currency" currencySymbol="€"/></strong></td>
                            </tr>
                        </table>
                    </div>
                </div>
            </div>
            
            <!-- Employés -->
            <div class="card">
                <div class="card-header">
                    <h2>👥 Employés du centre (${employes.size()})</h2>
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
                                        <th>Rôle</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="emp" items="${employes}">
                                        <tr>
                                            <td>${emp.nomComplet}</td>
                                            <td>${emp.username}</td>
                                            <td>${emp.email}</td>
                                            <td><span class="badge badge-role-${emp.role}">${emp.role.libelle}</span></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun employé assigné à ce centre</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>