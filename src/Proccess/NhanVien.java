package Proccess;

import Database.Connect;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class NhanVien {
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT MaNV,TenNV,GioiTinh,SDT,ChucVu,Luong FROM NhanVien ORDER BY MaNV");
    }
    public static void insert(String ma, String ten, String gt, String sdt, String cv, BigDecimal luong) throws SQLException {
        Connect.update("INSERT INTO NhanVien(MaNV,TenNV,GioiTinh,SDT,ChucVu,Luong) VALUES(?,?,?,?,?,?)",
            ma, ten, gt, sdt, cv, luong);
    }
    public static void update(String ma, String ten, String gt, String sdt, String cv, BigDecimal luong) throws SQLException {
        Connect.update("UPDATE NhanVien SET TenNV=?,GioiTinh=?,SDT=?,ChucVu=?,Luong=? WHERE MaNV=?",
            ten, gt, sdt, cv, luong, ma);
    }
    public static void delete(String ma) throws SQLException {
        Connect.update("DELETE FROM NhanVien WHERE MaNV=?", ma);
    }
}
