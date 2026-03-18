<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des Centres de Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="welcome-page">
            <h1>🖨️ Gestion des Centres de Photocopie</h1>
            <p>Application distribuée de gestion des travaux de photocopie</p>
            
            <div class="welcome-buttons">
                <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-large">
                    Se connecter
                </a>
            </div>
            
            <div class="features">
                <h3>Fonctionnalités</h3>
                <ul>
                    <li>✅ Gestion multi-centres</li>
                    <li>✅ Travaux simples et composites</li>
                    <li>✅ Paiements partiels et complets</li>
                    <li>✅ Caisse journalière</li>
                    <li>✅ Programme de fidélité</li>
                </ul>
            </div>
            
            <div class="tech-info">
                <h4>Technologies utilisées</h4>
                <p>Java RMI • Servlets 4.0 • JSP 2.3 • Tomcat 9 • JDK 11</p>
            </div>
        </div>
    </div>
</body>
</html>