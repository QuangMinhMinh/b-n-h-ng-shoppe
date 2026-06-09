package controller;

import dal.AccountDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import model.Account;
import utils.SessionManager;

public class LoginController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String account = request.getParameter("account");
        String pass = request.getParameter("pass");

        AccountDAO dao = new AccountDAO(getServletContext());
        Account acc = dao.login(account, pass);

        if (acc != null) {

            // Kiểm tra tài khoản đã đăng nhập ở nơi khác chưa
            if (SessionManager.isLogged(acc.getAccount())) {

                request.setAttribute("error", "Tài khoản đã đăng nhập ở nơi khác!");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;

            }

            // tạo session
            HttpSession session = request.getSession();

            session.setAttribute("account", acc.getAccount());
            session.setAttribute("fullName", acc.getFullName());
            session.setAttribute("role", acc.getRoleInSystem());

            // lưu session vào SessionManager
            SessionManager.addUser(acc.getAccount(), session);

            response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");

        } else {

            request.setAttribute("error", "Tài khoản hoặc mật khẩu không đúng hoặc tài khoản đã bị khóa.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

        }
    }
}