<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${not empty title ? title : 'Travaux'} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>📋 ${not empty title ? title : 'Gestion des travaux'}</h1>
                <div class="header-actions">
                    <a href="${pageContext.request.contextPath}/works/create-simple" class="btn btn-primary">
                        ➕ Travail simple
                    </a>
                    <a href="${pageContext.request.contextPath}/works/create-composite" class="btn btn-primary">
                        ➕ Travail composite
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
                        <c:when test="${not empty works}">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>N°</th>
                                        <th>Date</th>
                                        <th>Client</th>
                                        <th>Centre</th>
                                        <th>Type</th>
                                        <th>Montant</th>
                                        <th>Payé</th>
                                        <th>Reste</th>
                                        <th>État</th>
                                        <th>Validé</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="work" items="${works}">
                                        <tr class="${work.montantRestant > 0 ? 'warning-row' : ''}">
                                            <td><strong>${work.numero}</strong></td>
                                            <td>${work.dateCreation.toLocalDate()}</td>
                                            <td>${work.clientNom}</td>
                                            <td>${work.centerNom}</td>
                                            <td>
                                                <span class="badge ${work.composite ? 'badge-info' : 'badge-secondary'}">
                                                    ${work.composite ? 'Composite' : 'Simple'}
                                                </span>
                                            </td>
                                            <td><fmt:formatNumber value="${work.montantTotal}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €</td>
                                            <td class="text-success">
                                                <fmt:formatNumber value="${work.montantPaye}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €
                                            </td>
                                            <td class="${work.montantRestant > 0 ? 'text-danger' : 'text-success'}">
                                                <fmt:formatNumber value="${work.montantRestant}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €
                                            </td>
                                            <td>
                                                <span class="badge badge-${work.etat}">${work.etat.libelle}</span>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${work.valideParResponsable}">
                                                        <span class="badge badge-success">✓ Oui</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge badge-warning">⏳ Non</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="actions-cell">
                                                <a href="${pageContext.request.contextPath}/works/view/${work.id}" 
                                                   class="btn btn-small btn-info">Voir</a>
                                                <c:if test="${work.montantRestant > 0}">
                                                    <a href="${pageContext.request.contextPath}/payments/for-work/${work.id}" 
                                                       class="btn btn-small btn-success">Payer</a>
                                                </c:if>
                                                <c:if test="${! work.valideParResponsable && sessionScope.currentUser.role == 'RESPONSABLE'}">
                                                    <a href="${pageContext.request.contextPath}/works/validate/${work.id}" 
                                                       class="btn btn-small btn-primary">Valider</a>
                                                </c:if>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:when>
                        <c:otherwise>
                            <p class="empty-message">Aucun travail trouvé</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>