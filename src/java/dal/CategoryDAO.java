package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import model.Category;

public class CategoryDAO implements Accessible<Category> {
    private final ConnectDB connectDB;

    public CategoryDAO(ServletContext context) {
        this.connectDB = new ConnectDB(context);
    }

    @Override
    public List<Category> getAll() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT typeId, categoryName, memo FROM categories ORDER BY typeId";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return list;
    }

    @Override
    public Category getById(Object id) {
        String sql = "SELECT typeId, categoryName, memo FROM categories WHERE typeId = ?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, (Integer) id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return null;
    }

    @Override
    public boolean insert(Category obj) {
        String sql = "INSERT INTO categories (categoryName, memo) VALUES (?, ?)";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getCategoryName());
            ps.setString(2, obj.getMemo() != null ? obj.getMemo() : "");
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean update(Category obj) {
        String sql = "UPDATE categories SET categoryName=?, memo=? WHERE typeId=?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getCategoryName());
            ps.setString(2, obj.getMemo() != null ? obj.getMemo() : "");
            ps.setInt(3, obj.getTypeId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean delete(Object id) {
        String sql = "DELETE FROM categories WHERE typeId = ?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, (Integer) id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    private Category mapRow(ResultSet rs) throws SQLException {
        return new Category(
            rs.getInt("typeId"),
            rs.getString("categoryName"),
            rs.getString("memo")
        );
    }

    private void closeConnection(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
