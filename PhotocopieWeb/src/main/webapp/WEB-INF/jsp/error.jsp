<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Erreur - Photocopie</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="error-page">
            <h1>❌ Erreur</h1>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    <strong>Message: </strong> ${error}
                </div>
            </c:if>
            
            <c:if test="${not empty pageContext.exception}">
                <div class="alert alert-danger">
                    <strong>Exception: </strong> ${pageContext.exception.message}
                </div>
            </c:if>
            
            <p>Une erreur s'est produite lors du traitement de votre demande.</p>
            
            <div class="error-actions">
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">
                    Retour au tableau de bord
                </a>
                <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">
                    Se reconnecter
                </a>
            </div>
            
            <!-- Debug info pour développement -->
            <c:if test="${not empty pageContext.exception}">
                <details style="margin-top: 30px; text-align: left; max-width: 800px; margin-left: auto; margin-right:  auto;">
                    <summary style="cursor: pointer; padding: 10px; background:  #f1f1f1; border-radius: 5px;">
                        🔧 Détails techniques (cliquer pour voir)
                    </summary>
                    <pre style="background: #2c3e50; color: #ecf0f1; padding: 15px; overflow:  auto; max-height: 400px; border-radius: 5px; margin-top: 10px; font-size: 12px;"><%
                        if (exception != null) {
                            java.io.StringWriter sw = new java.io.StringWriter();
                            exception.printStackTrace(new java.io.PrintWriter(sw));
                            out.print(sw.toString());
                        }
                    %></pre>
                </details>
            </c:if>
        </div>
    </div>
</body>
</html>