package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.servlet.ServletContext;

public class ConnectDB {
    private final String url;
    private final String user;
    private final String password;

    public ConnectDB(ServletContext context) {
        this.url = context.getInitParameter("db.url");
        this.user = context.getInitParameter("db.user");
        this.password = context.getInitParameter("db.password");
    }

      public ConnectDB(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQL Server JDBC driver not found", e);
        }
        return DriverManager.getConnection(url, user, password);
    }
    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=ProductIntro;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "12345";

        ConnectDB db = new ConnectDB(url, user, password);

        try (Connection conn = db.getConnection()) {
            System.out.println("Kết nối thành công!");
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại!");
            e.printStackTrace();
        }
    }
            
}
