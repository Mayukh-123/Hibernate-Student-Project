<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>My Courses | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body>
<%@ include file="fragments/header.jspf" %>

<main class="page-shell">
    <section class="page-heading">
        <span class="eyebrow">YOUR LEARNING SPACE</span>
        <h1>My Courses</h1>
        <p>All the courses you have successfully registered for.</p>
    </section>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}"/></div>
    </c:if>

    <c:choose>
        <c:when test="${not empty registrations}">
            <div class="table-wrap">
                <table class="data-table">
                    <thead>
                    <tr>
                        <th>Course</th>
                        <th>Instructor</th>
                        <th>Duration</th>
                        <th>Registration date</th>
                        <th>Registration ID</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="registration" items="${registrations}">
                        <tr>
                            <td><strong><c:out value="${registration.courseName}"/></strong></td>
                            <td><c:out value="${registration.instructor}"/></td>
                            <td><c:out value="${registration.duration}"/></td>
                            <td><c:out value="${registration.registrationDate}"/></td>
                            <td>#<c:out value="${registration.id}"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <h3>Your learning list is waiting.</h3>
                <p>You have not registered for any courses yet.</p>
                <a class="btn btn-primary"
                   href="${pageContext.request.contextPath}/courses">Explore courses</a>
            </div>
        </c:otherwise>
    </c:choose>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
