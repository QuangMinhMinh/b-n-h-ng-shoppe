<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Home - ShopPRJ" scope="request"/>
<%@ include file="includes/header.jsp" %>

<div class="container">
    <div class="row mb-4">
        <div class="col">
            <h2 class="fw-bold">Featured Products</h2>
            <p class="text-muted">Discover our latest and most popular products</p>
        </div>
    </div>

    <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">
        <c:forEach var="product" items="${requestScope.products}">
            <div class="col">
                <div class="card h-100 product-card">
                    <img src="${pageContext.request.contextPath}/${product.productImage}"
                         class="card-img-top" alt="${product.productName}" style="height:200px;object-fit:cover;">
                    <div class="card-body d-flex flex-column">
                        <h6 class="card-title">${product.productName}</h6>
                        <p class="card-text text-muted small flex-grow-1">${product.brief}</p>
                        <div class="mt-2">
                            <c:if test="${product.discount > 0}">
                                <span class="text-decoration-line-through text-muted me-1">
                                    ${product.price} VND
                                </span>
                                <span class="fw-bold text-danger">
                                    ${product.discountedPrice} VND
                                </span>
                                <span class="badge bg-danger ms-1">${product.discount}%</span>
                            </c:if>
                            <c:if test="${product.discount == 0}">
                                <span class="fw-bold text-primary">${product.price} VND</span>
                            </c:if>
                        </div>
                    </div>
                    <div class="card-footer bg-transparent">
                        <a href="${pageContext.request.contextPath}/products?id=${product.productId}"
                           class="btn btn-primary btn-sm w-100">View Details</a>
                    </div>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty requestScope.products}">
            <div class="col-12">
                <div class="alert alert-info">No products available at the moment.</div>
            </div>
        </c:if>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
