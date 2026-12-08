import java.util.ArrayList;

// Câu 1: Xây dựng interface IThanhtien
interface IThanhtien {
    void tinhThanhTien();
}

// Câu 2: Tạo lớp cha trừu tượng Sach triển khai IThanhtien
abstract class Sach implements IThanhtien {
    protected String maSach, ngayNhap, nhaXuatBan;
    protected double donGia, thanhTien;
    protected int soLuong;

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void xuat() {
        System.out.printf("Mã: %s | NXB: %s | Giá: %,.0f | SL: %d | Thành tiền: %,.0f VNĐ\n",
                maSach, nhaXuatBan, donGia, soLuong, thanhTien);
    }
}

// Câu 2 (tiếp): Lớp con Sách giáo khoa
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("mới")) {
            thanhTien = soLuong * donGia;
        } else {
            thanhTien = soLuong * donGia * 0.5;
        }
    }
}

// Câu 2 (tiếp): Lớp con Sách tham khảo
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public void tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
    }
}

public class Tuan10 {
    public static void main(String[] args) {
        ArrayList<Sach> thuVien = new ArrayList<>();
        thuVien.add(new SachGiaoKhoa("SGK01", "01/12/2026", 20000, 10, "GD", "mới"));
        thuVien.add(new SachGiaoKhoa("SGK02", "02/12/2026", 20000, 10, "GD", "cũ"));
        thuVien.add(new SachThamKhao("STK01", "03/12/2026", 50000, 5, "NXB Trẻ", 15000));

        // Tính tổng tiền tất cả các cuốn sách trong thư viện
        double tongTien = 0;
        for (Sach s : thuVien) {
            s.tinhThanhTien();
            s.xuat();
            tongTien += s.thanhTien;
        }

        System.out.printf("Tổng tiền tất cả các cuốn sách trong thư viện: %,.0f VNĐ\n", tongTien);
    }
}