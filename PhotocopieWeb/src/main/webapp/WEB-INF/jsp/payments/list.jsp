<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${not empty title ? title : 'Paiements'} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>💰 ${not empty title ? title : 'Gestion des paiements'}</h1>
                <div class="header-actions">
                    <a href="${pageContext.request.contextPath}/payments/create" class="btn btn-primary">
                        ➕ Nouveau paiement
                    </a>
                    <a href="${pageContext.request.contextPath}/payments/daily-cash" class="btn btn-info">
                        📈 Caisse du jour
                    </a>
                </div>
            </header>
            
            <c:if test="${not empty sessionScope.success}">
                <div class="alert alert-success">${sessionScope.success}</div>
                <c:remove var="success" scope="session"/>
            </c:if>
            
            <div class="card">
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty payments}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Date</th>
                                        <th>Travail</th>
                                        <th>Client</th>
                                        <th>Centre</th>
                                        <th>Montant</th>
                                        <th>Mode</th>
                                        <th>Employé</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="payment" items="${payments}">
                                        <tr>
                                            <td><strong>${payment.numero}</strong></td>
                                            <td>${payment.datePaiement.toLocalDate()}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/works/view/${payment.workId}">
                                                    ${payment.workNumero}
                                                </a>
                                            </td>
                                            <td>${payment.clientNom}</td>
                                            <td>${payment.centerNom}</td>
                                            <td class="text-success">
                                                <strong><fmt:formatNumber value="${payment.montant}" type="currency" currencySymbol="€"/></strong>
                                            </td>
                                            <td>
                                                <span class="badge badge-mode-${payment.modePaiement}">
                                                    ${payment.modePaiement.libelle}
                                                </span>
                                            </td>
                                            <td>${payment.employeNom}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/payments/view/${payment.id}" 
                                                   class="btn btn-small btn-info">Voir</a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun paiement trouvé</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>