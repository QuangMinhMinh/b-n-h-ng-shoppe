<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Accounts - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3 align-items-center">
        <div class="col">
            <h2 class="fw-bold">Account Management</h2>
        </div>
        <div class="col-auto">
            <a href="${pageContext.request.contextPath}/admin/accounts?action=add" class="btn btn-primary">
                + Add New
            </a>
        </div>
    </div>
                 
    <c:if test="${not empty requestScope.message}">
        <div class="alert alert-success">${requestScope.message}</div>
    </c:if>
    <c:if test="${not empty requestScope.errorMessage}">
        <div class="alert alert-danger">${requestScope.errorMessage}</div>
    </c:if>

    <div class="table-container">
        <table class="table table-striped table-hover align-middle">
            <thead class="table-dark">
                <tr>
                    <th>Account</th>
                    <th>Name</th>
                    <th>Birthday</th>
                    <th>Gender</th>
                    <th>Phone</th>
                    <th>Active</th>
                    <th>Role</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="acc" items="${requestScope.accounts}">
                    <tr>
                        <td><strong>${acc.account}</strong></td>
                        <td>${acc.fullName}</td>
                        <td>${acc.birthday}</td>
                        <td>${acc.gender ? 'Male' : 'Female'}</td>
                        <td>${acc.phone}</td>
                        <td>
                            <c:if test="${acc.use}">
                                <span class="badge bg-success">Active</span>
                            </c:if>
                            <c:if test="${!acc.use}">
                                <span class="badge bg-secondary">Inactive</span>
                            </c:if>
                        </td>
                        <td>${acc.roleInSystem == 1 ? 'Admin' : 'Staff'}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/accounts?action=update&id=${acc.account}"
                               class="btn btn-primary btn-sm">Update</a>
                            <a href="${pageContext.request.contextPath}/admin/accounts?action=toggle&id=${acc.account}"
                               class="btn btn-sm ${acc.use ? 'btn-secondary' : 'btn-success'}">
                                ${acc.use ? 'Deactivate' : 'Activate'}
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/accounts?action=delete&id=${acc.account}"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Delete account ${acc.account}?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty requestScope.accounts}">
                    <tr><td colspan="8" class="text-center text-muted">No accounts found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="../includes/footer.jsp" %>
