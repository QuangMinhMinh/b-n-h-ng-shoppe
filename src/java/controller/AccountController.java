package controller;

import dal.AccountDAO;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Account;
// /account
public class AccountController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        AccountDAO dao = new AccountDAO(getServletContext());

        if (action == null || action.isEmpty()) {
            listAccounts(request, response, dao);
        } else if ("add".equals(action)) {
            showAddForm(request, response);
        } else if ("update".equals(action)) {
            showUpdateForm(request, response, dao);
        } else if ("delete".equals(action)) {
            deleteAccount(request, response, dao);
        } else if ("toggle".equals(action)) {
            toggleAccount(request, response, dao);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        AccountDAO dao = new AccountDAO(getServletContext());

        if ("insert".equals(action)) {
            insertAccount(request, response, dao);
        } else if ("update".equals(action)) {
            updateAccount(request, response, dao);
        }
    }

    // ==================== GET Actions ====================

    private void listAccounts(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws ServletException, IOException {
        request.setAttribute("accounts", dao.getAll());
        request.getRequestDispatcher("/admin/accounts.jsp").forward(request, response);
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/admin/account-form.jsp").forward(request, response);
    }

    private void showUpdateForm(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        Account acc = dao.getById(id);
        request.setAttribute("account", acc);
        request.getRequestDispatcher("/admin/account-form.jsp").forward(request, response);
    }

    private void deleteAccount(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws IOException {
        String id = request.getParameter("id");
        dao.delete(id);
        response.sendRedirect(request.getContextPath() + "/admin/accounts");
    }

    private void toggleAccount(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws IOException {
        String id = request.getParameter("id");
        dao.toggleUse(id);
        response.sendRedirect(request.getContextPath() + "/admin/accounts");
    }

    // ==================== POST Actions ====================

    private void insertAccount(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws ServletException, IOException {
        Account acc = parseAccountFromRequest(request);

        String error = validateAccount(acc, true);
        if (error != null) {
            forwardWithError(request, response, error);
            return;
        }

        // Check duplicate account
        if (dao.getById(acc.getAccount()) != null) {
            forwardWithError(request, response, "Tài khoản đã tồn tại: " + acc.getAccount());
            return;
        }

        dao.insert(acc);
        response.sendRedirect(request.getContextPath() + "/admin/accounts");
    }

    private void updateAccount(HttpServletRequest request, HttpServletResponse response, AccountDAO dao)
            throws ServletException, IOException {
        Account acc = parseAccountFromRequest(request);

        String error = validateAccount(acc, false);
        if (error != null) {
            forwardWithError(request, response, error);
            return;
        }

        dao.update(acc);
        response.sendRedirect(request.getContextPath() + "/admin/accounts");
    }

    // ==================== Helpers ====================

    private Account parseAccountFromRequest(HttpServletRequest request) {
        String accountId = request.getParameter("account");
        String pass = request.getParameter("pass");
        String lastName = request.getParameter("lastName");
        String firstName = request.getParameter("firstName");
        String phone = request.getParameter("phone");
        boolean gender = "1".equals(request.getParameter("gender"));
        boolean isUse = "1".equals(request.getParameter("isUse"));

        int roleInSystem;
        try {
            String roleStr = request.getParameter("roleInSystem");
            roleInSystem = (roleStr != null && !roleStr.isEmpty()) ? Integer.parseInt(roleStr) : 0;
        } catch (NumberFormatException e) {
            roleInSystem = 0;
        }

        Date birthday = parseBirthday(request.getParameter("birthday"));

        return new Account(accountId, pass, lastName, firstName, birthday, gender, phone, isUse, roleInSystem);
    }

    private Date parseBirthday(String birthdayStr) {
        if (birthdayStr == null || birthdayStr.isEmpty()) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(birthdayStr);
        } catch (ParseException e) {
            return null;
        }
    }

    private String validateAccount(Account acc, boolean isInsert) {
        if (acc.getAccount() == null || acc.getAccount().trim().isEmpty()) {
            return "Tên tài khoản không được để trống";
        }
        if (isInsert && (acc.getPass() == null || acc.getPass().trim().isEmpty())) {
            return "Mật khẩu không được để trống";
        }
        if (acc.getFirstName() == null || acc.getFirstName().trim().isEmpty()) {
            return "Tên không được để trống";
        }
        return null;
    }

    private void forwardWithError(HttpServletRequest request, HttpServletResponse response, String errorMessage)
            throws ServletException, IOException {
        request.setAttribute("errorMessage", errorMessage);
        request.getRequestDispatcher("/admin/account-form.jsp").forward(request, response);
    }
}
