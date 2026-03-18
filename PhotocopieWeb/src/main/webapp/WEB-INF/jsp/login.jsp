<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - Photocopie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="login-box">
            <h2>🖨️ Connexion</h2>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/login" method="post">
                <div class="form-group">
                    <label for="username">Nom d'utilisateur</label>
                    <input type="text" id="username" name="username" 
                           class="form-control" required autofocus
                           placeholder="Entrez votre nom d'utilisateur">
                </div>
                
                <div class="form-group">
                    <label for="password">Mot de passe</label>
                    <input type="password" id="password" name="password" 
                           class="form-control" required
                           placeholder="Entrez votre mot de passe">
                </div>
                
                <button type="submit" class="btn btn-primary btn-block">
                    Se connecter
                </button>
            </form>
            
            <div class="login-help">
                <h4>Comptes de test :</h4>
                <table class="table-small">
                    <tr><td>Admin</td><td><code>admin / admin123</code></td></tr>
                    <tr><td>Responsable</td><td><code>resp1 / resp123</code></td></tr>
                    <tr><td>Employé</td><td><code>emp1 / emp123</code></td></tr>
                    <tr><td>Client</td><td><code>client1 / client123</code></td></tr>
                </table>
            </div>
        </div>
    </div>
</body>
</html>