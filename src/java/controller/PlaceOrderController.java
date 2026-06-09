/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Nguyen Le Quang Minh
 */



import dal.OrderDAO;
import model.Cart;
import model.CartItem;

import javax.servlet.annotation.WebServlet;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/place-order")
public class PlaceOrderController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();

        String account = (String) session.getAttribute("account");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect("order.jsp");
            return;
        }

        OrderDAO dao = new OrderDAO(getServletContext());

        double totalMoney = 0;

        for (CartItem item : cart.getItems().values()) {
            totalMoney += item.getProduct().getPrice() * item.getQuantity();
        }

        int orderId = dao.createOrder(account, phone, address, totalMoney);

        for (CartItem item : cart.getItems().values()) {

            dao.addOrderDetail(
                    orderId,
                    item.getProduct().getProductId(),
                    item.getProduct().getProductName(),
                    item.getQuantity(),
                    item.getProduct().getPrice(),
                    item.getProduct().getProductImage()
            );

        }

        session.removeAttribute("cart");

        response.sendRedirect("order-success.jsp");
    }
}