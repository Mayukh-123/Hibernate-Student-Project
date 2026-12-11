<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Explore Courses | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body>
<%@ include file="fragments/header.jspf" %>

<main class="page-shell">
    <section class="page-heading">
        <span class="eyebrow">THE COURSE COLLECTION</span>
        <h1>Something worth learning.</h1>
        <p>Browse the catalogue, discover your interests and find a seat in your next course.</p>
    </section>

    <c:if test="${not empty sessionScope.flashMessage}">
        <div class="alert ${sessionScope.flashType eq 'success' ? 'alert-success' : 'alert-error'}">
            <c:out value="${sessionScope.flashMessage}"/>
        </div>
        <c:remove var="flashMessage" scope="session"/>
        <c:remove var="flashType" scope="session"/>
    </c:if>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form class="filter-bar" action="${pageContext.request.contextPath}/courses" method="get">
        <input type="search" name="q" value="<c:out value='${searchTerm}'/>"
               placeholder="Search courses or instructors">
        <select name="available">
            <option value="">Every course</option>
            <option value="yes" ${availableOnly eq 'yes' ? 'selected' : ''}>Seats available</option>
        </select>
        <select name="sort">
            <option value="name">Alphabetical order</option>
            <option value="seats">Most seats available</option>
        </select>
        <button class="btn btn-primary" type="submit">Find courses</button>
    </form>

    <div class="section-row">
        <h2>Explore the catalogue</h2>
        <span class="muted">Availability updates live</span>
    </div>

    <c:choose>
        <c:when test="${not empty courses}">
            <div class="course-grid">
                <c:forEach var="course" items="${courses}">
                    <article class="course-card" data-course-card="${course.id}">
                        <div class="course-card-top">
                            <span class="course-tag">COLLECTION / <c:out value="${course.id}"/></span>
                            <span class="seat-pill" data-course-id="${course.id}">Checking seats...</span>
                        </div>

                        <h3><c:out value="${course.name}"/></h3>
                        <p class="course-instructor">
                            Guided by <strong><c:out value="${course.instructor}"/></strong>
                        </p>

                        <div class="course-meta">
                            <span>Duration</span>
                            <strong><c:out value="${course.duration}"/></strong>
                        </div>
                        <div class="course-meta">
                            <span>Total seats</span>
                            <strong><c:out value="${course.totalSeats}"/></strong>
                        </div>

                        <div class="seat-meter"
                             data-course-id="${course.id}"
                             data-available="${course.availableSeats}"
                             data-total="${course.totalSeats}">
                            <div class="seat-meter-fill"></div>
                        </div>
                        <div class="seat-meter-copy">
                            <span>Seat availability</span>
                            <strong class="seat-number">
                                <c:out value="${course.availableSeats}"/> / <c:out value="${course.totalSeats}"/>
                            </strong>
                        </div>
                        <div class="seat-status" data-course-id="${course.id}" aria-live="polite">
                            Refreshing current availability...
                        </div>

                        <form class="registration-form"
                              action="${pageContext.request.contextPath}/register-course"
                              method="post">
                            <input type="hidden" name="courseId" value="${course.id}">
                            <button class="btn btn-primary btn-full register-button"
                                    type="submit" ${course.availableSeats le 0 ? 'disabled' : ''}>
                                Reserve my seat
                            </button>
                        </form>
                    </article>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <h3>Nothing in this collection yet.</h3>
                <p>Try another search, or come back when new courses are added.</p>
            </div>
        </c:otherwise>
    </c:choose>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>