<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Centres - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>🏢 Gestion des centres</h1>
                <a href="${pageContext.request.contextPath}/centers/create" class="btn btn-primary">
                    ➕ Nouveau centre
                </a>
            </header>
            
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Nom</th>
                                <th>Adresse</th>
                                <th>Téléphone</th>
                                <th>Responsable</th>
                                <th>Employés</th>
                                <th>Travaux en cours</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="center" items="${centers}">
                                <tr>
                                    <td><strong>${center.nom}</strong></td>
                                    <td>${center.adresse}</td>
                                    <td>${center.telephone}</td>
                                    <td>${center.responsableNom != null ? center.responsableNom : '<em>Non assigné</em>'}</td>
                                    <td>${center.nombreEmployes}</td>
                                    <td>${center.nombreTravauxEnCours}</td>
                                    <td>
                                        <span class="badge ${center.actif ? 'badge-success' : 'badge-danger'}">
                                            ${center.actif ? 'Actif' : 'Inactif'}
                                        </span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/centers/view/${center.id}" 
                                           class="btn btn-small btn-info">Voir</a>
                                        <a href="${pageContext.request.contextPath}/centers/edit/${center.id}" 
                                           class="btn btn-small btn-warning">Modifier</a>
                                        <a href="${pageContext.request.contextPath}/centers/delete/${center.id}" 
                                           class="btn btn-small btn-danger"
                                           onclick="return confirm('Confirmer la suppression ?')">Supprimer</a>
                                    </td>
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