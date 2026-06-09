package controller;

import model.Product;
import model.Cart;
import model.CartItem;
import dal.ProductDAO;

import javax.servlet.annotation.WebServlet;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/order")
public class OrderController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        // nếu không có id thì quay về products
        if (id == null || id.isEmpty()) {
            response.sendRedirect("products");
            return;
        }

        ProductDAO dao = new ProductDAO(getServletContext());
        Product product = dao.getById(id);

        // nếu product không tồn tại
        if (product == null) {
            response.sendRedirect("products");
            return;
        }

        HttpSession session = request.getSession();

        Cart cart = (Cart) session.getAttribute("cart");

        // tạo cart mới nếu chưa có
        if (cart == null) {
            cart = new Cart();
        }

        // tạo cart item
        CartItem item = new CartItem(product, 1);

        // thêm vào giỏ
        cart.add(item);

        // lưu lại session
        session.setAttribute("cart", cart);

        // chuyển tới trang giỏ hàng
        response.sendRedirect("order.jsp");
    }
}