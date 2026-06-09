<%-- 
    Document   : checkout
    Created on : Mar 16, 2026
    Author     : Nguyen Le Quang Minh
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Checkout</title>

<style>

body{
    font-family: Arial, Helvetica, sans-serif;
    background:#f5f5f5;
}

/* Container */

.container{
    width:420px;
    margin:100px auto;
    background:white;
    padding:35px;
    border-radius:10px;
    box-shadow:0 4px 12px rgba(0,0,0,0.1);
}

/* Title */

h2{
    text-align:center;
    margin-bottom:25px;
    color:#333;
    font-weight:700;
}

/* Label */

label{
    font-weight:600;
    margin-top:12px;
    display:block;
}

/* Input */

input{
    width:100%;
    padding:12px;
    margin-top:6px;
    border:1px solid #ddd;
    border-radius:5px;
    font-size:14px;
    transition:0.2s;
}

input:focus{
    border-color:#ee4d2d;
    outline:none;
    box-shadow:0 0 5px rgba(238,77,45,0.3);
}

/* Button */

button{
    width:100%;
    background:#ee4d2d;
    color:white;
    border:none;
    padding:13px;
    margin-top:25px;
    font-size:16px;
    border-radius:6px;
    cursor:pointer;
    transition:0.3s;
}

button:hover{
    background:#d73211;
}

/* Responsive */

@media(max-width:500px){
.container{
    width:90%;
}
}

</style>

</head>

<body>

<div class="container">

<h2>Shipping Address</h2>

<form action="place-order" method="post">

<label>Phone</label>
<input type="text" name="phone" required>

<label>Address</label>
<input type="text" name="address" required>

<button type="submit">
Confirm Order
</button>

</form>

</div>

</body>
</html>