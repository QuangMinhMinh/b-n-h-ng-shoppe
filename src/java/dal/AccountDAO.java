package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import model.Account;

public class AccountDAO implements Accessible<Account> {
    private final ConnectDB connectDB;

    public AccountDAO(ServletContext context) {
        this.connectDB = new ConnectDB(context);
    }

    @Override
    public List<Account> getAll() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT account, pass, lastName, firstName, birthday, gender, phone, isUse, roleInSystem FROM accounts";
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
    public Account getById(Object id) {
        String sql = "SELECT account, pass, lastName, firstName, birthday, gender, phone, isUse, roleInSystem FROM accounts WHERE account = ?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, (String) id);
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

    public Account login(String account, String pass) {
        String sql = "SELECT account, pass, lastName, firstName, birthday, gender, phone, isUse, roleInSystem FROM accounts WHERE account = ? AND pass = ? AND isUse = 1";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, account);
            ps.setString(2, pass);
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
    public boolean insert(Account obj) {
        String sql = "INSERT INTO accounts (account, pass, lastName, firstName, birthday, gender, phone, isUse, roleInSystem) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getAccount());
            ps.setString(2, obj.getPass());
            ps.setString(3, obj.getLastName());
            ps.setString(4, obj.getFirstName());
            if (obj.getBirthday() != null) {
                ps.setDate(5, new java.sql.Date(obj.getBirthday().getTime()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            ps.setBoolean(6, obj.isGender());
            ps.setString(7, obj.getPhone());
            ps.setBoolean(8, obj.isUse());
            ps.setInt(9, obj.getRoleInSystem());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean update(Account obj) {
        String sql = "UPDATE accounts SET pass=?, lastName=?, firstName=?, birthday=?, gender=?, phone=?, isUse=?, roleInSystem=? WHERE account=?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getPass());
            ps.setString(2, obj.getLastName());
            ps.setString(3, obj.getFirstName());
            if (obj.getBirthday() != null) {
                ps.setDate(4, new java.sql.Date(obj.getBirthday().getTime()));
            } else {
                ps.setNull(4, Types.DATE);
            }
            ps.setBoolean(5, obj.isGender());
            ps.setString(6, obj.getPhone());
            ps.setBoolean(7, obj.isUse());
            ps.setInt(8, obj.getRoleInSystem());
            ps.setString(9, obj.getAccount());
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
        String sql = "DELETE FROM accounts WHERE account = ?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, (String) id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    public boolean toggleUse(String account) {
        String sql = "UPDATE accounts SET isUse = ~isUse WHERE account = ?";
        Connection conn = null;
        try {
            conn = connectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, account);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(conn);
        }
        return false;
    }

    private Account mapRow(ResultSet rs) throws SQLException {
        return new Account(
            rs.getString("account"),
            rs.getString("pass"),
            rs.getString("lastName"),
            rs.getString("firstName"),
            rs.getDate("birthday"),
            rs.getBoolean("gender"),
            rs.getString("phone"),
            rs.getBoolean("isUse"),
            rs.getInt("roleInSystem")
        );
    }

    private void closeConnection(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
