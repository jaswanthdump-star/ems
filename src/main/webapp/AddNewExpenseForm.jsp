<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EMS – Add Expense</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="brand">💼 Expense Management System</span>
    <div class="nav-right">
        <a href="${pageContext.request.contextPath}/viewExpenses" class="btn btn-outline">← Back</a>
        <a href="${pageContext.request.contextPath}/logout"       class="btn btn-outline">Logout</a>
    </div>
</nav>

<div class="container">
    <div class="form-card">
        <h2>Add New Expense</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/addExpense" method="post">

            <div class="form-group">
                <label for="type">Expense Type</label>
                <select id="type" name="type" required>
                    <option value="">-- Select Type --</option>
                    <c:forEach var="expType" items="${expenseTypes}">
                        <option value="${expType}">${expType}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="title">Title</label>
                <input type="text" id="title" name="title"
                       value="${param.title}" required placeholder="e.g. Team lunch">
            </div>

            <div class="form-group">
                <label for="description">Description <span class="optional">(optional)</span></label>
                <textarea id="description" name="description"
                          rows="3" placeholder="Brief details...">${param.description}</textarea>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="amount">Amount ($)</label>
                    <input type="number" id="amount" name="amount"
                           value="${param.amount}" min="0.01" step="0.01"
                           required placeholder="0.00">
                </div>
                <div class="form-group">
                    <label for="date">Date</label>
                    <input type="date" id="date" name="date"
                           value="${param.date}" required>
                </div>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Save Expense</button>
                <a href="${pageContext.request.contextPath}/viewExpenses" class="btn btn-outline">Cancel</a>
            </div>

        </form>
    </div>
</div>

</body>
</html>
