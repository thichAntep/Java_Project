package Proccess;

import Database.Connect;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class LoaiSan {
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT MaLoai,TenLoai,GiaThue FROM LoaiSan ORDER BY MaLoai");
    }
    public static void insert(String ma, String ten, BigDecimal gia) throws SQLException {
        Connect.update("INSERT INTO LoaiSan(MaLoai,TenLoai,GiaThue) VALUES(?,?,?)", ma, ten, gia);
    }
    public static void update(String ma, String ten, BigDecimal gia) throws SQLException {
        Connect.update("UPDATE LoaiSan SET TenLoai=?,GiaThue=? WHERE MaLoai=?", ten, gia, ma);
    }
    public static void delete(String ma) throws SQLException {
        Connect.update("DELETE FROM LoaiSan WHERE MaLoai=?", ma);
    }
}
