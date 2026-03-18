<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<nav class="sidebar">
    <div class="sidebar-header">
        <h3>🖨️ Photocopie</h3>
        <p>
            <c:choose>
                <c:when test="${sessionScope.currentUser.role == 'SUPER_ADMIN'}">Super Admin</c:when>
                <c:when test="${sessionScope.currentUser.role == 'RESPONSABLE'}">Responsable</c:when>
                <c:when test="${sessionScope.currentUser.role == 'EMPLOYE'}">Employé</c:when>
                <c:when test="${sessionScope.currentUser.role == 'CLIENT'}">Client</c:when>
                <c:otherwise>Utilisateur</c:otherwise>
            </c:choose>
        </p>
    </div>
    
    <ul class="sidebar-menu">
        <!-- ========== DASHBOARD - Tous les utilisateurs ========== -->
        <li class="${activePage == 'dashboard' ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/dashboard">📊 Dashboard</a>
        </li>
        
        <!-- ========== SUPER ADMIN :  Accès complet ========== -->
        <c:if test="${sessionScope.currentUser.role == 'SUPER_ADMIN'}">
            <li class="${activePage == 'users' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/users">👥 Utilisateurs</a>
            </li>
            <li class="${activePage == 'centers' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/centers">🏢 Centres</a>
            </li>
            <li class="${activePage == 'works' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works">📋 Travaux</a>
            </li>
            <li class="${activePage == 'payments' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/payments">💰 Paiements</a>
            </li>
            <li class="${activePage == 'daily-cash' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/payments/daily-cash">📈 Caisse</a>
            </li>
        </c:if>
        
        <!-- ========== RESPONSABLE : Gestion du centre ========== -->
        <c:if test="${sessionScope.currentUser.role == 'RESPONSABLE'}">
            <li class="${activePage == 'works' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works">📋 Travaux</a>
            </li>
            <li class="${activePage == 'pending' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works/pending">⏳ À valider</a>
            </li>
            <li class="${activePage == 'payments' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/payments">💰 Paiements</a>
            </li>
            <li class="${activePage == 'daily-cash' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/payments/daily-cash">📈 Caisse du jour</a>
            </li>
        </c:if>
        
        <!-- ========== EMPLOYE : Création travaux et paiements ========== -->
        <c:if test="${sessionScope.currentUser.role == 'EMPLOYE'}">
            <li class="${activePage == 'create-simple' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works/create-simple">➕ Travail simple</a>
            </li>
            <li class="${activePage == 'create-composite' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works/create-composite">➕ Travail composite</a>
            </li>
            <li class="${activePage == 'my-works' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works/my-works">📋 Mes travaux</a>
            </li>
            <li class="${activePage == 'payments' ? 'active' :  ''}">
                <a href="${pageContext.request.contextPath}/payments/create">💰 Encaisser</a>
            </li>
        </c:if>
        
        <!-- ========== CLIENT : Consultation uniquement ========== -->
        <c:if test="${sessionScope.currentUser.role == 'CLIENT'}">
            <li class="${activePage == 'my-works' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/works/my-works">📋 Mes travaux</a>
            </li>
            <li class="${activePage == 'my-payments' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/payments/my-payments">💰 Mes paiements</a>
            </li>
        </c:if>
        
        <!-- ========== DECONNEXION - Tous les utilisateurs ========== -->
        <li class="logout">
            <a href="${pageContext.request.contextPath}/logout">🚪 Déconnexion</a>
        </li>
    </ul>
</nav>