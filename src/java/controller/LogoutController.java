package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import utils.SessionManager;

public class LogoutController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            String account = (String) session.getAttribute("account");

            if (account != null) {
                SessionManager.removeUser(account);
            }

            session.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/home");
    }
}