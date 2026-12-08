
<%@ include file="common.jspf" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="/style.css">
</head>

<body>

<jsp:include page="nav.jsp"/>

<main class="dashboard">

    <h1>Admin Dashboard</h1>

    <div class="stats">

        <div>
            <b>${customerCount}</b>
            <span>Customers</span>
        </div>

        <div>
            <b>${agentCount}</b>
            <span>Agents</span>
        </div>

        <div>
            <b>${applicationCount}</b>
            <span>Applications</span>
        </div>

    </div>

    <h2>Loan Applications</h2>
	
	
	<div class="search-container">

	    <!-- Search by Customer Name -->
	    <form action="/admin/search-by-name" method="get">
	        <input type="text" name="name"
	               placeholder="Search by Customer Name..."
	               required>
	        <button type="submit">Search Name</button>
	    </form>

	    <!-- Search by Loan Type -->
	    <form action="/admin/search-by-loan" method="get">
	        <select name="loanName" required>
	            <option value="">Select Loan Type</option>
	            <option value="Personal Loan">Personal Loan</option>
	            <option value="Home Loan">Home Loan</option>
	            <option value="Business Loan">Business Loan</option>
	            <option value="Education Loan">Education Loan</option>
	            <option value="Vehicle Loan">Vehicle Loan</option>
	        </select>
	        <button type="submit">Search Loan</button>
	    </form>

	    <a href="/admin/dashboard">Show All Applications</a>

	</div>


    <table>

        <tr>
            <th>ID</th>
            <th>Customer</th>
            <th>Agent</th>
            <th>Bank</th>
            <th>Loan</th>
            <th>Amount</th>
            <th>Status</th>
            <th>Update</th>
        </tr>

        <c:forEach items="${applications}" var="a">

            <tr>

                <td>${a.id}</td>

                <td>${a.customer.fullName}</td>

                <td>${a.agent.fullName}</td>

                <td>${a.bank.bankName}</td>

                <td>${a.loanType.loanName}</td>

                <td>${a.requestedAmount}</td>

                <td>
                    ${a.status}
                </td>

                <td>

                    <form class="inline-form"
                          method="post"
                          action="/admin/application/update">

                        <input type="hidden"
                               name="applicationId"
                               value="${a.id}">

                        <select name="status">

                            <option value="SUBMITTED"
                                ${a.status == 'SUBMITTED' ? 'selected' : ''}>
                                SUBMITTED
                            </option>

                            <option value="UNDER_REVIEW"
                                ${a.status == 'UNDER_REVIEW' ? 'selected' : ''}>
                                UNDER_REVIEW
                            </option>

                            <option value="APPROVED"
                                ${a.status == 'APPROVED' ? 'selected' : ''}>
                                APPROVED
                            </option>

                            <option value="REJECTED"
                                ${a.status == 'REJECTED' ? 'selected' : ''}>
                                REJECTED
                            </option>

                            <option value="DISBURSED"
                                ${a.status == 'DISBURSED' ? 'selected' : ''}>
                                DISBURSED
                            </option>

                        </select>

                        <input type="text"
                               name="remark"
                               placeholder="Remark">

                        <button type="submit" class="small-btn">
                            Save
                        </button>

                    </form>

                </td>

            </tr>

        </c:forEach>

    </table>

    

</main>

</body>
</html>
