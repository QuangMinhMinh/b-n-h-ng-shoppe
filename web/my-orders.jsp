<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

<style>

body{
    background:#f5f5f5;
    font-family:Arial, Helvetica, sans-serif;
}

.page-title{
    font-size:28px;
    font-weight:700;
    color:#333;
    margin-bottom:25px;
    border-left:5px solid #ee4d2d;
    padding-left:12px;
}

/* Order Card */

.order-box{
    background:white;
    border-radius:10px;
    padding:20px;
    margin-bottom:20px;
    box-shadow:0 2px 8px rgba(0,0,0,0.08);
}

/* Header */

.order-header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-bottom:1px solid #eee;
    padding-bottom:10px;
    margin-bottom:15px;
}

/* Status */

.status{
    color:#26aa99;
    font-weight:bold;
}

/* Product Image */

.product-img{
    width:90px;
    height:90px;
    object-fit:cover;
    border-radius:6px;
    border:1px solid #eee;
    margin-right:15px;
}

/* Product name */

.product-name{
    font-weight:600;
    font-size:16px;
}

/* Price */

.price{
    color:#ee4d2d;
    font-size:18px;
    font-weight:bold;
}

/* Divider */

hr{
    margin:20px 0;
}

/* Total */

.total{
    text-align:right;
    font-size:18px;
    color:#ee4d2d;
    font-weight:bold;
}

/* Buy Button */

.btn-buy{
    background:#ee4d2d;
    color:white;
    border:none;
    padding:10px 25px;
    text-decoration:none;
    border-radius:5px;
    font-weight:500;
}

.btn-buy:hover{
    background:#d73211;
    color:white;
}

/* Container */

.container{
    max-width:900px;
}

</style>

</head>

<body>

<div class="container mt-4">

<h2 class="page-title">My Orders</h2>

<c:forEach var="o" items="${orders}">

<div class="order-box">

<!-- Header -->
<div class="order-header">

<div>
Order ID: <b>${o.orderId}</b>
</div>

<div class="status">
${o.status}
</div>

</div>

<!-- Product -->

<div class="d-flex align-items-center">

<img src="${pageContext.request.contextPath}/${o.productImage}" 
     class="product-img">

<div class="flex-grow-1">

<div class="product-name">
${o.productName}
</div>

<div class="text-muted">
Quantity: ${o.quantity}
</div>

<div class="text-muted">
Phone: ${o.phone}
</div>

<div class="text-muted">
Address: ${o.address}
</div>

<div class="text-muted">
Date: ${o.orderDate}
</div>

</div>

<div class="price">
$<fmt:formatNumber value="${o.totalMoney}" type="number" groupingUsed="true"/>
</div>

</div>

<hr>

<div class="total">

Total: $
<fmt:formatNumber value="${o.totalMoney}" type="number" groupingUsed="true"/>

<br><br>

<a href="${pageContext.request.contextPath}/products" class="btn-buy">
Buy Again
</a>

</div>

</div>

</c:forEach>

</div>

</body>
</html>