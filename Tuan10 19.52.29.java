import java.util.ArrayList;

public class Tuan10 {

    // Câu 1: Xây dựng interface IThanhtien chứa phương thức tinhThanhTien()
    interface IThanhtien {
        double tinhThanhTien();
    }

    // Câu 2: Tạo lớp cha trừu tượng Sach hiện thực IThanhtien
    abstract static class Sach implements IThanhtien {
        protected String maSach, ngayNhap, nhaXuatBan;
        protected double donGia;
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
                    maSach, nhaXuatBan, donGia, soLuong, tinhThanhTien());
        }
    }

    // Câu 2 (tiếp): Lớp con Sách giáo khoa kế thừa lớp cha Sach
    static class SachGiaoKhoa extends Sach {
        private String tinhTrang;

        public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.tinhTrang = tinhTrang;
        }

        @Override
        public double tinhThanhTien() {
            if (tinhTrang.equalsIgnoreCase("mới")) {
                return soLuong * donGia;
            } else {
                return soLuong * donGia * 0.5;
            }
        }
    }

    // Câu 2 (tiếp): Lớp con Sách tham khảo kế thừa lớp cha Sach
    static class SachThamKhao extends Sach {
        private double thue;

        public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.thue = thue;
        }

        @Override
        public double tinhThanhTien() {
            return soLuong * donGia + thue;
        }
    }

    public static void main(String[] args) {
        // Tạo danh sách các cuốn sách có trong thư viện
        ArrayList<Sach> thuVien = new ArrayList<>();
        thuVien.add(new SachGiaoKhoa("SGK01", "01/12/2026", 20000, 10, "GD", "mới"));
        thuVien.add(new SachGiaoKhoa("SGK02", "02/12/2026", 20000, 10, "GD", "cũ"));
        thuVien.add(new SachThamKhao("STK01", "03/12/2026", 50000, 5, "NXB Trẻ", 15000));

        // Yêu cầu thêm: Tính tổng tiền của tất cả các cuốn sách có trong thư viện
        double tongTien = 0;
        for (Sach s : thuVien) {
            s.xuat();
            tongTien += s.tinhThanhTien();
        }

        System.out.printf("Tổng tiền tất cả các cuốn sách trong thư viện: %,.0f VNĐ\n", tongTien);
    }
}