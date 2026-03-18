<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouveau centre - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>➕ Nouveau centre</h1>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/centers/create" method="post">
                        <h3>Informations générales</h3>
                        
                        <div class="form-group">
                            <label for="nom">Nom du centre *</label>
                            <input type="text" id="nom" name="nom" class="form-control" required 
                                   placeholder="Ex: Centre Paris 15">
                        </div>
                        
                        <div class="form-group">
                            <label for="adresse">Adresse *</label>
                            <input type="text" id="adresse" name="adresse" class="form-control" required
                                   placeholder="Ex: 123 Rue de la Photocopie, 75015 Paris">
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="telephone">Téléphone</label>
                                <input type="tel" id="telephone" name="telephone" class="form-control"
                                       placeholder="Ex:  01 23 45 67 89">
                            </div>
                            <div class="form-group">
                                <label for="responsableId">Responsable</label>
                                <select id="responsableId" name="responsableId" class="form-control">
                                    <option value="">-- Sélectionner --</option>
                                    <c:forEach var="resp" items="${responsables}">
                                        <option value="${resp.id}">${resp.nomComplet}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <h3>Tarifs (€)</h3>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="tarifCopieNB">Copie N&B</label>
                                <input type="number" id="tarifCopieNB" name="tarifCopieNB" 
                                       class="form-control" step="0.01" value="0.10">
                            </div>
                            <div class="form-group">
                                <label for="tarifCopieCouleur">Copie Couleur</label>
                                <input type="number" id="tarifCopieCouleur" name="tarifCopieCouleur" 
                                       class="form-control" step="0.01" value="0.50">
                            </div>
                            <div class="form-group">
                                <label for="tarifImpression">Impression</label>
                                <input type="number" id="tarifImpression" name="tarifImpression" 
                                       class="form-control" step="0.01" value="0.15">
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="tarifReliure">Reliure</label>
                                <input type="number" id="tarifReliure" name="tarifReliure" 
                                       class="form-control" step="0.01" value="2.00">
                            </div>
                            <div class="form-group">
                                <label for="tarifPlastification">Plastification</label>
                                <input type="number" id="tarifPlastification" name="tarifPlastification" 
                                       class="form-control" step="0.01" value="1.50">
                            </div>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Créer le centre</button>
                            <a href="${pageContext.request.contextPath}/centers" class="btn btn-secondary">Annuler</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>