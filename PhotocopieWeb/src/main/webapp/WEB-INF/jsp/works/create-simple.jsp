<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouveau travail simple - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>📝 Nouveau travail simple</h1>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <!-- Tarifs du centre -->
            <c:if test="${not empty center}">
                <div class="card card-info">
                    <div class="card-header">
                        <h3>💰 Tarifs du centre :  ${center.nom}</h3>
                    </div>
                    <div class="card-body tarifs-inline">
                        <span>Copie N&B:  <strong>${center.tarifCopieNB}€</strong></span>
                        <span>Copie Couleur: <strong>${center.tarifCopieCouleur}€</strong></span>
                        <span>Impression: <strong>${center.tarifImpression}€</strong></span>
                        <span>Reliure: <strong>${center.tarifReliure}€</strong></span>
                        <span>Plastification: <strong>${center.tarifPlastification}€</strong></span>
                    </div>
                </div>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/works/create-simple" method="post">
                        
                        <h3>👤 Client</h3>
                        <div class="form-group">
                            <label for="clientId">Sélectionner le client *</label>
                            <select id="clientId" name="clientId" class="form-control" required>
                                <option value="">-- Choisir un client --</option>
                                <c:forEach var="client" items="${clients}">
                                    <option value="${client.id}" 
                                            data-solde="${client.solde}"
                                            ${client.solde > 0 ? 'class="option-warning"' : ''}>
                                        ${client.nomComplet} 
                                        <c:if test="${client.solde > 0}">
                                            (Solde: ${client.solde}€ ⚠️)
                                        </c:if>
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        
                        <h3>📋 Détails du travail</h3>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="typeTravail">Type de travail *</label>
                                <select id="typeTravail" name="typeTravail" class="form-control" required>
                                    <c:forEach var="type" items="${typesTravail}">
                                        <option value="${type}">${type.libelle}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="quantite">Quantité *</label>
                                <input type="number" id="quantite" name="quantite" class="form-control" 
                                       min="1" value="1" required>
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="priorite">Priorité</label>
                                <select id="priorite" name="priorite" class="form-control">
                                    <c:forEach var="p" items="${priorites}">
                                        <option value="${p}" ${p == 'STANDARD' ? 'selected' : ''}>
                                            ${p} ${p == 'URGENTE' ? '(+50%)' : ''}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="prioriteGlobale">Priorité globale</label>
                                <select id="prioriteGlobale" name="prioriteGlobale" class="form-control">
                                    <c:forEach var="p" items="${priorites}">
                                        <option value="${p}" ${p == 'STANDARD' ? 'selected' : ''}>
                                            ${p}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label for="description">Description</label>
                            <textarea id="description" name="description" class="form-control" rows="2"
                                      placeholder="Description du travail..."></textarea>
                        </div>
                        
                        <div class="form-group">
                            <label for="commentaire">Commentaire</label>
                            <textarea id="commentaire" name="commentaire" class="form-control" rows="2"
                                      placeholder="Commentaire additionnel..."></textarea>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary btn-large">
                                ✓ Créer le travail
                            </button>
                            <a href="${pageContext.request.contextPath}/works" class="btn btn-secondary">Annuler</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>