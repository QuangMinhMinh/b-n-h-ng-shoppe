<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Giỏ Hàng - ShopMinh</title>

        <style>

            /* ===== CSS GIỮ NGUYÊN ===== */

            body{
                font-family: Arial;
                background:#f5f5f5;
                margin:0;
            }

            .header-container{
                display:flex;
                align-items:center;
                background:white;
                padding:20px 10%;
                border-bottom:1px solid #eee;
            }

            .logo-shopee{
                color:#ee4d2d;
                font-size:30px;
                font-weight:bold;
                text-decoration:none;
            }

            .divider{
                height:30px;
                width:1px;
                background:#ee4d2d;
                margin:0 15px;
            }

            .page-title{
                color:#ee4d2d;
                font-size:22px;
            }

            .cart-container{
                width:80%;
                margin:30px auto;
            }

            table{
                width:100%;
                border-collapse:collapse;
                background:white;
            }

            th{
                background:#007bff;
                color:white;
                padding:15px;
            }

            td{
                padding:15px;
                text-align:center;
                border-bottom:1px solid #eee;
            }

            .thumbnail{
                width:80px;
                height:80px;
                object-fit:cover;
            }

            .price-total{
                color:#ee4d2d;
                font-weight:bold;
            }

            .qty-btn{
                padding:4px 10px;
                border:1px solid #ccc;
                text-decoration:none;
                color:black;
                background:#f8f8f8;
            }

            .qty-number{
                margin:0 10px;
            }

            .delete-btn{
                color:red;
                text-decoration:none;
            }

            .summary{
                background:white;
                margin-top:20px;
                padding:20px;
                text-align:right;
            }

            .total-amount{
                font-size:24px;
                color:#ee4d2d;
                font-weight:bold;
                margin-left:10px;
            }

            .btn-checkout{
                display:inline-block;
                padding:13px 40px;
                background:#ee4d2d;
                color:white;
                text-decoration:none;
                margin-top:15px;
            }

        </style>
    </head>

    <body>

        <div class="header-container">

            <a href="products" class="logo-shopee">
                ShopMinh
            </a>

            <div class="divider"></div>

            <div class="page-title">
                Giỏ Hàng
            </div>

        </div>

        <div class="cart-container">

            <table>

                <thead>

                    <tr>
                        <th>Name</th>
                        <th>Image</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Total</th>
                        <th>Action</th>
                    </tr>

                </thead>

                <tbody>

                    <c:set var="totalSum" value="0"/>

                    <c:forEach items="${sessionScope.cart.items.values()}" var="p">

                        <tr>

                            <td style="text-align:left;width:30%">
                                ${p.product.productName}
                            </td>

                            <td>
                                <img src="${pageContext.request.contextPath}/${p.product.productImage}" class="thumbnail">
                            </td>

                            <td>
                                ₫<fmt:formatNumber value="${p.product.price}" type="number"/>
                            </td>

                            <td>

                                <a class="qty-btn"
                                   href="cart?action=minus&id=${p.product.productId}">-</a>

                                <span class="qty-number">
                                    ${p.quantity}
                                </span>

                                <a class="qty-btn"
                                   href="cart?action=plus&id=${p.product.productId}">+</a>

                            </td>

                            <td class="price-total">

                                ₫<fmt:formatNumber
                                    value="${p.product.price * p.quantity}"
                                    type="number"/>

                            </td>

                            <td>

                                <a class="delete-btn"
                                   href="cart?action=delete&id=${p.product.productId}">
                                    Delete
                                </a>

                            </td>

                        </tr>

                        <c:set var="totalSum"
                               value="${totalSum + (p.product.price * p.quantity)}"/>

                    </c:forEach>

                </tbody>

            </table>

            <div class="summary">

                <span>Total (${sessionScope.cart.items.size()} product):</span>

                <span class="total-amount">

                    ₫<fmt:formatNumber value="${totalSum}" type="number"/>

                </span>

                <br>

                <a href="products" class="btn-checkout">
                    Continue Shopping
                </a>

                <a href="checkout.jsp" class="btn-checkout" style="margin-left:10px;">
                    Place Order
                </a>

            </div>

        </div>

    </body>
</html>