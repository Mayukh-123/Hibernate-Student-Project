<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student Login | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body class="auth-page">
<%@ include file="fragments/header.jspf" %>

<main class="auth-layout">
    <section class="auth-art">
        <span class="eyebrow">YOUR NEXT CHAPTER STARTS HERE</span>
        <h1>Learning is a journey.<br>Choose your direction.</h1>
        <p>Explore courses, discover new interests and build the skills that shape your future.</p>
        <div class="art-stat">
            <strong>One campus.</strong>
            <span>Endless possibilities.</span>
        </div>
    </section>

    <section class="auth-card">
        <span class="eyebrow">STUDENT PORTAL</span>
        <h2>Welcome back</h2>
        <p class="muted">Sign in to continue to your courses.</p>

        <c:if test="${not empty error}">
            <div class="alert alert-error"><c:out value="${error}"/></div>
        </c:if>
        <c:if test="${not empty success}">
            <div class="alert alert-success"><c:out value="${success}"/></div>
        </c:if>

        <form class="validate-form" action="${pageContext.request.contextPath}/login" method="post">
            <label for="email">Email address</label>
            <input id="email" name="email" type="email" autocomplete="username"
                   placeholder="you@example.com" required>

            <label for="password">Password</label>
            <input id="password" name="password" type="password"
                   autocomplete="current-password" placeholder="Your password" required>

            <button class="btn btn-primary btn-full" type="submit">Sign in</button>
        </form>

        <p class="auth-switch">New here?
            <a href="${pageContext.request.contextPath}/register">Create an account</a>
        </p>
    </section>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
