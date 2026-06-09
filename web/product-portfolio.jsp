<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<c:set var="pageTitle" value="Products - ShopPRJ" scope="request"/>
<%@ include file="includes/header.jsp" %>

<div class="container">
    <div class="row mb-4 align-items-center">
        <div class="col">
            <h2 class="fw-bold">Product Portfolio</h2>
        </div>

        <style>

            /* Card filter */
            .filter-card{
                border:none;
                border-radius:18px;
                box-shadow:0 8px 25px rgba(0,0,0,0.08);
                background:#fff;
            }

            /* Label */
            .form-label{
                font-weight:600;
                font-size:0.9rem;
                color:#444;
                margin-bottom:6px;
            }

            /* Input */
            .form-control,
            .form-select{
                border-radius:10px;
                border:1px solid #e5e7eb;
                padding:10px 14px;
                height:42px;
            }

            /* Focus */
            .form-control:focus,
            .form-select:focus{
                border-color:#2f80ed;
                box-shadow:0 0 0 3px rgba(47,128,237,0.15);
            }

            /* Button filter */
            .btn-filter{
                border-radius:10px;
                padding:10px 20px;
                font-weight:600;
            }

            /* Apply button */
            .btn-apply{
                background:linear-gradient(135deg,#2F80ED,#1C6CE5);
                border:none;
            }

            /* Hover */
            .btn-apply:hover{
                background:linear-gradient(135deg,#1C6CE5,#1558C0);
            }

            /* Reset button */
            .btn-reset{
                border-radius:10px;
                padding:10px 18px;
            }

        </style>

        <div class="card filter-card p-4">

            <div class="row g-3">

                <!-- Quick Search -->
                <div class="col-md-4">
                    <label class="form-label">Quick Search</label>
                    <input type="text" id="search" class="form-control"
                           placeholder="Type name, category...">
                </div>

                <!-- Min Price -->
                <div class="col-md-2">
                    <label class="form-label">Min Price</label>
                    <input type="number" id="minPrice" class="form-control" placeholder="0">
                </div>

                <!-- Max Price -->
                <div class="col-md-2">
                    <label class="form-label">Max Price</label>
                    <input type="number" id="maxPrice" class="form-control" placeholder="Any">
                </div>

                <!-- Offer Status -->
                <div class="col-md-4">
                    <label class="form-label">Offer Status</label>
                    <select id="discount" class="form-select">
                        <option value="">All Products</option>
                        <option value="yes">Special Offers</option>
                        <option value="no">Regular Price</option>
                    </select>
                </div>

                <!-- Price Sorting -->
                <div class="col-md-3">
                    <label class="form-label">Price Sorting</label>
                    <select id="sort" class="form-select">
                        <option value="">Sort by Price</option>
                        <option value="asc">Low → High</option>
                        <option value="desc">High → Low</option>
                    </select>
                </div>

                <!-- Name Sorting -->
                <div class="col-md-3">
                    <label class="form-label">Name Sorting</label>
                    <select id="sortName" class="form-select">
                        <option value="">Sort by Name</option>
                        <option value="asc">A → Z</option>
                        <option value="desc">Z → A</option>
                    </select>
                </div>

<!-- Buttons -->
<div class="col-md-6 d-flex align-items-end gap-2">

    <button onclick="filterProducts()" 
            class="btn btn-apply btn-filter flex-fill">
        Apply Filters
    </button>

    <a href="${pageContext.request.contextPath}/products"
       class="btn btn-outline-secondary flex-fill text-center">
        Reset
    </a>

</div>

            </div>
        </div>
    </div>
</div>
<div class="row">
    <!-- Category filter sidebar -->
    <div class="col-md-3 mb-4">
        <div class="card">
            <div class="card-header fw-semibold">Filter by Category</div>
            <div class="list-group list-group-flush">
                <a href="${pageContext.request.contextPath}/products"
                   class="list-group-item list-group-item-action ${empty param.typeId ? 'active' : ''}">
                    All Categories
                </a>
                <c:forEach var="cat" items="${requestScope.categories}">
                    <a href="${pageContext.request.contextPath}/products?typeId=${cat.typeId}"
                       class="list-group-item list-group-item-action ${param.typeId == cat.typeId ? 'active' : ''}">
                        ${cat.categoryName}
                    </a>
                </c:forEach>
            </div>
        </div>
    </div>

    <!-- Product grid -->
    <div class="col-md-9">
        <div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 g-4">
            <c:forEach var="product" items="${requestScope.products}">
                <div class="col">
                    <div class="card h-100 product-card">
                        <img src="${pageContext.request.contextPath}/${product.productImage}"
                             class="card-img-top" alt="${product.productName}" style="height:180px;object-fit:cover;">
                        <div class="card-body d-flex flex-column">
                            <h6 class="card-title">${product.productName}</h6>
                            <p class="card-text text-muted small flex-grow-1">${product.brief}</p>
                            <div class="mt-2">
                                <c:if test="${product.discount > 0}">
                                    <span class="text-decoration-line-through text-muted me-1">${product.price} VND</span>
                                    <span class="fw-bold text-danger">${product.discountedPrice} VND</span>
                                    <span class="badge bg-danger ms-1">${product.discount}%</span>
                                </c:if>
                                <c:if test="${product.discount == 0}">
                                    <span class="fw-bold text-primary">${product.price} VND</span>
                                </c:if>
                            </div>
                        </div>
                        <div class="card-footer bg-transparent">

                            <a href="${pageContext.request.contextPath}/products?id=${product.productId}"
                               class="btn btn-primary btn-sm w-100">
                                View Details
                            </a>

                            <a href="${pageContext.request.contextPath}/order?id=${product.productId}"
                               class="btn btn-success btn-sm w-100 mt-2">
                                Buy
                            </a>

                        </div>
                    </div>
                </div>
            </c:forEach>

            <c:if test="${empty requestScope.products}">
                <div class="col-12">
                    <div class="alert alert-info">No products found in this category.</div>
                </div>
            </c:if>
        </div>
    </div>
</div>
</div>

<script>

    function filterProducts() {

        let keyword = document.getElementById("search").value.trim();
        let min = document.getElementById("minPrice").value;
        let max = document.getElementById("maxPrice").value;
        let discount = document.getElementById("discount").value;
        let sort = document.getElementById("sort").value;
        let sortName = document.getElementById("sortName").value;

        let url = "${pageContext.request.contextPath}/products?";

        if (keyword)
            url += "keyword=" + encodeURIComponent(keyword) + "&";

        if (min)
            url += "min=" + min + "&";

        if (max)
            url += "max=" + max + "&";

        if (discount)
            url += "discount=" + discount + "&";

        if (sort)
            url += "sort=" + sort + "&";

        if (sortName)
            url += "sortName=" + sortName + "&";

        window.location.href = url.replace(/&$/, "");
    }
</script>
<%@ include file="includes/footer.jsp" %>
