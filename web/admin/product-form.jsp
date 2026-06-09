<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="isUpdate" value="${not empty requestScope.product}" />
<c:set var="pageTitle" value="${isUpdate ? 'Update' : 'Add'} Product - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3">
        <div class="col">
            <h2 class="fw-bold">
                ${isUpdate ? 'Update Product' : 'Add New Product'}
            </h2>
        </div>
    </div>

    <c:if test="${not empty requestScope.errorMessage}">
        <div class="alert alert-danger">${requestScope.errorMessage}</div>
    </c:if>

    <div class="row justify-content-center">
        <div class="col-md-9">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <form action="${pageContext.request.contextPath}/admin/products" method="post">
                        <input type="hidden" name="action" value="${isUpdate ? 'update' : 'insert'}">

                        <!-- Product ID -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Product ID</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="productId"
                                       value="${requestScope.product.productId}"
                                       ${isUpdate ? 'readonly' : 'required'}>
                            </div>
                        </div>

                        <!-- Product Name -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Name</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="productName"
                                       value="${requestScope.product.productName}" required>
                            </div>
                        </div>

                        <!-- Image URL -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Image</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="productImage"
                                       value="${requestScope.product.productImage}"
                                       placeholder="filename.jpg">
                            </div>
                        </div>

                        <!-- Brief -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Brief</label>
                            <div class="col-sm-10">
                                <textarea class="form-control" name="brief" rows="3">${requestScope.product.brief}</textarea>
                            </div>
                        </div>

                        <!-- Unit -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Unit</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="unit"
                                       value="${requestScope.product.unit}">
                            </div>
                        </div>

                        <!-- Price -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Price (VND)</label>
                            <div class="col-sm-10">
                                <input type="number" class="form-control" name="price"
                                       value="${requestScope.product.price}"
                                       min="0" required>
                            </div>
                        </div>

                        <!-- Discount -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Discount (%)</label>
                            <div class="col-sm-10">
                                <input type="number" class="form-control" name="discount"
                                       value="${requestScope.product.discount != null ? requestScope.product.discount : 0}"
                                       min="0" max="100">
                            </div>
                        </div>

                        <!-- Category -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Category</label>
                            <div class="col-sm-10">
                                <select class="form-select" name="typeId" required>
                                    <option value="">-- Select Category --</option>
                                    <c:forEach var="cat" items="${requestScope.categories}">
                                        <option value="${cat.typeId}"
                                            ${requestScope.product.typeId == cat.typeId ? 'selected' : ''}>
                                            ${cat.categoryName}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <!-- Account (posted by) -->
                        <div class="row mb-4">
                            <label class="col-sm-2 col-form-label">Posted By</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="account"
                                       value="${isUpdate ? requestScope.product.account : sessionScope.account}"
                                       ${not isUpdate ? 'readonly' : ''}>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-sm-10 offset-sm-2">
                                <button type="submit" class="btn btn-primary me-2">
                                    ${isUpdate ? 'Update' : 'Add Product'}
                                </button>
                                <a href="${pageContext.request.contextPath}/admin/products"
                                   class="btn btn-outline-secondary">Cancel</a>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="../includes/footer.jsp" %>
