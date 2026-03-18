<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouveau paiement - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>💳 Nouveau paiement</h1>
            </header>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <div class="card">
                <div class="card-header">
                    <h2>Sélectionner un travail à payer</h2>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty works}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N° Travail</th>
                                        <th>Client</th>
                                        <th>Montant total</th>
                                        <th>Déjà payé</th>
                                        <th>Reste à payer</th>
                                        <th>État</th>
                                        <th>Action</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="work" items="${works}">
                                        <tr>
                                            <td><strong>${work.numero}</strong></td>
                                            <td>${work.clientNom}</td>
                                            <td><fmt:formatNumber value="${work.montantTotal}" type="currency" currencySymbol="€"/></td>
                                            <td class="text-success">
                                                <fmt:formatNumber value="${work.montantPaye}" type="currency" currencySymbol="€"/>
                                            </td>
                                            <td class="text-danger">
                                                <strong><fmt:formatNumber value="${work.montantRestant}" type="currency" currencySymbol="€"/></strong>
                                            </td>
                                            <td><span class="badge badge-${work.etat}">${work.etat.libelle}</span></td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/payments/for-work/${work.id}" 
                                                   class="btn btn-small btn-success">
                                                    💰 Payer
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">🎉 Aucun travail en attente de paiement</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>