<%-- 
    Document   : order-success
    Created on : Mar 16, 2026, 3:42:44 PM
    Author     : Nguyen Le Quang Minh
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">
        <title>Order Success</title>

        <style>

            body{
                font-family: "Helvetica Neue", Arial;
                background:#f5f5f5;
                margin:0;
            }

            /* container */
            .box{

                width:500px;
                margin:120px auto;
                background:white;
                padding:40px;
                text-align:center;
                border-radius:6px;
                box-shadow:0 4px 10px rgba(0,0,0,0.1);

            }

            /* icon */
            .icon{

                font-size:60px;
                color:#ee4d2d;

            }

            /* title */
            .title{

                font-size:28px;
                margin-top:15px;
                color:#333;

            }

            /* message */
            .msg{

                color:#777;
                margin-top:10px;

            }

            /* button */
            .btn{

                display:inline-block;
                margin-top:25px;
                padding:12px 30px;
                background:#ee4d2d;
                color:white;
                text-decoration:none;
                border-radius:4px;
                font-size:16px;

            }

            .btn:hover{

                background:#d84323;

            }

        </style>

    </head>

    <body>

        <div class="box">

            <div class="icon">
                🎉
            </div>

            <div class="title">
                Đặt hàng thành công!
            </div>

            <div class="msg">
                Cảm ơn bạn đã mua hàng tại ShopMinh
            </div>

            <a href="products" class="btn">
                Tiếp tục mua hàng
            </a>

        </div>

    </body>

</html>