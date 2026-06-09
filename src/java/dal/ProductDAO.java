package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import model.Product;

public class ProductDAO implements Accessible<Product> {

    private final ConnectDB connectDB;

    public ProductDAO(ServletContext context) {
        this.connectDB = new ConnectDB(context);
    }

    // =========================
    // GET ALL PRODUCTS
    // =========================
    @Override
    public List<Product> getAll() {

        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products ORDER BY postedDate DESC";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // GET PRODUCT BY ID
    // =========================
    @Override
    public Product getById(Object id) {

        String sql = "SELECT * FROM products WHERE productId=?";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, (String) id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // =========================
    // GET PRODUCTS BY CATEGORY
    // =========================
    public List<Product> getByCategory(String typeId) {

        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE typeId=? ORDER BY postedDate DESC";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, typeId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // INSERT PRODUCT
    // =========================
    @Override
    public boolean insert(Product obj) {

        String sql = "INSERT INTO products(productId,productName,productImage,brief,typeId,account,unit,price,discount) VALUES(?,?,?,?,?,?,?,?,?)";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getProductId());
            ps.setString(2, obj.getProductName());
            ps.setString(3, obj.getProductImage() != null ? obj.getProductImage() : "");
            ps.setString(4, obj.getBrief() != null ? obj.getBrief() : "");
            ps.setString(5, obj.getTypeId());
            ps.setString(6, obj.getAccount());
            ps.setString(7, obj.getUnit() != null ? obj.getUnit() : "pcs");
            ps.setInt(8, obj.getPrice());
            ps.setInt(9, obj.getDiscount());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // UPDATE PRODUCT
    // =========================
    @Override
    public boolean update(Product obj) {

        String sql = "UPDATE products SET productName=?,productImage=?,brief=?,typeId=?,account=?,unit=?,price=?,discount=? WHERE productId=?";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getProductName());
            ps.setString(2, obj.getProductImage());
            ps.setString(3, obj.getBrief());
            ps.setString(4, obj.getTypeId());
            ps.setString(5, obj.getAccount());
            ps.setString(6, obj.getUnit());
            ps.setInt(7, obj.getPrice());
            ps.setInt(8, obj.getDiscount());
            ps.setString(9, obj.getProductId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // DELETE PRODUCT
    // =========================
    @Override
    public boolean delete(Object id) {

        String sql = "DELETE FROM products WHERE productId=?";

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, (String) id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // FILTER PRODUCTS
    // =========================
    public List<Product> filterProducts(String keyword,
                                        String min,
                                        String max,
                                        String discount,
                                        String sort,
                                        String sortName) {

        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE 1=1 ";

        if (keyword != null && !keyword.isEmpty()) {
            sql += "AND productName LIKE ? ";
        }

        if (min != null && !min.isEmpty()) {
            sql += "AND price >= ? ";
        }

        if (max != null && !max.isEmpty()) {
            sql += "AND price <= ? ";
        }

        if ("yes".equals(discount)) {
            sql += "AND discount > 0 ";
        }

        if ("no".equals(discount)) {
            sql += "AND discount = 0 ";
        }

        // SORT NAME
        if (sortName != null && !sortName.isEmpty()) {

            if ("asc".equals(sortName))
                sql += "ORDER BY productName ASC ";

            else if ("desc".equals(sortName))
                sql += "ORDER BY productName DESC ";
        }

        // SORT PRICE
        else if (sort != null && !sort.isEmpty()) {

            if ("asc".equals(sort))
                sql += "ORDER BY price ASC ";

            else if ("desc".equals(sort))
                sql += "ORDER BY price DESC ";
        }

        try (Connection conn = connectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;

            if (keyword != null && !keyword.isEmpty())
                ps.setString(index++, "%" + keyword + "%");

            if (min != null && !min.isEmpty())
                ps.setInt(index++, Integer.parseInt(min));

            if (max != null && !max.isEmpty())
                ps.setInt(index++, Integer.parseInt(max));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // MAP RESULTSET -> PRODUCT
    // =========================
    private Product mapRow(ResultSet rs) throws SQLException {

        return new Product(
                rs.getString("productId"),
                rs.getString("productName"),
                rs.getString("productImage"),
                rs.getString("brief"),
                rs.getDate("postedDate"),
                rs.getString("typeId"),
                rs.getString("account"),
                rs.getString("unit"),
                rs.getInt("price"),
                rs.getInt("discount")
        );
    }
}