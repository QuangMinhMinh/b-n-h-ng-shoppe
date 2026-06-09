 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Nguyen Le Quang Minh
 */

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import model.Cart;

public class CartController extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            response.sendRedirect("order.jsp");
            return;
        }

        String action = request.getParameter("action");
        String id = request.getParameter("id");

        if (action != null && id != null) {

            if (action.equals("plus")) {
                cart.update(id, cart.getItems().get(id).getQuantity() + 1);
            }

            if (action.equals("minus")) {
                cart.update(id, cart.getItems().get(id).getQuantity() - 1);
            }

            if (action.equals("delete")) {
                cart.remove(id);
            }

        }

        session.setAttribute("cart", cart);

        response.sendRedirect("order.jsp");
    }
}