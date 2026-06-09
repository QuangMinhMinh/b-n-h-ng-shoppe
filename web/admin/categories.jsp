<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Categories - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3 align-items-center">
        <div class="col">
            <h2 class="fw-bold">Category Management</h2>
        </div>
        <div class="col-auto">
            <a href="${pageContext.request.contextPath}/admin/categories?action=add" class="btn btn-primary">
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
                    <th>ID</th>
                    <th>Name</th>
                    <th>Memo</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cat" items="${requestScope.categories}">
                    <tr>
                        <td>${cat.typeId}</td>
                        <td><strong>${cat.categoryName}</strong></td>
                        <td>${cat.memo}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/categories?action=update&id=${cat.typeId}"
                               class="btn btn-primary btn-sm">Update</a>
                            <a href="${pageContext.request.contextPath}/admin/categories?action=delete&id=${cat.typeId}"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Delete category ${cat.categoryName}?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty requestScope.categories}">
                    <tr><td colspan="4" class="text-center text-muted">No categories found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="../includes/footer.jsp" %>
