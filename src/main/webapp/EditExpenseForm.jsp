<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EMS – Edit Expense</title>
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
        <h2>Edit Expense</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/editExpense" method="post">

            <%-- Hidden fields to carry over expense id and user ownership --%>
            <input type="hidden" name="expenseId" value="${expense.expenseId}">

            <div class="form-group">
                <label for="type">Expense Type</label>
                <select id="type" name="type" required>
                    <c:forEach var="expType" items="${expenseTypes}">
                        <option value="${expType}"
                                <c:if test="${expense.type eq expType}">selected</c:if>>${expType}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="title">Title</label>
                <input type="text" id="title" name="title"
                       value="${expense.title}" required>
            </div>

            <div class="form-group">
                <label for="description">Description <span class="optional">(optional)</span></label>
                <textarea id="description" name="description" rows="3">${expense.description}</textarea>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="amount">Amount ($)</label>
                    <input type="number" id="amount" name="amount"
                           value="${expense.amount}" min="0.01" step="0.01" required>
                </div>
                <div class="form-group">
                    <label for="date">Date</label>
                    <input type="date" id="date" name="date"
                           value="${expense.date}" required>
                </div>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Expense</button>
                <a href="${pageContext.request.contextPath}/viewExpenses" class="btn btn-outline">Cancel</a>
            </div>

        </form>
    </div>
</div>

</body>
</html>
