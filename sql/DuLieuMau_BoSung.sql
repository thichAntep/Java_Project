-- =====================================================
--  DU LIEU MAU BO SUNG (an toan chay nhieu lan, khong xoa du lieu cu)
--  Chay tren DB da co bang (QuanLySanBong.sql / QuanLySanBong_Azure.sql)
-- =====================================================
SET NOCOUNT ON;

-- ---------- Loai san ----------
IF NOT EXISTS (SELECT 1 FROM LoaiSan WHERE MaLoai='L5')  INSERT INTO LoaiSan VALUES ('L5',  N'Sân 5 người',  200000);
IF NOT EXISTS (SELECT 1 FROM LoaiSan WHERE MaLoai='L7')  INSERT INTO LoaiSan VALUES ('L7',  N'Sân 7 người',  350000);
IF NOT EXISTS (SELECT 1 FROM LoaiSan WHERE MaLoai='L11') INSERT INTO LoaiSan VALUES ('L11', N'Sân 11 người', 800000);

-- ---------- San ----------
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S01') INSERT INTO San VALUES ('S01', N'Sân A1', 'L5',  N'Trống');
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S02') INSERT INTO San VALUES ('S02', N'Sân A2', 'L5',  N'Trống');
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S03') INSERT INTO San VALUES ('S03', N'Sân B1', 'L7',  N'Trống');
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S04') INSERT INTO San VALUES ('S04', N'Sân C1', 'L11', N'Bảo trì');
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S05') INSERT INTO San VALUES ('S05', N'Sân A3', 'L5',  N'Trống');
IF NOT EXISTS (SELECT 1 FROM San WHERE MaSan='S06') INSERT INTO San VALUES ('S06', N'Sân B2', 'L7',  N'Trống');

-- ---------- Nhan vien ----------
IF NOT EXISTS (SELECT 1 FROM NhanVien WHERE MaNV='NV01') INSERT INTO NhanVien VALUES ('NV01', N'Nguyễn Văn An',  N'Nam', '0901000001', N'Quản lý',  12000000);
IF NOT EXISTS (SELECT 1 FROM NhanVien WHERE MaNV='NV02') INSERT INTO NhanVien VALUES ('NV02', N'Trần Thị Bình',  N'Nữ',  '0901000002', N'Thu ngân',  7000000);
IF NOT EXISTS (SELECT 1 FROM NhanVien WHERE MaNV='NV03') INSERT INTO NhanVien VALUES ('NV03', N'Lê Văn Cường',   N'Nam', '0901000003', N'Bảo vệ',    6000000);
IF NOT EXISTS (SELECT 1 FROM NhanVien WHERE MaNV='NV04') INSERT INTO NhanVien VALUES ('NV04', N'Đỗ Thị Dung',    N'Nữ',  '0901000004', N'Thu ngân',  7000000);
IF NOT EXISTS (SELECT 1 FROM NhanVien WHERE MaNV='NV05') INSERT INTO NhanVien VALUES ('NV05', N'Bùi Văn Em',     N'Nam', '0901000005', N'Phục vụ',   5500000);

-- ---------- Tai khoan (mat khau luu dang van ban thuong) ----------
-- admin / admin123  |  thungan / thungan123
IF NOT EXISTS (SELECT 1 FROM TaiKhoan WHERE TenDangNhap='admin')
    INSERT INTO TaiKhoan VALUES ('admin', 'admin123', N'Quản trị viên', N'QuanLy');
IF NOT EXISTS (SELECT 1 FROM TaiKhoan WHERE TenDangNhap='thungan')
    INSERT INTO TaiKhoan VALUES ('thungan', 'thungan123', N'Trần Thị Bình', N'NhanVien');

-- ---------- Khach hang ----------
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH01') INSERT INTO KhachHang VALUES ('KH01', N'Phạm Minh Đức',   '0912000001', N'Hà Nội');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH02') INSERT INTO KhachHang VALUES ('KH02', N'Hoàng Thu Hà',    '0912000002', N'Hải Phòng');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH03') INSERT INTO KhachHang VALUES ('KH03', N'Vũ Quang Huy',    '0912000003', N'Đà Nẵng');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH04') INSERT INTO KhachHang VALUES ('KH04', N'Nguyễn Thành Long','0912000004', N'Hà Nội');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH05') INSERT INTO KhachHang VALUES ('KH05', N'Trần Quốc Khánh', '0912000005', N'Bắc Ninh');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH06') INSERT INTO KhachHang VALUES ('KH06', N'Lý Hải Nam',       '0912000006', N'Hưng Yên');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH07') INSERT INTO KhachHang VALUES ('KH07', N'Đặng Minh Tuấn',  '0912000007', N'Hà Nội');
IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH='KH08') INSERT INTO KhachHang VALUES ('KH08', N'Ngô Thị Lan',     '0912000008', N'Hải Dương');

-- ---------- Dich vu ----------
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV01') INSERT INTO DichVu VALUES ('DV01', N'Nước suối',     N'Chai', 10000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV02') INSERT INTO DichVu VALUES ('DV02', N'Nước tăng lực', N'Lon',  20000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV03') INSERT INTO DichVu VALUES ('DV03', N'Thuê giày',     N'Đôi',  30000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV04') INSERT INTO DichVu VALUES ('DV04', N'Thuê áo bib',   N'Bộ',   50000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV05') INSERT INTO DichVu VALUES ('DV05', N'Trọng tài',     N'Trận', 150000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV06') INSERT INTO DichVu VALUES ('DV06', N'Khăn lạnh',     N'Cái',  5000);
IF NOT EXISTS (SELECT 1 FROM DichVu WHERE MaDV='DV07') INSERT INTO DichVu VALUES ('DV07', N'Bóng thuê',     N'Quả',  20000);

-- ---------- Phieu dat (gio Viet Nam; chi them neu chua co phieu cung san + gio bat dau) ----------
DECLARE @h DATE = CAST(SYSDATETIMEOFFSET() AT TIME ZONE 'SE Asia Standard Time' AS DATE);

DECLARE @p TABLE (MaSan VARCHAR(10), MaKH VARCHAR(10), Ngay INT, GioBD TIME, GioKT TIME, TrangThai NVARCHAR(20));
INSERT INTO @p VALUES
 -- Hom nay: dang dat (chua thanh toan) + da thanh toan buoi sang
 ('S01','KH01', 0, '17:00','18:30', N'Đang đặt'),
 ('S02','KH02', 0, '18:00','19:30', N'Đang đặt'),
 ('S03','KH03', 0, '19:00','21:00', N'Đang đặt'),
 ('S05','KH06', 0, '20:00','21:00', N'Đang đặt'),
 ('S01','KH04', 0, '06:00','07:30', N'Đã thanh toán'),
 ('S02','KH05', 0, '08:00','09:00', N'Đã thanh toán'),
 -- Ngay mai
 ('S01','KH07', 1, '18:00','19:30', N'Đang đặt'),
 ('S06','KH08', 1, '19:30','21:00', N'Đang đặt'),
 -- Cac ngay truoc: da thanh toan / da huy
 ('S01','KH01',-1, '17:00','18:30', N'Đã thanh toán'),
 ('S03','KH02',-1, '19:00','20:30', N'Đã thanh toán'),
 ('S02','KH03',-2, '18:00','19:00', N'Đã thanh toán'),
 ('S06','KH04',-2, '20:00','22:00', N'Đã thanh toán'),
 ('S05','KH05',-3, '17:30','19:00', N'Đã thanh toán'),
 ('S01','KH06',-3, '19:00','20:00', N'Đã hủy'),
 ('S03','KH07',-5, '18:00','20:00', N'Đã thanh toán'),
 ('S02','KH08',-6, '19:00','20:30', N'Đã thanh toán');

INSERT INTO PhieuDat (MaSan, MaKH, GioBatDau, GioKetThuc, TrangThai)
SELECT x.MaSan, x.MaKH,
       DATEADD(DAY, x.Ngay, CAST(@h AS DATETIME)) + CAST(x.GioBD AS DATETIME),
       DATEADD(DAY, x.Ngay, CAST(@h AS DATETIME)) + CAST(x.GioKT AS DATETIME),
       x.TrangThai
FROM @p x
WHERE NOT EXISTS (SELECT 1 FROM PhieuDat P WHERE P.MaSan = x.MaSan
                  AND P.GioBatDau = DATEADD(DAY, x.Ngay, CAST(@h AS DATETIME)) + CAST(x.GioBD AS DATETIME));

-- ---------- Dich vu su dung (moi phieu mot vai dich vu, chi them neu phieu chua co dich vu nao) ----------
INSERT INTO ChiTietDichVu (MaPhieu, MaDV, SoLuong)
SELECT P.MaPhieu, v.MaDV, v.SoLuong
FROM PhieuDat P
CROSS APPLY (VALUES
    ('DV01', 2 + (P.MaPhieu % 4)),
    ('DV03', 1 + (P.MaPhieu % 3)),
    ('DV06', 2)
) v(MaDV, SoLuong)
WHERE P.TrangThai IN (N'Đang đặt', N'Đã thanh toán')
  AND NOT EXISTS (SELECT 1 FROM ChiTietDichVu C WHERE C.MaPhieu = P.MaPhieu);

-- ---------- Hoa don cho cac phieu da thanh toan ----------
INSERT INTO HoaDon (MaPhieu, NgayLap, TienSan, TienDV, TongTien, NguoiLap)
SELECT P.MaPhieu, P.GioKetThuc,
       ts.TienSan, ISNULL(dv.TienDV, 0), ts.TienSan + ISNULL(dv.TienDV, 0),
       CASE WHEN P.MaPhieu % 2 = 0 THEN 'admin' ELSE 'thungan' END
FROM PhieuDat P
JOIN San S      ON S.MaSan  = P.MaSan
JOIN LoaiSan L  ON L.MaLoai = S.MaLoai
CROSS APPLY (SELECT CAST(ROUND(DATEDIFF(MINUTE, P.GioBatDau, P.GioKetThuc) / 60.0 * L.GiaThue, 0) AS DECIMAL(18,0)) AS TienSan) ts
OUTER APPLY (SELECT SUM(CAST(D.DonGia * C.SoLuong AS DECIMAL(18,0))) AS TienDV
             FROM ChiTietDichVu C JOIN DichVu D ON D.MaDV = C.MaDV WHERE C.MaPhieu = P.MaPhieu) dv
WHERE P.TrangThai = N'Đã thanh toán'
  AND NOT EXISTS (SELECT 1 FROM HoaDon H WHERE H.MaPhieu = P.MaPhieu);

PRINT N'Hoan tat them du lieu mau.';
