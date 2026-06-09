<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle != null ? pageTitle : 'Product Introduction'}</title>

    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNav">

            <!-- LEFT MENU -->
            <ul class="navbar-nav me-auto">

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/home">
                        Home
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/products">
                        Product Portfolio
                    </a>
                </li>
                <li class="nav-item">
    <a class="nav-link" href="${pageContext.request.contextPath}/my-orders">
        My Orders
    </a>
</li>

                <c:if test="${sessionScope.account != null}">

                    <c:if test="${sessionScope.role == 1}">
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">
                                Accounts
                            </a>
                            <ul class="dropdown-menu">
                                <li>
                                    <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/accounts">
                                        List
                                    </a>
                                </li>
                                <li>
                                    <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/accounts?action=add">
                                        Add New
                                    </a>
                                </li>
                            </ul>
                        </li>
                    </c:if>

                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">
                            Categories
                        </a>
                        <ul class="dropdown-menu">
                            <li>
                                <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/categories">
                                    List
                                </a>
                            </li>
                            <li>
                                <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/categories?action=add">
                                    Add New
                                </a>
                            </li>
                        </ul>
                    </li>

                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">
                            Products
                        </a>
                        <ul class="dropdown-menu">
                            <li>
                                <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/products">
                                    List
                                </a>
                            </li>
                            <li>
                                <a class="dropdown-item" href="${pageContext.request.contextPath}/admin/products?action=add">
                                    Add New
                                </a>
                            </li>
                        </ul>
                    </li>

                </c:if>

            </ul>

            <!-- RIGHT MENU -->
            <ul class="navbar-nav ms-auto">

                <c:choose>

                    <c:when test="${sessionScope.account != null}">
                        <li class="nav-item me-2">
                            <span class="nav-link">
                                Welcome <strong>${sessionScope.account}</strong>
                                [${sessionScope.fullName}]
                            </span>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/logout">
                                Logout
                            </a>
                        </li>
                    </c:when>

                    <c:otherwise>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/login">
                                Login
                            </a>
                        </li>
                    </c:otherwise>

                </c:choose>

            </ul>

        </div>
    </div>
</nav>


<!-- CART ICON -->
<a href="${pageContext.request.contextPath}/order.jsp" class="cart-icon">
   🛒
</a>


<!-- USER SEGMENT -->
<c:if test="${not empty sessionScope.segment}">
    <div class="container mt-3">
        <div class="alert alert-info">
            User Segment: <strong>${sessionScope.segment}</strong>
        </div>
    </div>
</c:if>


<!-- VIEWED PRODUCTS -->
<c:if test="${not empty sessionScope.viewed}">
    <div class="container mb-3">
        <div class="card">

            <div class="card-header">
                Recently Viewed Products
            </div>

            <div class="card-body">
                <div class="row">

                    <c:forEach var="p" items="${sessionScope.viewed}">
                        <div class="col-md-2 text-center">

                            <img src="${pageContext.request.contextPath}/${p.productImage}"
                                 style="height:60px;width:60px;object-fit:cover">

                            <div style="font-size:12px">
                                ${p.productName}
                            </div>

                        </div>
                    </c:forEach>

                </div>
            </div>

        </div>
    </div>
</c:if>


<main class="py-4">