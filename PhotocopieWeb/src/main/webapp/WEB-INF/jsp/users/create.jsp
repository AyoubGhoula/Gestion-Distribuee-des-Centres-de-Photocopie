<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouvel utilisateur - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>➕ Nouvel utilisateur</h1>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/users/create" method="post">
                        <div class="form-row">
                            <div class="form-group">
                                <label for="username">Nom d'utilisateur *</label>
                                <input type="text" id="username" name="username" class="form-control" required>
                            </div>
                            <div class="form-group">
                                <label for="password">Mot de passe *</label>
                                <input type="password" id="password" name="password" class="form-control" required>
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="prenom">Prénom *</label>
                                <input type="text" id="prenom" name="prenom" class="form-control" required>
                            </div>
                            <div class="form-group">
                                <label for="nom">Nom *</label>
                                <input type="text" id="nom" name="nom" class="form-control" required>
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label for="email">Email</label>
                            <input type="email" id="email" name="email" class="form-control">
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="role">Rôle *</label>
                                <select id="role" name="role" class="form-control" required>
                                    <option value="">-- Sélectionner --</option>
                                    <c:forEach var="r" items="${roles}">
                                        <option value="${r}">${r.libelle}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="centerId">Centre</label>
                                <select id="centerId" name="centerId" class="form-control">
                                    <option value="">-- Aucun --</option>
                                    <c:forEach var="center" items="${centers}">
                                        <option value="${center.id}">${center.nom}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Créer</button>
                            <a href="${pageContext.request.contextPath}/users" class="btn btn-secondary">Annuler</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>