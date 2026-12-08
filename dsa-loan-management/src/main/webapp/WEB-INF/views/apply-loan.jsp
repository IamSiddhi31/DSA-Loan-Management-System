
<%@ include file="common.jspf" %>

<!DOCTYPE html>
<html>
<head>
    <title>Apply for Loan</title>
    <link rel="stylesheet" href="/style.css">
</head>

<body>

    <jsp:include page="nav.jsp" />

    <div class="form-wrap wide">

        <h2>New Loan Application</h2>

        <p class="success">${success}</p>
        <p class="error">${error}</p>

        <form method="post" action="/loan/apply">

            <label>Select Bank</label>
            <select name="bankId" required>
                <option value="">Choose bank</option>
                <c:forEach items="${banks}" var="b">
                    <option value="${b.id}">
                        ${b.bankName} - ${b.branch}
                    </option>
                </c:forEach>
            </select>

            <label>Loan Type</label>
            <select name="loanTypeId" required>
                <option value="">Choose loan</option>
                <c:forEach items="${loanTypes}" var="l">
                    <option value="${l.id}">
                        ${l.loanName} (${l.minAmount} - ${l.maxAmount})
                    </option>
                </c:forEach>
            </select>

            <label>Select DSA Agent</label>
            <select name="agentId" required>
                <option value="">Choose Agent</option>
                <c:forEach items="${agents}" var="a">
                    <option value="${a.id}">
                        ${a.fullName} - ${a.agentCode}
                    </option>
                </c:forEach>
            </select>

            <label>Requested Amount (INR)</label>
            <input type="number" name="requestedAmount"
                   min="1" step="1000" required>

            <label>Tenure (months)</label>
            <input type="number" name="tenureMonths"
                   min="1" required>

            <label>Employment Type</label>
            <select name="employmentType" required>
                <option>Salaried</option>
                <option>Self-Employed</option>
                <option>Business</option>
            </select>

            <label>Monthly Income (INR)</label>
            <input type="number" name="monthlyIncome"
                   min="1" step="500" required>

            <button class="btn">Submit Application</button>

        </form>

    </div>

</body>
</html>
