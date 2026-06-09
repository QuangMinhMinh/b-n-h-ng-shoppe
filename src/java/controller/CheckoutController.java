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
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import model.Product;

public class CheckoutController extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();

        String account = (String) session.getAttribute("username");

        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        List<Product> cart =
                (List<Product>) session.getAttribute("cart");

        OrderDAO dao = new OrderDAO(getServletContext());
        double totalMoney = 0;

for(Product p : cart){
    totalMoney += p.getPrice() * p.getQuantity();
}

        int orderId = dao.createOrder(account, phone, address, totalMoney);

        session.removeAttribute("cart");

        response.sendRedirect("my-orders");
    }
}