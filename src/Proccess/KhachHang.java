package Proccess;

import Database.Connect;
import java.sql.SQLException;
import java.util.List;

public class KhachHang {
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT MaKH,TenKH,SDT,DiaChi FROM KhachHang ORDER BY MaKH");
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
