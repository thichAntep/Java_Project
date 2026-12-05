package Proccess;

import Database.Connect;
import java.sql.SQLException;
import java.util.List;

public class San {
    /** MaSan, TenSan, MaLoai, TenLoai, GiaThue, TrangThai */
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT S.MaSan,S.TenSan,S.MaLoai,L.TenLoai,L.GiaThue,S.TrangThai "
            + "FROM San S JOIN LoaiSan L ON L.MaLoai=S.MaLoai ORDER BY S.MaSan");
    }
    public static void insert(String ma, String ten, String loai, String tt) throws SQLException {
        Connect.update("INSERT INTO San(MaSan,TenSan,MaLoai,TrangThai) VALUES(?,?,?,?)", ma, ten, loai, tt);
    }
    public static void update(String ma, String ten, String loai, String tt) throws SQLException {
        Connect.update("UPDATE San SET TenSan=?,MaLoai=?,TrangThai=? WHERE MaSan=?", ten, loai, tt, ma);
    }
    public static void delete(String ma) throws SQLException {
        Connect.update("DELETE FROM San WHERE MaSan=?", ma);
    }
}
