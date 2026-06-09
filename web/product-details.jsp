<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="${requestScope.product.productName} - ShopPRJ" scope="request"/>
<%@ include file="includes/header.jsp" %>

<div class="container">
    <nav aria-label="breadcrumb" class="mb-3">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/">Home</a></li>
            <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/products">Products</a></li>
            <li class="breadcrumb-item active">${requestScope.product.productName}</li>
        </ol>
    </nav>

    <c:if test="${not empty requestScope.product}">
        <div class="row g-4">
            <!-- Product image -->
            <div class="col-md-5">
                <img src="${pageContext.request.contextPath}/${requestScope.product.productImage}"
                     class="img-fluid rounded shadow-sm" alt="${requestScope.product.productName}">
            </div>

            <!-- Product info -->
            <div class="col-md-7">
                <h2 class="fw-bold">${requestScope.product.productName}</h2>

                <div class="mb-3">
                    <c:if test="${requestScope.product.discount > 0}">
                        <span class="fs-4 text-decoration-line-through text-muted me-2">${requestScope.product.price} VND</span>
                        <span class="fs-3 fw-bold text-danger">${requestScope.product.discountedPrice} VND</span>
                        <span class="badge bg-danger ms-2 fs-6">${requestScope.product.discount}% OFF</span>
                    </c:if>
                    <c:if test="${requestScope.product.discount == 0}">
                        <span class="fs-3 fw-bold text-primary">${requestScope.product.price} VND</span>
                    </c:if>
                </div>

                <table class="table table-borderless w-auto mb-3">
                    <tr>
                        <th class="text-muted pe-3">Category</th>
                        <td>${requestScope.product.typeId}</td>
                    </tr>
                    <tr>
                        <th class="text-muted pe-3">Unit</th>
                        <td>${requestScope.product.unit}</td>
                    </tr>
                    <tr>
                        <th class="text-muted pe-3">Posted Date</th>
                        <td>${requestScope.product.postedDate}</td>
                    </tr>
                </table>

                <div class="mb-4">
                    <h5>Description</h5>
                    <p class="text-muted">${requestScope.product.brief}</p>
                </div>

                <a href="${pageContext.request.contextPath}/products"
                   class="btn btn-outline-secondary">Back to Products</a>
            </div>
        </div>
    </c:if>

    <c:if test="${empty requestScope.product}">
        <div class="alert alert-warning">Product not found.</div>
    </c:if>
</div>

<%@ include file="includes/footer.jsp" %>
