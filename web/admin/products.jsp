<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Products - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3 align-items-center">
        <div class="col">
            <h2 class="fw-bold">Product Management</h2>
        </div>
        <div class="col-auto">
            <a href="${pageContext.request.contextPath}/admin/products?action=add" class="btn btn-primary">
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
                    <th>Image</th>
                    <th>Price</th>
                  <th>Discount</th>
                    <th>Category</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${requestScope.products}">
                    <tr>
                        <td>${product.productId}</td>
                        <td><strong>${product.productName}</strong></td>
                        <td>
                            <img src="${pageContext.request.contextPath}/${product.productImage}"
                                 class="thumbnail" alt="${product.productName}" style="width:60px;height:60px;object-fit:cover;">
                        </td>
                       <td>
                       ${product.price} VND
                    </td>

                                               <td>
                        <c:if test="${product.discount > 0}">
                            <span class="badge bg-danger">${product.discount}%</span>
                        </c:if>
                        <c:if test="${product.discount == 0}">-</c:if>
                    </td>
                            <td>${product.typeId}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/products?action=update&id=${product.productId}"
                               class="btn btn-primary btn-sm">Update</a>
                            <a href="${pageContext.request.contextPath}/admin/products?action=delete&id=${product.productId}"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Delete product ${product.productName}?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty requestScope.products}">
                    <tr><td colspan="7" class="text-center text-muted">No products found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="../includes/footer.jsp" %>
