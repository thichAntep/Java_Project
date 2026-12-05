package Database;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/** Lop ket noi SQL Server (JDBC) + cac ham truy van dung chung. */
public class Connect {

    private static final Properties cfg = new Properties();

    static {
        cfg.setProperty("server", "localhost");
        cfg.setProperty("port", "1433");
        cfg.setProperty("database", "QuanLySanBong");
        cfg.setProperty("user", "sa");
        cfg.setProperty("password", "123456");
        try (FileInputStream in = new FileInputStream("db.properties")) {
            cfg.load(in);
        } catch (IOException e) {
            // khong co file thi dung gia tri mac dinh
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:sqlserver://" + cfg.getProperty("server") + ":" + cfg.getProperty("port")
                + ";databaseName=" + cfg.getProperty("database")
                + ";encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url, cfg.getProperty("user"), cfg.getProperty("password"));
    }

    private static void bind(PreparedStatement ps, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    /** SELECT: tra ve danh sach dong, moi dong la mang Object theo thu tu cot. */
    public static List<Object[]> query(String sql, Object... params) throws SQLException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();
                List<Object[]> list = new ArrayList<>();
                while (rs.next()) {
                    Object[] row = new Object[n];
                    for (int i = 0; i < n; i++) {
                        row[i] = rs.getObject(i + 1);
                    }
                    list.add(row);
                }
                return list;
            }
        }
    }

    /** SELECT lay 1 dong dau tien (null neu khong co). */
    public static Object[] queryOne(String sql, Object... params) throws SQLException {
        List<Object[]> l = query(sql, params);
        return l.isEmpty() ? null : l.get(0);
    }

    /** INSERT / UPDATE / DELETE: tra ve so dong bi anh huong. */
    public static int update(String sql, Object... params) throws SQLException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, params);
            return ps.executeUpdate();
        }
    }
}
