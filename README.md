# Quản lý sân bóng đá (Java Swing + SQL Server + JDBC)

Cấu trúc theo bài mẫu `Mau_1.pdf`: 3 package `Database` (Connect), `Proccess` (xử lý dữ liệu), `Interface` (form JFrame).

## Chức năng
- Đăng nhập / Đăng ký (mật khẩu lưu SHA-256). Tài khoản mẫu: `admin` / `123456` (vai trò QuanLy).
- Quản lý sân (thêm / sửa / xóa / xem), loại sân & giá thuê, khách hàng, nhân viên, dịch vụ.
- Đặt sân (chặn trùng giờ, chặn sân bảo trì), hủy phiếu.
- Thêm dịch vụ vào phiếu, thanh toán (tạo hóa đơn), xem danh sách hóa đơn + doanh thu.
- Nhân viên thường không mở được "Nhân viên" và "Loại sân / Giá".

## Cài đặt
1. Chạy `sql/QuanLySanBong.sql` trong SQL Server Management Studio (bật TCP/IP, port 1433).
2. Sửa `db.properties` (server, user, password).
3. Bỏ file `mssql-jdbc-*.jar` vào thư mục `lib/`.
4. Chạy `run.bat`, hoặc mở bằng NetBeans (xem bên dưới).

## Mở bằng NetBeans (thiết kế kéo thả)
Mỗi form/panel có cặp file `.java` + `.form` trong `src/Interface`, mở được ở tab **Design**.
1. File > New Project > **Java with Ant > Java Project with Existing Sources** > Next.
2. Đặt tên dự án, chọn thư mục này; ở bước Existing Sources, **Add Folder** chọn thư mục `src`.
3. Chuột phải dự án > Properties > Libraries > Add JAR/Folder > chọn `lib/mssql-jdbc-*.jar`.
4. Properties > Run > Main Class: `Interface.frmDangNhap`. Properties > Sources > Encoding: **UTF-8**.
5. Chuột phải dự án > Run Directory (Working Directory) = thư mục dự án để đọc được `db.properties`.
6. Màn hình chính `frmMain` có menu bên trái; mỗi chức năng là một panel `pnlXxx` (pnlKhachHang, pnlDichVu...) mở ở tab Design, kéo thả như bài mẫu.

## Ghi chú
Thời gian đặt sân nhập dạng `dd/MM/yyyy HH:mm`, ví dụ `25/12/2026 18:00`.
## Note cách tạo kéo của người tạo
 git init  
 git add README.md  
 git commit -m "first commit"  
 git branch -M main  (main là tên nhánh chính đặt tên nhánh phụ khi cần push lên)  
 git remote add origin https://github.com/thichAntep/Java_Project.git (Thay link cho các repo tương ứng)  
 git push -u origin main  ( main là nhánh (mối người 1 nhánh khác nhau tự đặt tên))
 ## Lệnh kéo code về
 git clone link_repo  
 # Lệnh đẩy code lên của collab
 git remote link_repo
 git branch ten_nhanh  
 git init  
 git add .  
 git commit -m "Nói gì đi"  
 git push  
 
 
