<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>CampusConnect | Find Your Next Chapter</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=5">
</head>
<body>
<header class="site-header">
    <a class="brand" href="${pageContext.request.contextPath}/index.jsp">
        <span class="brand-mark">C</span> CampusConnect
    </a>
    <nav class="main-nav">
        <a href="${pageContext.request.contextPath}/login">Student Login</a>
        <a class="nav-cta" href="${pageContext.request.contextPath}/register">Join the campus</a>
        <a href="${pageContext.request.contextPath}/admin/login">Administration</a>
    </nav>
</header>

<main>
    <section class="hero">
        <div class="hero-copy">
            <span class="eyebrow">A NEW SEMESTER. A WORLD OF POSSIBILITIES.</span>
            <h1>Find your next<br><span>chapter here.</span></h1>
            <p>
                Your academic journey deserves more than a timetable.
                Discover courses, explore new interests and reserve your
                place in the subjects that move you forward.
            </p>
            <div class="hero-actions">
                <a class="btn btn-primary" href="${pageContext.request.contextPath}/register">
                    Begin your journey
                </a>
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/login">
                    Student sign in
                </a>
            </div>
            <div class="hero-note">
                <span class="note-dot"></span>
                One place for your entire course-registration journey.
            </div>
        </div>

        <div class="hero-visual">
            <div class="visual-card">
                <span class="visual-label">THE ART OF LEARNING</span>
                <div class="visual-orbit">
                    <div class="orbit-center">CC</div>
                    <span class="orbit-node node-one">Technology</span>
                    <span class="orbit-node node-two">Creativity</span>
                    <span class="orbit-node node-three">Discovery</span>
                </div>
                <h3>Make curiosity count.</h3>
                <p>Choose a subject. Find your direction. Start something new.</p>
            </div>
            <div class="floating-note floating-top">A little curiosity goes a long way ✦</div>
            <div class="floating-note floating-bottom">Your future, one course at a time.</div>
        </div>
    </section>

    <section class="feature-strip">
        <article>
            <span>01 / DISCOVER</span>
            <strong>Explore freely.</strong>
            <p>Find courses by subject, instructor and availability.</p>
        </article>
        <article>
            <span>02 / RESERVE</span>
            <strong>Save your seat.</strong>
            <p>Register securely while seats are available.</p>
        </article>
        <article>
            <span>03 / ORGANIZE</span>
            <strong>Stay on track.</strong>
            <p>Keep your registered courses in one simple space.</p>
        </article>
    </section>
</main>

<footer class="site-footer">
    <span>CampusConnect · Student Course Registration</span>
    <span>Learn something worth remembering.</span>
</footer>
</body>
</html>