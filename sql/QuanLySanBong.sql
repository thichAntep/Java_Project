-- =====================================================
--  CSDL QUAN LY SAN BONG DA (SQL Server)
--  Chay file nay trong SSMS truoc khi chay ung dung
-- =====================================================
IF DB_ID('QuanLySanBong') IS NULL
    CREATE DATABASE QuanLySanBong;
GO
USE QuanLySanBong;
GO

-- ---------- Xoa bang cu (neu co) theo thu tu khoa ngoai ----------
IF OBJECT_ID('HoaDon')        IS NOT NULL DROP TABLE HoaDon;
IF OBJECT_ID('ChiTietDichVu') IS NOT NULL DROP TABLE ChiTietDichVu;
IF OBJECT_ID('PhieuDat')      IS NOT NULL DROP TABLE PhieuDat;
IF OBJECT_ID('DichVu')        IS NOT NULL DROP TABLE DichVu;
IF OBJECT_ID('San')           IS NOT NULL DROP TABLE San;
IF OBJECT_ID('LoaiSan')       IS NOT NULL DROP TABLE LoaiSan;
IF OBJECT_ID('KhachHang')     IS NOT NULL DROP TABLE KhachHang;
IF OBJECT_ID('TaiKhoan')      IS NOT NULL DROP TABLE TaiKhoan;
IF OBJECT_ID('NhanVien')      IS NOT NULL DROP TABLE NhanVien;
GO

-- ---------- Nhan vien ----------
CREATE TABLE NhanVien (
    MaNV     VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenNV    NVARCHAR(100) NOT NULL,
    GioiTinh NVARCHAR(5)   NULL,
    SDT      VARCHAR(15)   NULL,
    ChucVu   NVARCHAR(50)  NULL,
    Luong    DECIMAL(18,0) NOT NULL DEFAULT 0
);

-- ---------- Tai khoan dang nhap (mat khau luu SHA-256) ----------
CREATE TABLE TaiKhoan (
    TenDangNhap VARCHAR(50)   NOT NULL PRIMARY KEY,
    MatKhau     VARCHAR(64)   NOT NULL,
    HoTen       NVARCHAR(100) NULL,
    VaiTro      NVARCHAR(20)  NOT NULL DEFAULT N'NhanVien'  -- QuanLy | NhanVien
);

-- ---------- Khach hang ----------
CREATE TABLE KhachHang (
    MaKH   VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenKH  NVARCHAR(100) NOT NULL,
    SDT    VARCHAR(15)   NULL,
    DiaChi NVARCHAR(200) NULL
);

-- ---------- Loai san (san 5, 7, 11 nguoi) ----------
CREATE TABLE LoaiSan (
    MaLoai  VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenLoai NVARCHAR(50)  NOT NULL,
    GiaThue DECIMAL(18,0) NOT NULL DEFAULT 0              -- gia / gio
);

-- ---------- San bong ----------
CREATE TABLE San (
    MaSan     VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenSan    NVARCHAR(100) NOT NULL,
    MaLoai    VARCHAR(10)   NOT NULL REFERENCES LoaiSan(MaLoai),
    TrangThai NVARCHAR(20)  NOT NULL DEFAULT N'Trống'     -- Trống | Đang sử dụng | Bảo trì
);

-- ---------- Dich vu (nuoc, thue giay, ...) ----------
CREATE TABLE DichVu (
    MaDV   VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenDV  NVARCHAR(100) NOT NULL,
    DonVi  NVARCHAR(20)  NULL,
    DonGia DECIMAL(18,0) NOT NULL DEFAULT 0
);

-- ---------- Phieu dat san ----------
CREATE TABLE PhieuDat (
    MaPhieu    INT IDENTITY(1,1) PRIMARY KEY,
    MaSan      VARCHAR(10) NOT NULL REFERENCES San(MaSan),
    MaKH       VARCHAR(10) NOT NULL REFERENCES KhachHang(MaKH),
    GioBatDau  DATETIME    NOT NULL,
    GioKetThuc DATETIME    NOT NULL,
    TrangThai  NVARCHAR(20) NOT NULL DEFAULT N'Đang đặt', -- Đang đặt | Đã thanh toán | Đã hủy
    CHECK (GioKetThuc > GioBatDau)
);

-- ---------- Dich vu su dung trong phieu ----------
CREATE TABLE ChiTietDichVu (
    MaPhieu INT         NOT NULL REFERENCES PhieuDat(MaPhieu) ON DELETE CASCADE,
    MaDV    VARCHAR(10) NOT NULL REFERENCES DichVu(MaDV),
    SoLuong INT         NOT NULL CHECK (SoLuong > 0),
    PRIMARY KEY (MaPhieu, MaDV)
);

-- ---------- Hoa don thanh toan ----------
CREATE TABLE HoaDon (
    MaHD     INT IDENTITY(1,1) PRIMARY KEY,
    MaPhieu  INT           NOT NULL UNIQUE REFERENCES PhieuDat(MaPhieu),
    NgayLap  DATETIME      NOT NULL DEFAULT GETDATE(),
    TienSan  DECIMAL(18,0) NOT NULL,
    TienDV   DECIMAL(18,0) NOT NULL,
    TongTien DECIMAL(18,0) NOT NULL,
    NguoiLap VARCHAR(50)   NULL
);
GO

-- ================= DU LIEU MAU =================
-- Tai khoan quan ly: admin / admin123
INSERT INTO TaiKhoan VALUES ('admin', CONVERT(VARCHAR(64), HASHBYTES('SHA2_256','admin123'), 2), N'Quản trị viên', N'QuanLy');

INSERT INTO NhanVien VALUES ('NV01', N'Nguyễn Văn An',  N'Nam', '0901000001', N'Quản lý',  12000000);
INSERT INTO NhanVien VALUES ('NV02', N'Trần Thị Bình',  N'Nữ',  '0901000002', N'Thu ngân',  7000000);
INSERT INTO NhanVien VALUES ('NV03', N'Lê Văn Cường',   N'Nam', '0901000003', N'Bảo vệ',    6000000);

INSERT INTO KhachHang VALUES ('KH01', N'Phạm Minh Đức',  '0912000001', N'Hà Nội');
INSERT INTO KhachHang VALUES ('KH02', N'Hoàng Thu Hà',   '0912000002', N'Hải Phòng');
INSERT INTO KhachHang VALUES ('KH03', N'Vũ Quang Huy',   '0912000003', N'Đà Nẵng');

INSERT INTO LoaiSan VALUES ('L5',  N'Sân 5 người',  200000);
INSERT INTO LoaiSan VALUES ('L7',  N'Sân 7 người',  350000);
INSERT INTO LoaiSan VALUES ('L11', N'Sân 11 người', 800000);

INSERT INTO San VALUES ('S01', N'Sân A1', 'L5',  N'Trống');
INSERT INTO San VALUES ('S02', N'Sân A2', 'L5',  N'Trống');
INSERT INTO San VALUES ('S03', N'Sân B1', 'L7',  N'Trống');
INSERT INTO San VALUES ('S04', N'Sân C1', 'L11', N'Bảo trì');

INSERT INTO DichVu VALUES ('DV01', N'Nước suối',      N'Chai', 10000);
INSERT INTO DichVu VALUES ('DV02', N'Nước tăng lực',  N'Lon',  20000);
INSERT INTO DichVu VALUES ('DV03', N'Thuê giày',      N'Đôi',  30000);
INSERT INTO DichVu VALUES ('DV04', N'Thuê áo bib',    N'Bộ',   50000);
INSERT INTO DichVu VALUES ('DV05', N'Trọng tài',      N'Trận', 150000);
GO
