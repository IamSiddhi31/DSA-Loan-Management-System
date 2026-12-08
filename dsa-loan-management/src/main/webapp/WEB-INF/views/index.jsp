
<%@ include file="common.jspf" %>

<!DOCTYPE html>
<html>
<head>
    <title>DSA | Loan Services</title>
    <link rel="stylesheet" href="/style.css">
</head>

<body>

    <nav>
        <a class="brand" href="/">DSA<span>.</span></a>
        <div>
            <a href="/">Home</a>
            <a href="/login">Customer Login</a>
            <a href="/register">Register</a>
            <a href="/agent/login">Agent</a>
            <a href="/admin/login">Admin</a>
        </div>
    </nav>

    <main class="hero">
        <section>
            <p class="eyebrow">YOUR LOAN. OUR GUIDANCE.</p>

            <h1>Find the right loan.<br>
                <span>Move forward with confidence.</span>
            </h1>

            <p>Explore loan options and track your application with a dedicated Direct Selling Agent.</p>

            <a class="btn" href="/register">Get Started</a>
            <a class="btn secondary" href="/login">Track Application</a>
        </section>

        <aside class="hero-card">
            <div class="round-icon">$</div>
            <h2>Loan assistance, made simpler</h2>
            <p>Home | Personal | Business | Education | Vehicle</p>
            <small>Demo application — final loan approval is always made by the bank.</small>
        </aside>
    </main>

    <!-- Application Status Section -->
    <section class="section">

        <h2>Application Overview</h2>
        <p>Current status of loan applications</p>

        <div class="status-cards">

            <article class="status-card submitted">
                <h3>Submitted</h3>
                <h1>${submittedCount}</h1>
                <p>Applications Submitted</p>
            </article>

            <article class="status-card review">
                <h3>Under Review</h3>
                <h1>${underReviewCount}</h1>
                <p>Applications Under Review</p>
            </article>

            <article class="status-card approved">
                <h3>Approved</h3>
                <h1>${approvedCount}</h1>
                <p>Applications Approved</p>
            </article>

            <article class="status-card rejected">
                <h3>Rejected</h3>
                <h1>${rejectedCount}</h1>
                <p>Applications Rejected</p>
            </article>

            <article class="status-card disbursed">
                <h3>Disbursed</h3>
                <h1>${disbursedCount}</h1>
                <p>Loans Disbursed</p>
            </article>

        </div>
    </section>

    <!-- Loan Products -->
    <section class="section">

        <h2>Loan products</h2>

        <div class="cards">
            <c:forEach items="${loanTypes}" var="l">

                <article class="card">
                    <h3>${l.loanName}</h3>
                    <p>${l.description}</p>
                    <small>Maximum tenure: ${l.maxTenureMonths} months</small>
                </article>

            </c:forEach>
        </div>

    </section>

</body>
</html>
