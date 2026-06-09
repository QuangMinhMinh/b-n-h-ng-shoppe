package controller;

import dal.CategoryDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Category;

public class CategoryController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        CategoryDAO dao = new CategoryDAO(getServletContext());

        if (action == null || action.isEmpty()) {
            listCategories(request, response, dao);
        } else if ("add".equals(action)) {
            showAddForm(request, response);
        } else if ("update".equals(action)) {
            showUpdateForm(request, response, dao);
        } else if ("delete".equals(action)) {
            deleteCategory(request, response, dao);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        CategoryDAO dao = new CategoryDAO(getServletContext());

        if ("insert".equals(action)) {
            insertCategory(request, response, dao);
        } else if ("update".equals(action)) {
            updateCategory(request, response, dao);
        }
    }

    // ==================== GET Actions ====================

    private void listCategories(HttpServletRequest request, HttpServletResponse response, CategoryDAO dao)
            throws ServletException, IOException {
        request.setAttribute("categories", dao.getAll());
        request.getRequestDispatcher("/admin/categories.jsp").forward(request, response);
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/admin/category-form.jsp").forward(request, response);
    }

    private void showUpdateForm(HttpServletRequest request, HttpServletResponse response, CategoryDAO dao)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Category cat = dao.getById(id);
        request.setAttribute("category", cat);
        request.getRequestDispatcher("/admin/category-form.jsp").forward(request, response);
    }

    private void deleteCategory(HttpServletRequest request, HttpServletResponse response, CategoryDAO dao)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);
        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }

    // ==================== POST Actions ====================

    private void insertCategory(HttpServletRequest request, HttpServletResponse response, CategoryDAO dao)
            throws ServletException, IOException {
        String categoryName = request.getParameter("categoryName");
        String memo = request.getParameter("memo");

        String error = validateCategory(categoryName);
        if (error != null) {
            forwardWithError(request, response, error);
            return;
        }

        Category cat = new Category(0, categoryName.trim(), memo);
        dao.insert(cat);
        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }

    private void updateCategory(HttpServletRequest request, HttpServletResponse response, CategoryDAO dao)
            throws ServletException, IOException {
        String categoryName = request.getParameter("categoryName");
        String memo = request.getParameter("memo");

        String error = validateCategory(categoryName);
        if (error != null) {
            forwardWithError(request, response, error);
            return;
        }

        try {
            int typeId = Integer.parseInt(request.getParameter("typeId"));
            Category cat = new Category(typeId, categoryName.trim(), memo);
            dao.update(cat);
            response.sendRedirect(request.getContextPath() + "/admin/categories");
        } catch (NumberFormatException e) {
            forwardWithError(request, response, "ID danh mục không hợp lệ");
        }
    }

    // ==================== Helpers ====================

    private String validateCategory(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return "Tên danh mục không được để trống";
        }
        return null;
    }

    private void forwardWithError(HttpServletRequest request, HttpServletResponse response, String errorMessage)
            throws ServletException, IOException {
        request.setAttribute("errorMessage", errorMessage);
        request.getRequestDispatcher("/admin/category-form.jsp").forward(request, response);
    }
}
