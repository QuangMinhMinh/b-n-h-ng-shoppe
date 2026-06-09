<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Dashboard - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-4">
        <div class="col">
            <h2 class="fw-bold">ShopMinh Workshop1</h2>
            <p class="text-muted">Welcome to <strong>${sessionScope.fullName}</strong></p>
        </div>
    </div>

    <div class="row g-4">
        <div class="col-md-4">
            <div class="card h-100 border-start border-primary border-4">
                <div class="card-body">
                    <h5 class="card-title">Accounts</h5>
                    <p class="card-text text-muted">Manage user accounts and permissions.</p>
                    <a href="${pageContext.request.contextPath}/admin/accounts" class="btn btn-primary btn-sm">
                        Manage Accounts
                    </a>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card h-100 border-start border-success border-4">
                <div class="card-body">
                    <h5 class="card-title">Categories</h5>
                    <p class="card-text text-muted">Organize product categories.</p>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="btn btn-success btn-sm">
                        Manage Categories
                    </a>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card h-100 border-start border-warning border-4">
                <div class="card-body">
                    <h5 class="card-title">Products</h5>
                    <p class="card-text text-muted">Add, edit, and remove products.</p>
                    <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-warning btn-sm">
                        Manage Products
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="../includes/footer.jsp" %>
