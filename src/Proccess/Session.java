package Proccess;

/** Luu thong tin nguoi dung dang dang nhap. */
public class Session {
    public static String tenDangNhap;
    public static String hoTen;
    public static String vaiTro;

    public static boolean isQuanLy() {
        return "QuanLy".equals(vaiTro);
    }
}
