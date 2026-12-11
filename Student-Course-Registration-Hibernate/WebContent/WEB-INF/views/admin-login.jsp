<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Administrator Login | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body class="auth-page admin-auth">
<%@ include file="fragments/header.jspf" %>

<main class="auth-layout single-auth">
    <section class="auth-card">
        <span class="eyebrow">ADMINISTRATION</span>
        <h2>Administrator sign in</h2>
        <p class="muted">Access course and registration management.</p>

        <c:if test="${not empty error}">
            <div class="alert alert-error"><c:out value="${error}"/></div>
        </c:if>

        <form class="validate-form"
              action="${pageContext.request.contextPath}/admin/login" method="post">

            <label for="email">Administrator email</label>
            <input id="email" name="email" type="email"
                   autocomplete="username" required>

            <label for="password">Password</label>
            <input id="password" name="password" type="password"
                   autocomplete="current-password" required>

            <button class="btn btn-primary btn-full" type="submit">
                Sign in to dashboard
            </button>
        </form>

        <p class="auth-switch">
            <a href="${pageContext.request.contextPath}/index.jsp">Back to home</a>
        </p>
    </section>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
