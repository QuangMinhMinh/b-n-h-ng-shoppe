<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="isUpdate" value="${not empty requestScope.category}" />
<c:set var="pageTitle" value="${isUpdate ? 'Update' : 'Add'} Category - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3">
        <div class="col">
            <h2 class="fw-bold">
                ${isUpdate ? 'Update Category' : 'Add New Category'}
            </h2>
        </div>
    </div>

    <c:if test="${not empty requestScope.errorMessage}">
        <div class="alert alert-danger">${requestScope.errorMessage}</div>
    </c:if>

    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <form action="${pageContext.request.contextPath}/admin/categories" method="post">
                        <input type="hidden" name="action" value="${isUpdate ? 'update' : 'insert'}">
                        <input type="hidden" name="typeId" value="${requestScope.category.typeId}">

                        <!-- Category Name -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Name</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="categoryName"
                                       value="${requestScope.category.categoryName}" required>
                            </div>
                        </div>

                        <!-- Memo -->
                        <div class="row mb-4">
                            <label class="col-sm-2 col-form-label">Memo</label>
                            <div class="col-sm-10">
                                <textarea class="form-control" name="memo" rows="3">${requestScope.category.memo}</textarea>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-sm-10 offset-sm-2">
                                <button type="submit" class="btn btn-primary me-2">
                                    ${isUpdate ? 'Update' : 'Add Category'}
                                </button>
                                <a href="${pageContext.request.contextPath}/admin/categories"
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
