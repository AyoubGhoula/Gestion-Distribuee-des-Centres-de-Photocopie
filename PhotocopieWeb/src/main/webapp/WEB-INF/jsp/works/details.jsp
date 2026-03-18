<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Travail ${work.numero} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>📋 Travail ${work.numero}</h1>
                <div class="header-actions">
                    <c:if test="${! work.valideParResponsable && (sessionScope.currentUser.role == 'RESPONSABLE' || sessionScope.currentUser.role == 'SUPER_ADMIN')}">
                        <a href="${pageContext.request.contextPath}/works/validate/${work.id}" class="btn btn-success">
                            ✓ Valider
                        </a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/works" class="btn btn-secondary">← Retour</a>
                </div>
            </header>
            
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <!-- Résumé -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></h3>
                        <p>Montant total</p>
                    </div>
                </div>
                <div class="stat-card success">
                    <div class="stat-icon">✅</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantPaye}" type="currency" currencySymbol="€"/></h3>
                        <p>Montant payé</p>
                    </div>
                </div>
                <div class="stat-card ${work.montantRestant > 0 ? 'warning' : 'success'}">
                    <div class="stat-icon">${work.montantRestant > 0 ? '⏳' : '✓'}</div>
                    <div class="stat-info">
                        <h3><fmt:formatNumber value="${work.montantRestant}" type="currency" currencySymbol="€"/></h3>
                        <p>Reste à payer</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">📊</div>
                    <div class="stat-info">
                        <h3><span class="badge badge-${work.etat}">${work.etat.libelle}</span></h3>
                        <p>État</p>
                    </div>
                </div>
            </div>
            
            <div class="details-grid">
                <!-- Informations -->
                <div class="card">
                    <div class="card-header">
                        <h2>📝 Informations</h2>
                    </div>
                    <div class="card-body">
                        <div class="detail-item">
                            <span class="label">Numéro :</span>
                            <span class="value"><strong>${work.numero}</strong></span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Client :</span>
                            <span class="value">${work.clientNom}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Centre :</span>
                            <span class="value">${work.centerNom}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Employé :</span>
                            <span class="value">${work.employeNom}</span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Type :</span>
                            <span class="badge ${work.composite ? 'badge-info' : 'badge-secondary'}">
                                ${work.composite ? 'Composite' : 'Simple'}
                            </span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Priorité : </span>
                            <span class="badge ${work.prioriteGlobale == 'URGENTE' ? 'badge-danger' : 'badge-secondary'}">
                                ${work.prioriteGlobale}
                            </span>
                        </div>
                        <div class="detail-item">
                            <span class="label">Validé :</span>
                            <c:choose>
                                <c:when test="${work.valideParResponsable}">
                                    <span class="badge badge-success">✓ Oui</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge badge-warning">⏳ Non</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="detail-item">
                            <span class="label">Date création :</span>
                            <span class="value">${work.dateCreation}</span>
                        </div>
                        <c:if test="${not empty work.commentaire}">
                            <div class="detail-item">
                                <span class="label">Commentaire :</span>
                                <span class="value">${work.commentaire}</span>
                            </div>
                        </c:if>
                    </div>
                </div>
                
                <!-- Paiement rapide -->
                <c:if test="${work.montantRestant > 0}">
                    <div class="card highlight">
                        <div class="card-header">
                            <h2>💳 Effectuer un paiement</h2>
                        </div>
                        <div class="card-body">
                            <form action="${pageContext.request.contextPath}/payments/partial" method="post" class="payment-form">
                                <input type="hidden" name="workId" value="${work.id}">
                                
                                <div class="form-group">
                                    <label for="montant">Montant (max: ${work.montantRestant}€)</label>
                                    <input type="number" id="montant" name="montant" class="form-control"
                                           step="0.01" min="0.01" max="${work.montantRestant}" 
                                           value="${work.montantRestant}" required>
                                </div>
                                
                                <div class="form-group">
                                    <label for="modePaiement">Mode de paiement</label>
                                    <select id="modePaiement" name="modePaiement" class="form-control" required>
                                        <c:forEach var="mode" items="${modesPaiement}">
                                            <option value="${mode}">${mode.libelle}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                                
                                <div class="form-group">
                                    <label for="commentaire">Commentaire</label>
                                    <input type="text" id="commentaire" name="commentaire" class="form-control">
                                </div>
                                
                                <div class="form-row">
                                    <button type="submit" class="btn btn-success">
                                        💵 Paiement partiel
                                    </button>
                                    <button type="submit" formaction="${pageContext.request.contextPath}/payments/complete" 
                                            class="btn btn-primary">
                                        💳 Payer tout (${work.montantRestant}€)
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </c:if>
            </div>
            
            <!-- Lignes de travail -->
            <div class="card">
                <div class="card-header">
                    <h2>📋 Lignes de travail (${work.lignes.size()})</h2>
                </div>
                <div class="card-body">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Type</th>
                                <th>Description</th>
                                <th>Quantité</th>
                                <th>Tarif unitaire</th>
                                <th>Priorité</th>
                                <th>Montant</th>
                                <th>État</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="ligne" items="${work.lignes}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td><strong>${ligne.typeTravail.libelle}</strong></td>
                                    <td>${ligne.description}</td>
                                    <td>${ligne.quantite}</td>
                                    <td><fmt:formatNumber value="${ligne.tarifUnitaire}" type="currency" currencySymbol="€"/></td>
                                    <td>
                                        <span class="badge ${ligne.priorite == 'URGENTE' ? 'badge-danger' : 'badge-secondary'}">
                                            ${ligne.priorite}
                                        </span>
                                    </td>
                                    <td><strong><fmt:formatNumber value="${ligne.montantTotal}" type="currency" currencySymbol="€"/></strong></td>
                                    <td><span class="badge badge-${ligne.etat}">${ligne.etat.libelle}</span></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                        <tfoot>
                            <tr class="total-row">
                                <td colspan="6" class="text-right"><strong>TOTAL :</strong></td>
                                <td><strong><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></strong></td>
                                <td></td>
                            </tr>
                        </tfoot>
                    </table>
                </div>
            </div>
            
            <!-- Historique des paiements -->
            <div class="card">
                <div class="card-header">
                    <h2>💰 Historique des paiements</h2>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty payments}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Date</th>
                                        <th>Montant</th>
                                        <th>Mode</th>
                                        <th>Employé</th>
                                        <th>Commentaire</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="payment" items="${payments}">
                                        <tr>
                                            <td>${payment.numero}</td>
                                            <td>${payment.datePaiement}</td>
                                            <td class="text-success">
                                                <strong><fmt:formatNumber value="${payment.montant}" type="currency" currencySymbol="€"/></strong>
                                            </td>
                                            <td>${payment.modePaiement.libelle}</td>
                                            <td>${payment.employeNom}</td>
                                            <td>${payment.commentaire}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun paiement enregistré</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>