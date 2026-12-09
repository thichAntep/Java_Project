package Proccess;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.JComboBox;

/** Cac ham tien ich dung chung. */
public class Util {
    public static final String DATE_FMT = "dd/MM/yyyy HH:mm";

    /** Ma hoa SHA-256 (chu HOA) - khop voi HASHBYTES('SHA2_256') trong SQL Server. */
    public static String sha256(String s) {
        try {
            byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : d) sb.append(String.format("%02X", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String money(Object o) {
        if (o == null) return "0";
        return new DecimalFormat("#,##0").format(new BigDecimal(o.toString()));
    }

    public static BigDecimal parseMoney(String s) {
        return new BigDecimal(s.trim().replace(",", "").replace(".", ""));
    }

    public static Timestamp parseDateTime(String s) throws ParseException {
        SimpleDateFormat f = new SimpleDateFormat(DATE_FMT);
        f.setLenient(false);
        return new Timestamp(f.parse(s.trim()).getTime());
    }

    /** "dd/MM/yyyy" -> ngay SQL. */
    public static java.sql.Date parseDate(String s) throws ParseException {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
        f.setLenient(false);
        return new java.sql.Date(f.parse(s.trim()).getTime());
    }

    public static String fmtDate(java.util.Date d) {
        return new SimpleDateFormat("dd/MM/yyyy").format(d);
    }

    public static String fmtDateTime(Object o) {
        if (o == null) return "";
        return new SimpleDateFormat(DATE_FMT).format((java.util.Date) o);
    }

    /** Lay id cua muc dang chon trong combobox (null neu chua chon). */
    public static String selectedId(JComboBox<Item> cbo) {
        Item it = (Item) cbo.getSelectedItem();
        return it == null ? null : it.getId();
    }

    /** Chon muc co id tuong ung trong combobox. */
    public static void selectById(JComboBox<Item> cbo, String id) {
        for (int i = 0; i < cbo.getItemCount(); i++) {
            if (cbo.getItemAt(i).getId().equals(id)) {
                cbo.setSelectedIndex(i);
                return;
            }
        }
        cbo.setSelectedIndex(-1);
    }
}
