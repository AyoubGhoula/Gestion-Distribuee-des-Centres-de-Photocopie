<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Paiement ${payment.numero} - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="wrapper">
         <!-- INCLUSION DE LA SIDEBAR -->
        <c:set var="activePage" value="dashboard" scope="request"/>
        <%@ include file="/WEB-INF/jsp/includes/sidebar.jsp" %>
        
        <div class="main-content">
            <header class="header">
                <h1>🧾 Paiement ${payment.numero}</h1>
                <a href="${pageContext.request.contextPath}/payments" class="btn btn-secondary">← Retour</a>
            </header>
            
            <div class="card receipt">
                <div class="card-header text-center">
                    <h2>🖨️ REÇU DE PAIEMENT</h2>
                    <p class="receipt-number">N° ${payment.numero}</p>
                </div>
                <div class="card-body">
                    <div class="receipt-details">
                        <div class="detail-row">
                            <span class="label">Date :</span>
                            <span class="value">${payment.datePaiement}</span>
                        </div>
                        <div class="detail-row">
                            <span class="label">Centre :</span>
                            <span class="value">${payment.centerNom}</span>
                        </div>
                        <hr>
                        <div class="detail-row">
                            <span class="label">Client :</span>
                            <span class="value">${payment.clientNom}</span>
                        </div>
                        <div class="detail-row">
                            <span class="label">Travail :</span>
                            <span class="value">
                                <a href="${pageContext.request.contextPath}/works/view/${payment.workId}">
                                    ${payment.workNumero}
                                </a>
                            </span>
                        </div>
                        <hr>
                        <div class="detail-row highlight">
                            <span class="label">Montant payé :</span>
                            <span class="value amount">
                                <fmt:formatNumber value="${payment.montant}" type="currency" currencySymbol="€"/>
                            </span>
                        </div>
                        <div class="detail-row">
                            <span class="label">Mode de paiement :</span>
                            <span class="badge badge-mode-${payment.modePaiement}">
                                ${payment.modePaiement.libelle}
                            </span>
                        </div>
                        <hr>
                        <div class="detail-row">
                            <span class="label">Encaissé par :</span>
                            <span class="value">${payment.employeNom}</span>
                        </div>
                        <c:if test="${not empty payment.commentaire}">
                            <div class="detail-row">
                                <span class="label">Commentaire :</span>
                                <span class="value">${payment.commentaire}</span>
                            </div>
                        </c:if>
                    </div>
                </div>
                <div class="card-footer text-center">
                    <p>Merci de votre confiance !</p>
                    <button onclick="window.print()" class="btn btn-secondary">🖨️ Imprimer</button>
                </div>
            </div>
        </div>
    </div>
</body>
</html>