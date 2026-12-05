package Proccess;

import Database.Connect;
import java.sql.SQLException;

/** Dang nhap / dang ky. */
public class TaiKhoan {

    /** Tra ve true neu dung tai khoan, dong thoi luu vao Session. */
    public static boolean dangNhap(String user, String pass) throws SQLException {
        Object[] r = Connect.queryOne(
            "SELECT TenDangNhap, HoTen, VaiTro FROM TaiKhoan WHERE TenDangNhap=? AND MatKhau=?",
            user, Util.sha256(pass));
        if (r == null) return false;
        Session.tenDangNhap = (String) r[0];
        Session.hoTen = (String) r[1];
        Session.vaiTro = (String) r[2];
        return true;
    }

    public static boolean tonTai(String user) throws SQLException {
        return Connect.queryOne("SELECT 1 FROM TaiKhoan WHERE TenDangNhap=?", user) != null;
    }

    /** Dang ky moi: mac dinh vai tro NhanVien. */
    public static void dangKy(String user, String pass, String hoTen) throws SQLException {
        Connect.update("INSERT INTO TaiKhoan(TenDangNhap,MatKhau,HoTen,VaiTro) VALUES(?,?,?,N'NhanVien')",
            user, Util.sha256(pass), hoTen);
    }
}
