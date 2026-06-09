/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

/**
 *
 * @author Nguyen Le Quang Minh
 */

import java.sql.*;
import javax.servlet.ServletContext;
import java.util.ArrayList;
import java.util.List;
import model.Order;

public class OrderDAO {

    private ConnectDB db;

    public OrderDAO(ServletContext context) {
        db = new ConnectDB(context);
    }

    // ==============================
    // Tạo đơn hàng
    // ==============================
    public int createOrder(String account,
            String phone,
            String address,
            double totalMoney) {

        int orderId = 0;

        try {

            String sql = "INSERT INTO orders(account,phone,address,status,totalMoney) VALUES(?,?,?,?,?)";

            PreparedStatement ps
                    = db.getConnection().prepareStatement(
                            sql,
                            Statement.RETURN_GENERATED_KEYS
                    );

            ps.setString(1, account);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.setString(4, "Pending");
            ps.setDouble(5, totalMoney);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    // ==============================
    // Lưu chi tiết đơn hàng
    // ==============================
    public void addOrderDetail(
            int orderId,
            String productId,
            String productName,
            int quantity,
            double price,
            String productImage
    ) {

        try {

            double total = quantity * price;

            String sql
                    = "INSERT INTO order_details(orderId,productId,productName,price,quantity,total,productImage) "
                    + "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps
                    = db.getConnection().prepareStatement(sql);

            ps.setInt(1, orderId);
            ps.setString(2, productId);
            ps.setString(3, productName);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);
            ps.setDouble(6, total);
            ps.setString(7, productImage);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // ==============================
    // Lấy tất cả đơn hàng
    // ==============================
    public List<Order> getOrders() {

        List<Order> list = new ArrayList<>();

        try {

            String sql
                    = "SELECT o.orderId,o.account,o.phone,o.address,o.status,o.totalMoney,o.orderDate,"
                    + "d.productName,d.productImage,d.price,d.quantity,d.total "
                    + "FROM orders o "
                    + "JOIN order_details d ON o.orderId = d.orderId "
                    + "ORDER BY o.orderId DESC";

            PreparedStatement ps
                    = db.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order o = new Order();

                o.setOrderId(rs.getInt("orderId"));
                o.setAccount(rs.getString("account"));
                o.setPhone(rs.getString("phone"));
                o.setAddress(rs.getString("address"));
                o.setStatus(rs.getString("status"));
                o.setTotalMoney(rs.getDouble("totalMoney"));
                o.setOrderDate(rs.getTimestamp("orderDate"));

                // product info
                o.setProductName(rs.getString("productName"));
                o.setProductImage(rs.getString("productImage"));
                o.setPrice(rs.getDouble("price"));
                o.setQuantity(rs.getInt("quantity"));
                o.setTotal(rs.getDouble("total"));

                list.add(o);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ==============================
    // Lấy đơn hàng theo account
    // ==============================
    public List<Order> getOrdersByAccount(String account) {

        List<Order> list = new ArrayList<>();

        try {

            String sql
                    = "SELECT o.orderId,o.account,o.phone,o.address,o.status,o.totalMoney,o.orderDate,"
                    + "d.productName,d.productImage,d.price,d.quantity,d.total "
                    + "FROM orders o "
                    + "JOIN order_details d ON o.orderId = d.orderId "
                    + "WHERE o.account = ? "
                    + "ORDER BY o.orderDate DESC";

            PreparedStatement ps
                    = db.getConnection().prepareStatement(sql);

            ps.setString(1, account);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order o = new Order();

                o.setOrderId(rs.getInt("orderId"));
                o.setAccount(rs.getString("account"));
                o.setPhone(rs.getString("phone"));
                o.setAddress(rs.getString("address"));
                o.setStatus(rs.getString("status"));
                o.setTotalMoney(rs.getDouble("totalMoney"));
                o.setOrderDate(rs.getTimestamp("orderDate"));

                // product info
                o.setProductName(rs.getString("productName"));
                o.setProductImage(rs.getString("productImage"));
                o.setPrice(rs.getDouble("price"));
                o.setQuantity(rs.getInt("quantity"));
                o.setTotal(rs.getDouble("total"));

                list.add(o);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}