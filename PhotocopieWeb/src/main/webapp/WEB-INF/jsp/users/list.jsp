<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Utilisateurs - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>👥 Gestion des utilisateurs</h1>
                <a href="${pageContext.request.contextPath}/users/create" class="btn btn-primary">
                    ➕ Nouvel utilisateur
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
                                <th>Username</th>
                                <th>Nom complet</th>
                                <th>Email</th>
                                <th>Rôle</th>
                                <th>Centre</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="user" items="${users}">
                                <tr>
                                    <td>${user.username}</td>
                                    <td>${user.nomComplet}</td>
                                    <td>${user.email}</td>
                                    <td><span class="badge badge-role-${user.role}">${user.role.libelle}</span></td>
                                    <td>${user.centerNom != null ? user.centerNom :  '-'}</td>
                                    <td>
                                        <span class="badge ${user.actif ? 'badge-success' : 'badge-danger'}">
                                            ${user.actif ? 'Actif' : 'Inactif'}
                                        </span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/users/edit/${user.id}" 
                                           class="btn btn-small btn-warning">Modifier</a>
                                        <a href="${pageContext.request.contextPath}/users/delete/${user.id}" 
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