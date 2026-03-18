<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Caisse journalière - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
        <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>📈 Caisse journalière</h1>
            </header>
            
            <!-- Sélection date et centre -->
            <div class="card">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/payments/daily-cash" method="get" class="filter-form">
                        <c:if test="${not empty centers}">
                            <div class="form-group">
                                <label for="centerId">Centre</label>
                                <select id="centerId" name="centerId" class="form-control">
                                    <c:forEach var="center" items="${centers}">
                                        <option value="${center.id}" ${selectedCenterId == center.id ?  'selected' : ''}>
                                            ${center.nom}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </c:if>
                        <div class="form-group">
                            <label for="date">Date</label>
                            <input type="date" id="date" name="date" class="form-control" 
                                   value="${selectedDate}">
                        </div>
                        <button type="submit" class="btn btn-primary">Afficher</button>
                    </form>
                </div>
            </div>
            
            <c:if test="${not empty caisse}">
                <!-- Résumé de la caisse -->
                <div class="caisse-header">
                    <h2>📅 ${caisse.date} - ${caisse.centerNom}</h2>
                </div>
                
                <div class="stats-grid">
                    <div class="stat-card highlight">
                        <div class="stat-icon">💰</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalGeneral}" type="currency" currencySymbol="€"/></h3>
                            <p>Total général</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">💵</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalEspeces}" type="currency" currencySymbol="€"/></h3>
                            <p>Espèces</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">💳</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalCarteBancaire}" type="currency" currencySymbol="€"/></h3>
                            <p>Carte bancaire</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">🏦</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalVirement}" type="currency" currencySymbol="€"/></h3>
                            <p>Virement</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">📝</div>
                        <div class="stat-info">
                            <h3><fmt:formatNumber value="${caisse.totalCheque}" type="currency" currencySymbol="€"/></h3>
                            <p>Chèque</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">🧾</div>
                        <div class="stat-info">
                            <h3>${caisse.nombrePaiements}</h3>
                            <p>Nb paiements</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✅</div>
                        <div class="stat-info">
                            <h3>${caisse.nombreTravauxTermines}</h3>
                            <p>Travaux terminés</p>
                        </div>
                    </div>
                </div>
                
                <!-- Détail des paiements -->
                <div class="card">
                    <div class="card-header">
                        <h2>📋 Détail des paiements</h2>
                    </div>
                    <div class="card-body">
                        <c:choose>
                            <c:when test="${not empty caisse.paiements}">
                                <table class="table">
                                    <thead>
                                        <tr>
                                            <th>N°</th>
                                            <th>Heure</th>
                                            <th>Travail</th>
                                            <th>Client</th>
                                            <th>Montant</th>
                                            <th>Mode</th>
                                            <th>Employé</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="payment" items="${caisse.paiements}">
                                            <tr>
                                                <td>${payment.numero}</td>
                                                <td>${payment.datePaiement.toLocalTime()}</td>
                                                <td>${payment.workNumero}</td>
                                                <td>${payment.clientNom}</td>
                                                <td class="text-success">
                                                    <strong><fmt:formatNumber value="${payment.montant}" type="currency" currencySymbol="€"/></strong>
                                                </td>
                                                <td>
                                                    <span class="badge badge-mode-${payment.modePaiement}">
                                                        ${payment.modePaiement.libelle}
                                                    </span>
                                                </td>
                                                <td>${payment.employeNom}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                    <tfoot>
                                        <tr class="total-row">
                                            <td colspan="4" class="text-right"><strong>TOTAL :</strong></td>
                                            <td class="text-success">
                                                <strong><fmt:formatNumber value="${caisse.totalGeneral}" type="currency" currencySymbol="€"/></strong>
                                            </td>
                                            <td colspan="2"></td>
                                        </tr>
                                    </tfoot>
                                </table>
                            </c:when>
                            <c:otherwise>
                                <p class="empty-message">Aucun paiement pour cette date</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </c:if>
            
            <c:if test="${empty caisse && not empty error}">
                <div class="alert alert-warning">${error}</div>
            </c:if>
        </div>
    </div>
</body>
</html>