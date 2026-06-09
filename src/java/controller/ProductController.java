package controller;

import dal.CategoryDAO;
import dal.ProductDAO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import model.Product;

public class ProductController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String uri = request.getRequestURI();

        ProductDAO productDAO = new ProductDAO(getServletContext());
        CategoryDAO categoryDAO = new CategoryDAO(getServletContext());

        // ADMIN ROUTES
        if (uri.contains("/admin/products")) {
            handleAdminRoutes(request, response, productDAO, categoryDAO);
            return;
        }

        // PUBLIC ROUTES
        handlePublicRoutes(request, response, productDAO, categoryDAO);
    }

    // =========================
    // PUBLIC ROUTES
    // =========================
    private void handlePublicRoutes(HttpServletRequest request,
            HttpServletResponse response,
            ProductDAO productDAO,
            CategoryDAO categoryDAO)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String min = request.getParameter("min");
        String max = request.getParameter("max");
        String discount = request.getParameter("discount");
        String sort = request.getParameter("sort");
        String typeId = request.getParameter("typeId");
        String productId = request.getParameter("id");
        String sortName = request.getParameter("sortName");

        // PRODUCT DETAIL
        if (productId != null && !productId.isEmpty()) {

            Product product = productDAO.getById(productId);

            if (product == null) {
                response.sendRedirect("products");
                return;
            }

            HttpSession session = request.getSession();

            List<Product> viewed
                    = (List<Product>) session.getAttribute("viewed");

            if (viewed == null) {
                viewed = new ArrayList<>();
            }

            // tránh trùng
            boolean exists = false;

            for (Product p : viewed) {
                if (p.getProductId().equals(product.getProductId())) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                viewed.add(product);
            }

            // chỉ giữ 5 sản phẩm gần nhất
            if (viewed.size() > 5) {
                viewed.remove(0);
            }

            session.setAttribute("viewed", viewed);

            // USER SEGMENT (average price)
            double total = 0;

            for (Product p : viewed) {
                total += p.getPrice();
            }

            double avg = total / viewed.size();

            String segment;

            if (avg < 5000000) {
                segment = "Low Income";
            } else if (avg <= 15000000) {
                segment = "Middle Income";
            } else {
                segment = "High Income";
            }

            session.setAttribute("segment", segment);

            request.setAttribute("product", product);
            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/product-details.jsp")
                    .forward(request, response);

            return;
        }

        List<Product> products;

        // FILTER
        if ((keyword != null && !keyword.isEmpty())
                || (min != null && !min.isEmpty())
                || (max != null && !max.isEmpty())
                || (discount != null && !discount.isEmpty())
                || (sort != null && !sort.isEmpty())
                || (sortName != null && !sortName.isEmpty())) {

            products = productDAO.filterProducts(keyword, min, max, discount, sort, sortName);
        } // CATEGORY
        else if (typeId != null && !typeId.isEmpty()) {

            String catId = typeId;
            products = productDAO.getByCategory(catId);
        } // ALL PRODUCTS
        else {
            products = productDAO.getAll();
        }

        request.setAttribute("products", products);
        request.setAttribute("categories", categoryDAO.getAll());

        request.getRequestDispatcher("/product-portfolio.jsp")
                .forward(request, response);
    }

    // =========================
    // ADMIN ROUTES
    // =========================
    private void handleAdminRoutes(HttpServletRequest request,
            HttpServletResponse response,
            ProductDAO productDAO,
            CategoryDAO categoryDAO)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || action.isEmpty()) {

            request.setAttribute("products", productDAO.getAll());
            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/admin/products.jsp")
                    .forward(request, response);

        } else if ("add".equals(action)) {

            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/admin/product-form.jsp")
                    .forward(request, response);

        } else if ("update".equals(action)) {

            String id = request.getParameter("id");

            Product product = productDAO.getById(id);

            request.setAttribute("product", product);
            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/admin/product-form.jsp")
                    .forward(request, response);

        } else if ("delete".equals(action)) {

            String id = request.getParameter("id");

            productDAO.delete(id);

            response.sendRedirect(request.getContextPath() + "/admin/products");
        }
    }

    // =========================
    // POST
    // =========================
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        ProductDAO productDAO = new ProductDAO(getServletContext());
        CategoryDAO categoryDAO = new CategoryDAO(getServletContext());

        if ("insert".equals(action)) {

            insertProduct(request, response, productDAO, categoryDAO);

        } else if ("update".equals(action)) {

            updateProduct(request, response, productDAO, categoryDAO);
        }
    }

    // INSERT
    private void insertProduct(HttpServletRequest request,
            HttpServletResponse response,
            ProductDAO productDAO,
            CategoryDAO categoryDAO)
            throws ServletException, IOException {

        Product product = parseProductFromRequest(request);

        String error = validateProduct(product);

        if (error != null) {

            request.setAttribute("errorMessage", error);
            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/admin/product-form.jsp")
                    .forward(request, response);
            return;
        }

        productDAO.insert(product);

        response.sendRedirect(request.getContextPath() + "/admin/products");
    }

    // UPDATE
    private void updateProduct(HttpServletRequest request,
            HttpServletResponse response,
            ProductDAO productDAO,
            CategoryDAO categoryDAO)
            throws ServletException, IOException {

        Product product = parseProductFromRequest(request);

        String error = validateProduct(product);

        if (error != null) {

            request.setAttribute("errorMessage", error);
            request.setAttribute("categories", categoryDAO.getAll());

            request.getRequestDispatcher("/admin/product-form.jsp")
                    .forward(request, response);
            return;
        }

        productDAO.update(product);

        response.sendRedirect(request.getContextPath() + "/admin/products");
    }

    // PARSE PRODUCT
    private Product parseProductFromRequest(HttpServletRequest request) {

        String productId = request.getParameter("productId");
        String productName = request.getParameter("productName");
        String productImage = request.getParameter("productImage");
        String brief = request.getParameter("brief");
        String account = request.getParameter("account");
        String unit = request.getParameter("unit");
        String typeId = request.getParameter("typeId");

        int price = parseInt(request.getParameter("price"));
        int discount = parseInt(request.getParameter("discount"));

        return new Product(
                productId,
                productName,
                productImage,
                brief,
                null,
                typeId,
                account,
                unit,
                price,
                discount
        );
    }

    private int parseInt(String value) {

        if (value == null || value.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(value);
    }

    // VALIDATE
    private String validateProduct(Product p) {

        if (p.getProductId() == null || p.getProductId().isEmpty()) {
            return "Product ID không được để trống";
        }

        if (p.getProductName() == null || p.getProductName().isEmpty()) {
            return "Tên sản phẩm không được để trống";
        }

        if ("0".equals(p.getTypeId())) {
            return "Vui lòng chọn danh mục";
        }

        if (p.getPrice() < 0) {
            return "Giá không hợp lệ";
        }

        if (p.getDiscount() < 0 || p.getDiscount() > 100) {
            return "Giảm giá phải từ 0 đến 100";
        }

        return null;
    }
}
