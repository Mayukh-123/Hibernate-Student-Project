<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Create Account | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body class="auth-page">
<%@ include file="fragments/header.jspf" %>

<main class="auth-layout register-layout">
    <section class="auth-art">
        <span class="eyebrow">JOIN THE COMMUNITY</span>
        <h1>Your future<br>has a classroom.</h1>
        <p>Create your student account and get access to courses selected for your academic journey.</p>
        <div class="art-stat">
            <strong>Explore. Register. Grow.</strong>
            <span>Your learning journey begins here.</span>
        </div>
    </section>

    <section class="auth-card">
        <span class="eyebrow">STUDENT REGISTRATION</span>
        <h2>Create your account</h2>
        <p class="muted">Enter your details to get started.</p>

        <c:if test="${not empty error}">
            <div class="alert alert-error"><c:out value="${error}"/></div>
        </c:if>

        <form class="validate-form" data-password-check="true"
              action="${pageContext.request.contextPath}/register" method="post">

            <label for="name">Full name</label>
            <input id="name" name="name" type="text" maxlength="100"
                   placeholder="Your full name" autocomplete="name" required>

            <label for="email">Email address</label>
            <input id="email" name="email" type="email" maxlength="150"
                   placeholder="you@example.com" autocomplete="email" required>

            <label for="mobile">Mobile number</label>
            <input id="mobile" name="mobile" type="tel" minlength="10"
                   maxlength="15" pattern="[0-9]{10,15}"
                   placeholder="10â€“15 digit mobile number" required>

            <label for="password">Create password</label>
            <input id="password" name="password" type="password"
                   minlength="8" autocomplete="new-password"
                   placeholder="At least 8 characters" required>

            <label for="confirmPassword">Confirm password</label>
            <input id="confirmPassword" name="confirmPassword" type="password"
                   minlength="8" autocomplete="new-password"
                   placeholder="Enter password again" required>

            <button class="btn btn-primary btn-full" type="submit">
                Create student account
            </button>
        </form>

        <p class="auth-switch">Already registered?
            <a href="${pageContext.request.contextPath}/login">Sign in</a>
        </p>
    </section>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
