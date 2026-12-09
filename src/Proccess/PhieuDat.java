package Proccess;

import Database.Connect;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

/** Dat san, dich vu di kem va thanh toan. */
public class PhieuDat {
    public static final String DANG_DAT = "Đang đặt";
    public static final String DA_TT = "Đã thanh toán";
    public static final String DA_HUY = "Đã hủy";

    /** MaPhieu, TenSan, TenKH, GioBatDau, GioKetThuc, TrangThai */
    public static List<Object[]> getAll() throws SQLException {
        return Connect.query("SELECT P.MaPhieu,S.TenSan,K.TenKH,P.GioBatDau,P.GioKetThuc,P.TrangThai "
            + "FROM PhieuDat P JOIN San S ON S.MaSan=P.MaSan JOIN KhachHang K ON K.MaKH=P.MaKH "
            + "ORDER BY P.GioBatDau DESC");
    }

    /** Dat san moi; nem IllegalStateException neu trung gio hoac san dang bao tri. */
    public static void insert(String maSan, String maKH, Timestamp bd, Timestamp kt) throws SQLException {
        if (!kt.after(bd)) throw new IllegalStateException("Giờ kết thúc phải sau giờ bắt đầu!");
        Object[] s = Connect.queryOne("SELECT TrangThai FROM San WHERE MaSan=?", maSan);
        if (s == null) throw new IllegalStateException("Sân không tồn tại!");
        if ("Bảo trì".equals(s[0])) throw new IllegalStateException("Sân đang bảo trì, không thể đặt!");
        Object[] c = Connect.queryOne("SELECT COUNT(*) FROM PhieuDat WHERE MaSan=? AND TrangThai<>N'Đã hủy' "
            + "AND GioBatDau<? AND GioKetThuc>?", maSan, kt, bd);
        if (((Number) c[0]).intValue() > 0)
            throw new IllegalStateException("Sân đã có người đặt trong khung giờ này!");
        Connect.update("INSERT INTO PhieuDat(MaSan,MaKH,GioBatDau,GioKetThuc) VALUES(?,?,?,?)", maSan, maKH, bd, kt);
    }

    public static String getTrangThai(int maPhieu) throws SQLException {
        Object[] r = Connect.queryOne("SELECT TrangThai FROM PhieuDat WHERE MaPhieu=?", maPhieu);
        return r == null ? null : (String) r[0];
    }

    public static void huy(int maPhieu) throws SQLException {
        if (!DANG_DAT.equals(getTrangThai(maPhieu)))
            throw new IllegalStateException("Chỉ hủy được phiếu đang ở trạng thái 'Đang đặt'!");
        Connect.update("UPDATE PhieuDat SET TrangThai=N'Đã hủy' WHERE MaPhieu=?", maPhieu);
    }

    // ---------- Dich vu ----------
    /** MaDV, TenDV, DonGia, SoLuong, ThanhTien */
    public static List<Object[]> getDichVu(int maPhieu) throws SQLException {
        return Connect.query("SELECT D.MaDV,D.TenDV,D.DonGia,C.SoLuong,D.DonGia*C.SoLuong "
            + "FROM ChiTietDichVu C JOIN DichVu D ON D.MaDV=C.MaDV WHERE C.MaPhieu=? ORDER BY D.MaDV", maPhieu);
    }

    public static void addDichVu(int maPhieu, String maDV, int sl) throws SQLException {
        int n = Connect.update("UPDATE ChiTietDichVu SET SoLuong=SoLuong+? WHERE MaPhieu=? AND MaDV=?", sl, maPhieu, maDV);
        if (n == 0)
            Connect.update("INSERT INTO ChiTietDichVu(MaPhieu,MaDV,SoLuong) VALUES(?,?,?)", maPhieu, maDV, sl);
    }

    public static void removeDichVu(int maPhieu, String maDV) throws SQLException {
        Connect.update("DELETE FROM ChiTietDichVu WHERE MaPhieu=? AND MaDV=?", maPhieu, maDV);
    }

    // ---------- Tinh tien & thanh toan ----------
    public static BigDecimal tienSan(int maPhieu) throws SQLException {
        Object[] r = Connect.queryOne("SELECT CAST(DATEDIFF(MINUTE,P.GioBatDau,P.GioKetThuc)*L.GiaThue/60.0 AS DECIMAL(18,0)) "
            + "FROM PhieuDat P JOIN San S ON S.MaSan=P.MaSan JOIN LoaiSan L ON L.MaLoai=S.MaLoai WHERE P.MaPhieu=?", maPhieu);
        return r == null ? BigDecimal.ZERO : (BigDecimal) r[0];
    }

    public static BigDecimal tienDV(int maPhieu) throws SQLException {
        Object[] r = Connect.queryOne("SELECT ISNULL(SUM(D.DonGia*C.SoLuong),0) "
            + "FROM ChiTietDichVu C JOIN DichVu D ON D.MaDV=C.MaDV WHERE C.MaPhieu=?", maPhieu);
        return new BigDecimal(r[0].toString());
    }

    /** Thanh toan: tao hoa don + doi trang thai phieu (trong 1 transaction). Tra ve tong tien. */
    public static BigDecimal thanhToan(int maPhieu, String nguoiLap) throws SQLException {
        if (!DANG_DAT.equals(getTrangThai(maPhieu)))
            throw new IllegalStateException("Phiếu này không ở trạng thái 'Đang đặt'!");
        BigDecimal san = tienSan(maPhieu), dv = tienDV(maPhieu), tong = san.add(dv);
        try (Connection c = Connect.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement p1 = c.prepareStatement(
                     "INSERT INTO HoaDon(MaPhieu,TienSan,TienDV,TongTien,NguoiLap) VALUES(?,?,?,?,?)");
                 PreparedStatement p2 = c.prepareStatement(
                     "UPDATE PhieuDat SET TrangThai=N'Đã thanh toán' WHERE MaPhieu=?")) {
                p1.setInt(1, maPhieu);
                p1.setBigDecimal(2, san);
                p1.setBigDecimal(3, dv);
                p1.setBigDecimal(4, tong);
                p1.setString(5, nguoiLap);
                p1.executeUpdate();
                p2.setInt(1, maPhieu);
                p2.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
        return tong;
    }

    // ---------- Hoa don & thong ke ----------
    /** MaHD, MaPhieu, TenSan, TenKH, NgayLap, TienSan, TienDV, TongTien. maSan = "" la tat ca san. */
    public static List<Object[]> getHoaDon(java.sql.Date tu, java.sql.Date den, String maSan) throws SQLException {
        return Connect.query("SELECT H.MaHD,H.MaPhieu,S.TenSan,K.TenKH,H.NgayLap,H.TienSan,H.TienDV,H.TongTien "
            + "FROM HoaDon H JOIN PhieuDat P ON P.MaPhieu=H.MaPhieu JOIN San S ON S.MaSan=P.MaSan "
            + "JOIN KhachHang K ON K.MaKH=P.MaKH "
            + "WHERE CAST(H.NgayLap AS DATE) BETWEEN ? AND ? AND (?='' OR S.MaSan=?) ORDER BY H.NgayLap DESC",
            tu, den, maSan, maSan);
    }

    /** Lich san hom nay: TenSan, TenKH, SDT, GioBatDau, GioKetThuc, TrangThai */
    public static List<Object[]> getHomNay() throws SQLException {
        return Connect.query("SELECT S.TenSan,K.TenKH,K.SDT,P.GioBatDau,P.GioKetThuc,P.TrangThai "
            + "FROM PhieuDat P JOIN San S ON S.MaSan=P.MaSan JOIN KhachHang K ON K.MaKH=P.MaKH "
            + "WHERE P.TrangThai<>N'Đã hủy' AND CAST(P.GioBatDau AS DATE)=CAST(? AS DATE) ORDER BY P.GioBatDau",
            new Timestamp(System.currentTimeMillis()));
    }

    /** So luot dat hom nay, doanh thu hom nay, so san trong luc nay, tong so san. */
    public static Object[] thongKeHomNay() throws SQLException {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        return Connect.queryOne("SELECT "
            + "(SELECT COUNT(*) FROM PhieuDat WHERE TrangThai<>N'Đã hủy' AND CAST(GioBatDau AS DATE)=CAST(? AS DATE)),"
            + "(SELECT ISNULL(SUM(TongTien),0) FROM HoaDon WHERE CAST(NgayLap AS DATE)=CAST(? AS DATE)),"
            + "(SELECT COUNT(*) FROM San S WHERE S.TrangThai<>N'Bảo trì' AND NOT EXISTS(SELECT 1 FROM PhieuDat P "
            + "WHERE P.MaSan=S.MaSan AND P.TrangThai<>N'Đã hủy' AND P.GioBatDau<=? AND P.GioKetThuc>?)),"
            + "(SELECT COUNT(*) FROM San)", now, now, now, now);
    }
}
