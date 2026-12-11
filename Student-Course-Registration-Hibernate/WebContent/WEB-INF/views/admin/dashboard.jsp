<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Admin Dashboard | CampusConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body>
<%@ include file="../fragments/header.jspf" %>

<main class="page-shell dashboard-shell">
    <section class="page-heading">
        <span class="eyebrow">ADMINISTRATION / OVERVIEW</span>
        <h1>Dashboard</h1>
        <p>Manage courses, monitor registrations and review student activity.</p>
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

    <section class="stats-grid">
        <div class="stat-card">
            <span>Courses</span>
            <strong><c:out value="${fn:length(courses)}"/></strong>
        </div>
        <div class="stat-card">
            <span>Students</span>
            <strong><c:out value="${fn:length(students)}"/></strong>
        </div>
        <div class="stat-card">
            <span>Registrations</span>
            <strong><c:out value="${fn:length(registrations)}"/></strong>
        </div>
    </section>

    <section class="panel">
        <div class="section-row">
            <div>
                <span class="eyebrow">COURSE MANAGEMENT</span>
                <h2>Add a course</h2>
            </div>
        </div>

        <form class="form-grid validate-form"
              action="${pageContext.request.contextPath}/admin/courses"
              method="post">
            <input type="hidden" name="action" value="add">

            <div>
                <label>Course name</label>
                <input name="name" type="text" maxlength="150" required>
            </div>
            <div>
                <label>Instructor</label>
                <input name="instructor" type="text" maxlength="100" required>
            </div>
            <div>
                <label>Duration</label>
                <input name="duration" type="text" placeholder="e.g. 8 Weeks" required>
            </div>
            <div>
                <label>Total seats</label>
                <input name="totalSeats" type="number" min="1" max="10000" required>
            </div>
            <div class="form-action">
                <button class="btn btn-primary" type="submit">Add course</button>
            </div>
        </form>
    </section>

    <section class="panel">
        <div class="section-row">
            <div>
                <span class="eyebrow">CATALOGUE</span>
                <h2>Manage courses</h2>
            </div>
        </div>

        <c:choose>
            <c:when test="${not empty courses}">
                <div class="table-wrap">
                    <table class="data-table">
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Course</th>
                            <th>Instructor</th>
                            <th>Duration</th>
                            <th>Total</th>
                            <th>Available</th>
                            <th>Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="course" items="${courses}">
                            <tr>
                                <td><c:out value="${course.id}"/></td>
                                <td><strong><c:out value="${course.name}"/></strong></td>
                                <td><c:out value="${course.instructor}"/></td>
                                <td><c:out value="${course.duration}"/></td>
                                <td><c:out value="${course.totalSeats}"/></td>
                                <td><c:out value="${course.availableSeats}"/></td>
                                <td>
                                    <details class="edit-details">
                                        <summary>Edit</summary>
                                        <form class="edit-form validate-form"
                                              action="${pageContext.request.contextPath}/admin/courses"
                                              method="post">
                                            <input type="hidden" name="action" value="update">
                                            <input type="hidden" name="id" value="${course.id}">
                                            <input name="name" value="<c:out value='${course.name}'/>"
                                                   maxlength="150" required>
                                            <input name="instructor"
                                                   value="<c:out value='${course.instructor}'/>"
                                                   maxlength="100" required>
                                            <input name="duration"
                                                   value="<c:out value='${course.duration}'/>" required>
                                            <input name="totalSeats" type="number" min="1"
                                                   value="${course.totalSeats}" required>
                                            <button class="btn btn-small btn-primary" type="submit">
                                                Save changes
                                            </button>
                                        </form>
                                    </details>

                                    <form class="inline-form confirm-delete"
                                          action="${pageContext.request.contextPath}/admin/courses"
                                          method="post">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${course.id}">
                                        <button class="btn btn-small btn-danger" type="submit">
                                            Delete
                                        </button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:when>
            <c:otherwise>
                <p class="muted">No courses have been created yet.</p>
            </c:otherwise>
        </c:choose>
    </section>

    <section class="panel">
        <span class="eyebrow">ENROLMENT ANALYTICS</span>
        <h2>Course-wise registration report</h2>
        <div class="table-wrap">
            <table class="data-table">
                <thead>
                <tr>
                    <th>Course</th>
                    <th>Instructor</th>
                    <th>Registered students</th>
                    <th>Total seats</th>
                    <th>Available seats</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="row" items="${report}">
                    <tr>
                        <td><c:out value="${row.name}"/></td>
                        <td><c:out value="${row.instructor}"/></td>
                        <td><c:out value="${row.registeredCount}"/></td>
                        <td><c:out value="${row.totalSeats}"/></td>
                        <td><c:out value="${row.availableSeats}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </section>

    <section class="panel">
        <span class="eyebrow">STUDENT DIRECTORY</span>
        <h2>Registered students</h2>
        <div class="table-wrap">
            <table class="data-table">
                <thead>
                <tr><th>ID</th><th>Name</th><th>Email</th><th>Mobile</th></tr>
                </thead>
                <tbody>
                <c:forEach var="student" items="${students}">
                    <tr>
                        <td><c:out value="${student.id}"/></td>
                        <td><c:out value="${student.name}"/></td>
                        <td><c:out value="${student.email}"/></td>
                        <td><c:out value="${student.mobile}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </section>

    <section class="panel">
        <span class="eyebrow">REGISTRATION RECORDS</span>
        <h2>All registrations</h2>
        <div class="table-wrap">
            <table class="data-table">
                <thead>
                <tr>
                    <th>Registration ID</th>
                    <th>Student</th>
                    <th>Student email</th>
                    <th>Course</th>
                    <th>Date</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="registration" items="${registrations}">
                    <tr>
                        <td><c:out value="${registration.id}"/></td>
                        <td><c:out value="${registration.studentName}"/></td>
                        <td><c:out value="${registration.studentEmail}"/></td>
                        <td><c:out value="${registration.courseName}"/></td>
                        <td><c:out value="${registration.registrationDate}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </section>
</main>

<%@ include file="../fragments/footer.jspf" %>
</body>
</html>
