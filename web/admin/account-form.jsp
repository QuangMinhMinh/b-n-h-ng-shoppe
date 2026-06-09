<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="isUpdate" value="${not empty requestScope.account}" />
<c:set var="pageTitle" value="${isUpdate ? 'Update' : 'Add'} Account - Admin" scope="request"/>
<%@ include file="../includes/header.jsp" %>

<div class="container">
    <div class="row mb-3">
        <div class="col">
            <h2 class="fw-bold">
                ${isUpdate ? 'Update Account' : 'Add New Account'}
            </h2>
        </div>
    </div>

    <c:if test="${not empty requestScope.errorMessage}">
        <div class="alert alert-danger">${requestScope.errorMessage}</div>
    </c:if>

    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <form action="${pageContext.request.contextPath}/admin/accounts" method="post">
                        <input type="hidden" name="action" value="${isUpdate ? 'update' : 'insert'}">

                        <!-- Account -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Account</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="account"
                                       value="${requestScope.account.account}"
                                       ${isUpdate ? 'readonly' : 'required'}>
                            </div>
                        </div>

                        <!-- Password -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Password</label>
                            <div class="col-sm-10">
                                <input type="password" class="form-control" name="pass"
                                       value="${requestScope.account.pass}"
                                       ${not isUpdate ? 'required' : ''}
                                       placeholder="${isUpdate ? 'Leave blank to keep current' : ''}">
                            </div>
                        </div>

                        <!-- Last Name -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Last Name</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="lastName"
                                       value="${requestScope.account.lastName}" required>
                            </div>
                        </div>

                        <!-- First Name -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">First Name</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="firstName"
                                       value="${requestScope.account.firstName}" required>
                            </div>
                        </div>

                        <!-- Birthday -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Birthday</label>
                            <div class="col-sm-10">
                                <input type="date" class="form-control" name="birthday"
                                       value="${requestScope.account.birthday}">
                            </div>
                        </div>

                        <!-- Gender -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Gender</label>
                            <div class="col-sm-10 pt-2">
                                <div class="form-check form-check-inline">
                                    <input class="form-check-input" type="radio" name="gender"
                                           id="genderMale" value="1"
                                           ${requestScope.account.gender || empty requestScope.account ? 'checked' : ''}>
                                    <label class="form-check-label" for="genderMale">Male</label>
                                </div>
                                <div class="form-check form-check-inline">
                                    <input class="form-check-input" type="radio" name="gender"
                                           id="genderFemale" value="0"
                                           ${not empty requestScope.account && !requestScope.account.gender ? 'checked' : ''}>
                                    <label class="form-check-label" for="genderFemale">Female</label>
                                </div>
                            </div>
                        </div>

                        <!-- Phone -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Phone</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="phone"
                                       value="${requestScope.account.phone}">
                            </div>
                        </div>

                        <!-- isUse -->
                        <div class="row mb-3">
                            <label class="col-sm-2 col-form-label">Active</label>
                            <div class="col-sm-10 pt-2">
                                <div class="form-check">
                                    <input class="form-check-input" type="checkbox" name="isUse"
                                           id="isUse" value="1"
                                           ${requestScope.account.use || not isUpdate ? 'checked' : ''}>
                                    <label class="form-check-label" for="isUse">Account is active</label>
                                </div>
                            </div>
                        </div>

                        <!-- Role -->
                        <div class="row mb-4">
                            <label class="col-sm-2 col-form-label">Role</label>
                            <div class="col-sm-10">
                                <select class="form-select" name="roleInSystem">
                                    <option value="0" ${requestScope.account.roleInSystem != 1 ? 'selected' : ''}>Staff</option>
                                    <option value="1" ${requestScope.account.roleInSystem == 1 ? 'selected' : ''}>Admin</option>
                                </select>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-sm-10 offset-sm-2">
                                <button type="submit" class="btn btn-primary me-2">
                                    ${isUpdate ? 'Update' : 'Add Account'}
                                </button>
                                <a href="${pageContext.request.contextPath}/admin/accounts"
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
