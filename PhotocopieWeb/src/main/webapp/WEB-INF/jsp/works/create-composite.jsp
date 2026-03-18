<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouveau travail composite - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>📋 Nouveau travail composite</h1>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <!-- Tarifs du centre -->
            <c:if test="${not empty center}">
                <div class="card card-info">
                    <div class="card-header">
                        <h3>💰 Tarifs du centre : ${center.nom}</h3>
                    </div>
                    <div class="card-body tarifs-inline">
                        <span>Copie N&B: <strong>${center.tarifCopieNB}€</strong></span>
                        <span>Copie Couleur: <strong>${center.tarifCopieCouleur}€</strong></span>
                        <span>Impression: <strong>${center.tarifImpression}€</strong></span>
                        <span>Reliure: <strong>${center.tarifReliure}€</strong></span>
                        <span>Plastification: <strong>${center.tarifPlastification}€</strong></span>
                    </div>
                </div>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/works/create-composite" method="post" id="compositeForm">
                        
                        <h3>👤 Client</h3>
                        <div class="form-group">
                            <label for="clientId">Sélectionner le client *</label>
                            <select id="clientId" name="clientId" class="form-control" required>
                                <option value="">-- Choisir un client --</option>
                                <c:forEach var="client" items="${clients}">
                                    <option value="${client.id}">
                                        ${client.nomComplet}
                                        <c:if test="${client.solde > 0}">(Solde: ${client.solde}€ ⚠️)</c:if>
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        
                        <h3>📋 Lignes de travail</h3>
                        
                        <div id="lignesContainer">
                            <!-- Ligne 1 -->
                            <div class="ligne-travail">
                                <h4>Ligne 1</h4>
                                <div class="form-row">
                                    <div class="form-group">
                                        <label>Type *</label>
                                        <select name="typeTravail[]" class="form-control" required>
                                            <c:forEach var="type" items="${typesTravail}">
                                                <option value="${type}">${type.libelle}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label>Quantité *</label>
                                        <input type="number" name="quantite[]" class="form-control" min="1" value="1" required>
                                    </div>
                                    <div class="form-group">
                                        <label>Priorité</label>
                                        <select name="priorite[]" class="form-control">
                                            <option value="STANDARD">Standard</option>
                                            <option value="URGENTE">Urgente (+50%)</option>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label>Description</label>
                                        <input type="text" name="description[]" class="form-control" placeholder="Description...">
                                    </div>
                                </div>
                            </div>
                            
                            <!-- Ligne 2 -->
                            <div class="ligne-travail">
                                <h4>Ligne 2</h4>
                                <div class="form-row">
                                    <div class="form-group">
                                        <label>Type *</label>
                                        <select name="typeTravail[]" class="form-control" required>
                                            <c:forEach var="type" items="${typesTravail}">
                                                <option value="${type}">${type.libelle}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label>Quantité *</label>
                                        <input type="number" name="quantite[]" class="form-control" min="1" value="1" required>
                                    </div>
                                    <div class="form-group">
                                        <label>Priorité</label>
                                        <select name="priorite[]" class="form-control">
                                            <option value="STANDARD">Standard</option>
                                            <option value="URGENTE">Urgente (+50%)</option>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label>Description</label>
                                        <input type="text" name="description[]" class="form-control" placeholder="Description...">
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <button type="button" class="btn btn-secondary" onclick="ajouterLigne()">
                            ➕ Ajouter une ligne
                        </button>
                        
                        <div class="form-group" style="margin-top: 20px;">
                            <label for="commentaire">Commentaire général</label>
                            <textarea id="commentaire" name="commentaire" class="form-control" rows="2"></textarea>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary btn-large">
                                ✓ Créer le travail composite
                            </button>
                            <a href="${pageContext.request.contextPath}/works" class="btn btn-secondary">Annuler</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
    <script>
        var ligneCount = 2;
        
        function ajouterLigne() {
            ligneCount++;
            var container = document.getElementById('lignesContainer');
            var html = '<div class="ligne-travail">' +
                '<h4>Ligne ' + ligneCount + ' <button type="button" class="btn btn-small btn-danger" onclick="this.parentElement.parentElement.remove()">✕</button></h4>' +
                '<div class="form-row">' +
                '<div class="form-group"><label>Type *</label><select name="typeTravail[]" class="form-control" required>' +
                '<c:forEach var="type" items="${typesTravail}"><option value="${type}">${type.libelle}</option></c:forEach>' +
                '</select></div>' +
                '<div class="form-group"><label>Quantité *</label><input type="number" name="quantite[]" class="form-control" min="1" value="1" required></div>' +
                '<div class="form-group"><label>Priorité</label><select name="priorite[]" class="form-control"><option value="STANDARD">Standard</option><option value="URGENTE">Urgente (+50%)</option></select></div>' +
                '<div class="form-group"><label>Description</label><input type="text" name="description[]" class="form-control"></div>' +
                '</div></div>';
            container.insertAdjacentHTML('beforeend', html);
        }
    </script>
</body>
</html>