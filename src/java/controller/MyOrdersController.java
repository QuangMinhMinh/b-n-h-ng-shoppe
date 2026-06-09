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
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.Order;

@WebServlet("/my-orders")

public class MyOrdersController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String account = (String) session.getAttribute("account");

        System.out.println("Account login: " + account);

        OrderDAO dao = new OrderDAO(getServletContext());

        List<Order> orders = dao.getOrdersByAccount(account);

        System.out.println("Orders found: " + orders.size());

        request.setAttribute("orders", orders);

        request.getRequestDispatcher("my-orders.jsp")
        .forward(request, response);
    }
}