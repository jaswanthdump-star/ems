<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core"     %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"      %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EMS – My Expenses</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%-- Navigation bar --%>
<nav class="navbar">
    <span class="brand">💼 Expense Management System</span>
    <div class="nav-right">
        <span class="nav-user">
            Welcome, <strong>${sessionScope.loggedInUser.firstName}</strong>
        </span>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline">Logout</a>
    </div>
</nav>

<div class="container">

    <%-- Page header + actions --%>
    <div class="page-header">
        <h2>My Expenses</h2>
        <a href="${pageContext.request.contextPath}/addExpense" class="btn btn-primary">+ Add Expense</a>
    </div>

    <%-- Delete error (flash attribute) --%>
    <c:if test="${not empty sessionScope.deleteError}">
        <div class="alert alert-error">${sessionScope.deleteError}</div>
        <c:remove var="deleteError" scope="session"/>
    </c:if>

    <%-- Sort form --%>
    <form action="${pageContext.request.contextPath}/viewExpenses" method="get" class="sort-form">
        <label for="sortBy">Sort by:</label>
        <select id="sortBy" name="sortBy" onchange="this.form.submit()">
            <option value="">-- Default (Date Desc) --</option>
            <option value="type"   <c:if test="${sortBy eq 'type'}"  >selected</c:if>>Type</option>
            <option value="amount" <c:if test="${sortBy eq 'amount'}">selected</c:if>>Amount</option>
            <option value="date"   <c:if test="${sortBy eq 'date'}"  >selected</c:if>>Date</option>
        </select>
    </form>

    <%-- Total expense summary --%>
    <div class="summary-card">
        <span>Total Expenses:</span>
        <strong>
            <fmt:formatNumber value="${total}" type="currency" currencySymbol="$"/>
        </strong>
    </div>

    <%-- Expense table --%>
    <c:choose>
        <c:when test="${empty expenses}">
            <p class="empty-msg">No expenses found. Click <em>+ Add Expense</em> to get started.</p>
        </c:when>
        <c:otherwise>
            <table class="expense-table">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Type</th>
                        <th>Title</th>
                        <th>Description</th>
                        <th>Amount ($)</th>
                        <th>Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="expense" items="${expenses}" varStatus="loop">
                        <tr>
                            <td>${loop.count}</td>
                            <td><span class="badge badge-${expense.type}">${expense.type}</span></td>
                            <td>${expense.title}</td>
                            <td>${expense.description}</td>
                            <td>
                                <fmt:formatNumber value="${expense.amount}" type="number"
                                                  minFractionDigits="2" maxFractionDigits="2"/>
                            </td>
                            <td>${expense.date}</td>
                            <td class="action-cell">
                                <a href="${pageContext.request.contextPath}/editExpense?expenseId=${expense.expenseId}"
                                   class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/deleteExpense?expenseId=${expense.expenseId}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Delete this expense?')">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</div>
</body>
</html>
