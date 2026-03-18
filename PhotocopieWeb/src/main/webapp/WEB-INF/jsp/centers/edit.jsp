<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modifier centre - Photocopie</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="centers" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>✏️ Modifier le centre</h1>
                <a href="${pageContext.request.contextPath}/centers" class="btn btn-secondary">
                    ← Retour à la liste
                </a>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/centers/edit/${center.id}" method="post">
                        <input type="hidden" name="id" value="${center.id}">
                        
                        <h3>📍 Informations générales</h3>
                        
                        <div class="form-group">
                            <label for="nom">Nom du centre *</label>
                            <input type="text" id="nom" name="nom" class="form-control" 
                                   value="${center. nom}" required>
                        </div>
                        
                        <div class="form-group">
                            <label for="adresse">Adresse *</label>
                            <input type="text" id="adresse" name="adresse" class="form-control" 
                                   value="${center.adresse}" required>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="telephone">Téléphone</label>
                                <input type="tel" id="telephone" name="telephone" class="form-control"
                                       value="${center. telephone}">
                            </div>
                            <div class="form-group">
                                <label for="responsableId">Responsable</label>
                                <select id="responsableId" name="responsableId" class="form-control">
                                    <option value="">-- Aucun --</option>
                                    <c:forEach var="resp" items="${responsables}">
                                        <option value="${resp.id}" ${center.responsableId == resp.id ? 'selected' : ''}>
                                            ${resp. nomComplet}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label class="checkbox-label">
                                <input type="checkbox" name="actif" ${center.actif ? 'checked' : ''}>
                                Centre actif
                            </label>
                        </div>
                        
                        <h3>💰 Tarifs (€)</h3>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="tarifCopieNB">Copie N&B</label>
                                <input type="number" id="tarifCopieNB" name="tarifCopieNB" 
                                       class="form-control" step="0.01" min="0"
                                       value="${center. tarifCopieNB}">
                            </div>
                            <div class="form-group">
                                <label for="tarifCopieCouleur">Copie Couleur</label>
                                <input type="number" id="tarifCopieCouleur" name="tarifCopieCouleur" 
                                       class="form-control" step="0.01" min="0"
                                       value="${center.tarifCopieCouleur}">
                            </div>
                            <div class="form-group">
                                <label for="tarifImpression">Impression</label>
                                <input type="number" id="tarifImpression" name="tarifImpression" 
                                       class="form-control" step="0.01" min="0"
                                       value="${center.tarifImpression}">
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="tarifReliure">Reliure</label>
                                <input type="number" id="tarifReliure" name="tarifReliure" 
                                       class="form-control" step="0.01" min="0"
                                       value="${center.tarifReliure}">
                            </div>
                            <div class="form-group">
                                <label for="tarifPlastification">Plastification</label>
                                <input type="number" id="tarifPlastification" name="tarifPlastification" 
                                       class="form-control" step="0.01" min="0"
                                       value="${center.tarifPlastification}">
                            </div>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">💾 Enregistrer les modifications</button>
                            <a href="${pageContext.request.contextPath}/centers/view/${center.id}" class="btn btn-secondary">Annuler</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>