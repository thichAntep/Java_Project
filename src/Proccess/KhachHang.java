package Proccess;

import Database.Connect;
import java.sql.SQLException;
import java.util.List;

public class KhachHang {
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT MaKH,TenKH,SDT,DiaChi FROM KhachHang ORDER BY MaKH");
    }
    /** Tim khach theo SDT: MaKH, TenKH (null neu chua co). */
    public static Object[] timTheoSdt(String sdt) throws SQLException {
        return Connect.queryOne("SELECT TOP 1 MaKH,TenKH FROM KhachHang WHERE SDT=?", sdt);
    }
    /** Dung khi dat san: khach cu thi lay ma, khach moi thi tu them. */
    public static String timHoacThem(String ten, String sdt) throws SQLException {
        Object[] r = timTheoSdt(sdt);
        if (r != null) return (String) r[0];
        Object[] m = Connect.queryOne("SELECT ISNULL(MAX(TRY_CAST(SUBSTRING(MaKH,3,8) AS INT)),0)+1 "
            + "FROM KhachHang WHERE MaKH LIKE 'KH%'");
        String ma = String.format("KH%02d", ((Number) m[0]).intValue());
        insert(ma, ten, sdt, "");
        return ma;
    }
    public static void insert(String ma, String ten, String sdt, String dc) throws SQLException {
        Connect.update("INSERT INTO KhachHang(MaKH,TenKH,SDT,DiaChi) VALUES(?,?,?,?)", ma, ten, sdt, dc);
    }
    public static void update(String ma, String ten, String sdt, String dc) throws SQLException {
        Connect.update("UPDATE KhachHang SET TenKH=?,SDT=?,DiaChi=? WHERE MaKH=?", ten, sdt, dc, ma);
    }
    public static void delete(String ma) throws SQLException {
        Connect.update("DELETE FROM KhachHang WHERE MaKH=?", ma);
    }
}
