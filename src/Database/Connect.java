package Database;

import java.io.File;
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
        loadConfig();
    }

    /** Tim db.properties: thu muc chay, thu muc cha, thu muc chua class/jar (va cha cua no). */
    private static void loadConfig() {
        List<File> dirs = new ArrayList<>();
        File d = new File(System.getProperty("user.dir"));
        for (int i = 0; i < 3 && d != null; i++, d = d.getParentFile()) {
            dirs.add(d);
        }
        try {
            File loc = new File(Connect.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            d = loc.isFile() ? loc.getParentFile() : loc;
            for (int i = 0; i < 4 && d != null; i++, d = d.getParentFile()) {
                dirs.add(d);
            }
        } catch (Exception e) {
            // bo qua
        }
        for (File dir : dirs) {
            File f = new File(dir, "db.properties");
            if (f.isFile()) {
                try (FileInputStream in = new FileInputStream(f)) {
                    cfg.load(in);
                    configPath = f.getAbsolutePath();
                    return;
                } catch (IOException e) {
                    // thu thu muc tiep theo
                }
            }
        }
    }

    private static String configPath = null;

    /** Duong dan db.properties dang dung (null neu khong tim thay). */
    public static String getConfigPath() {
        return configPath;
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
