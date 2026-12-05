package Proccess;

import Database.Connect;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
/*file Dichvu chua cac ham lay du lieu update(cập nhât) , insert(thêm), delte(xóa )*/
public class DichVu {
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT MaDV,TenDV,DonVi,DonGia FROM DichVu ORDER BY MaDV");
    }
    public static void insert(String ma, String ten, String dv, BigDecimal gia) throws SQLException {
        Connect.update("INSERT INTO DichVu(MaDV,TenDV,DonVi,DonGia) VALUES(?,?,?,?)", ma, ten, dv, gia);
    }
    public static void update(String ma, String ten, String dv, BigDecimal gia) throws SQLException {
        Connect.update("UPDATE DichVu SET TenDV=?,DonVi=?,DonGia=? WHERE MaDV=?", ten, dv, gia, ma);
    }
    public static void delete(String ma) throws SQLException {
        Connect.update("DELETE FROM DichVu WHERE MaDV=?", ma);
    }
}
