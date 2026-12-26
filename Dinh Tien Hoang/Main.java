import java.util.Scanner;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Bài thực hành lập trình hướng đối tượng Java
 * Quản lý sách trong thư viện
 *
 * Biên dịch: javac -encoding UTF-8 Main.java
 * Chạy: java Main
 * Đặt SACH.TXT trong thư mục chạy chương trình.
 * Chọn 10 để đọc dữ liệu mẫu và 3 để hiển thị danh sách.
 */
// Câu 6. Chương trình chính và menu
public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static String nhap(String thongBao) {
        System.out.print(thongBao);
        String s = sc.nextLine().trim();
        while (s.isEmpty()) {
            System.out.print("Không được bỏ trống. " + thongBao);
            s = sc.nextLine().trim();
        }
        return s;
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        String chon;

        do {
            System.out.println("\n========== QUẢN LÝ SÁCH ==========");
            System.out.println(" 1. Thêm sách giáo khoa");
            System.out.println(" 2. Thêm sách tham khảo");
            System.out.println(" 3. Hiển thị danh sách");
            System.out.println(" 4. Tìm kiếm sách theo mã");
            System.out.println(" 5. Xóa sách theo mã");
            System.out.println(" 6. Cập nhật sách theo mã");
            System.out.println(" 7. Tính tổng thành tiền");
            System.out.println(" 8. Thống kê số lượng và thành tiền theo loại sách");
            System.out.println(" 9. Ghi danh sách vào SACH.TXT");
            System.out.println("10. Đọc danh sách từ SACH.TXT");
            System.out.println(" 0. Thoát");
            System.out.println("==================================");
            chon = nhap("Nhập lựa chọn: ");

            try {
                switch (chon) {
                    case "1":
                        ds.nhapVaThem(new SachGiaoKhoa());
                        break;
                    case "2":
                        ds.nhapVaThem(new SachThamKhao());
                        break;
                    case "3":
                        ds.hienThiDanhSach();
                        break;
                    case "4":
                        String maTim = nhap("Nhập mã cần tìm: ");
                        Sach s = ds.timKiemSach(maTim);
                        s.hienThiThongTin();
                        break;
                    case "5":
                        String maXoa = nhap("Nhập mã cần xóa: ");
                        ds.xoaSach(maXoa);
                        System.out.println("Xóa thành công.");
                        break;
                    case "6":
                        String maSua = nhap("Nhập mã cần sửa: ");
                        ds.capNhatSach(maSua);
                        System.out.println("Cập nhật thành công.");
                        break;
                    case "7":
                        System.out.println("Tổng thành tiền: " + ds.tongThanhTien());
                        break;
                    case "8":
                        ds.thongKe();
                        break;
                    case "9":
                        ds.ghiFile();
                        System.out.println("Ghi file thành công.");
                        break;
                    case "10":
                        ds.docFile();
                        System.out.println("Đọc file thành công.");
                        break;
                    case "0":
                        System.out.println("Kết thúc chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng kiểu số.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println("Lỗi file: " + e.getMessage());
            }
        } while (!chon.equals("0"));

        sc.close();
    }
}

// Câu 1. Phương thức tính thành tiền của sách
interface IThanhtien {
    double tinhThanhTien();
}

// Câu 2. Lớp cha chứa thông tin chung của các loại sách
abstract class Sach implements IThanhtien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private String ngayNhap;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                String ngayNhap, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.ngayNhap = ngayNhap;
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0 && donGia <= Double.MAX_VALUE) {
            this.donGia = donGia;
        } else {
            throw new IllegalArgumentException("Đơn giá phải là số dương.");
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng không được âm.");
        }
        this.soLuong = soLuong;
    }

    public abstract void nhapThongTin();

    public abstract String getLoai();

    protected void nhapChung() {
        // Khi cập nhật, mã sách đã có sẵn và được giữ nguyên.
        if (maSach == null) {
            setMaSach(Main.nhap("Nhập mã sách: "));
        }
        setTenSach(Main.nhap("Nhập tên sách: "));
        setNhaXuatBan(Main.nhap("Nhập nhà xuất bản: "));
        setNgayNhap(Main.nhap("Nhập ngày nhập (dd/mm/yyyy): "));
        setDonGia(Double.parseDouble(Main.nhap("Nhập đơn giá: ")));
        setSoLuong(Integer.parseInt(Main.nhap("Nhập số lượng: ")));
    }

    public void hienThiThongTin() {
        System.out.println("---------------------------");
        System.out.println("Loại sách: " + getLoai());
        System.out.println("Mã sách: " + maSach);
        System.out.println("Tên sách: " + tenSach);
        System.out.println("Nhà xuất bản: " + nhaXuatBan);
        System.out.println("Ngày nhập: " + ngayNhap);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Thành tiền: " + tinhThanhTien());
    }

    // Mỗi trường được ghi trên một dòng, lớp con bổ sung dòng cuối.
    public String duLieuFile() {
        return getLoai() + "\n" + maSach + "\n" + tenSach + "\n"
                + nhaXuatBan + "\n" + ngayNhap + "\n" + donGia + "\n" + soLuong;
    }
}

// Câu 3 và 4. Hai lớp kế thừa lớp Sach
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan,
                        String ngayNhap, double donGia, int soLuong,
                        String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang.equalsIgnoreCase("Mới") || tinhTrang.equals("1")) {
            this.tinhTrang = "Mới";
        } else if (tinhTrang.equalsIgnoreCase("Cũ") || tinhTrang.equals("2")) {
            this.tinhTrang = "Cũ";
        } else {
            throw new IllegalArgumentException("Tình trạng sách không hợp lệ.");
        }
    }

    @Override
    public String getLoai() {
        return "SGK";
    }

    @Override
    public void nhapThongTin() {
        nhapChung();
        setTinhTrang(Main.nhap("Nhập tình trạng (1. Mới, 2. Cũ): "));
    }

    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        if ("Cũ".equals(tinhTrang)) {
            return tien * 0.5;
        }
        return tien;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tình trạng: " + tinhTrang);
    }

    @Override
    public String duLieuFile() {
        return super.duLieuFile() + "\n" + tinhTrang;
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan,
                        String ngayNhap, double donGia, int soLuong,
                        double thue) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0 && thue <= Double.MAX_VALUE) {
            this.thue = thue;
        } else {
            throw new IllegalArgumentException("Thuế phải là số không âm.");
        }
    }

    @Override
    public String getLoai() {
        return "STK";
    }

    @Override
    public void nhapThongTin() {
        nhapChung();
        setThue(Double.parseDouble(Main.nhap("Nhập tiền thuế: ")));
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Thuế: " + thue);
    }

    @Override
    public String duLieuFile() {
        return super.duLieuFile() + "\n" + thue;
    }
}

// Câu 5. Quản lý danh sách sách
class DSSach {
    private ArrayList<Sach> ds = new ArrayList<Sach>();

    private int viTri(String ma) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    public void themSach(Sach s) {
        if (viTri(s.getMaSach()) != -1) {
            throw new IllegalArgumentException("Trùng mã sách: " + s.getMaSach());
        }
        ds.add(s);
    }

    public void nhapVaThem(Sach s) {
        s.nhapThongTin();
        themSach(s);
        System.out.println("Thêm sách thành công.");
    }

    public void hienThiDanhSach() {
        if (ds.size() == 0) {
            System.out.println("Danh sách trống.");
        }
        for (int i = 0; i < ds.size(); i++) {
            ds.get(i).hienThiThongTin();
        }
    }

    public Sach timKiemSach(String ma) {
        int i = viTri(ma);
        if (i == -1) {
            throw new IllegalArgumentException("Không tìm thấy mã sách " + ma);
        }
        return ds.get(i);
    }

    public void xoaSach(String ma) {
        Sach s = timKiemSach(ma);
        ds.remove(s);
    }

    public void capNhatSach(String ma) {
        int i = viTri(ma);
        if (i == -1) {
            throw new IllegalArgumentException("Không tìm thấy mã sách " + ma);
        }

        Sach cu = ds.get(i);
        Sach moi;
        if (cu.getLoai().equals("SGK")) {
            moi = new SachGiaoKhoa();
        } else {
            moi = new SachThamKhao();
        }

        // Chỉ thay thế sách cũ khi đã nhập đủ thông tin hợp lệ.
        moi.setMaSach(cu.getMaSach());
        moi.nhapThongTin();
        ds.set(i, moi);
    }

    public double tongThanhTien() {
        double tong = 0;
        for (int i = 0; i < ds.size(); i++) {
            tong += ds.get(i).tinhThanhTien();
        }
        return tong;
    }

    public void thongKe() {
        int dauGK = 0, cuonGK = 0;
        int dauTK = 0, cuonTK = 0;
        double tienGK = 0, tienTK = 0;

        for (int i = 0; i < ds.size(); i++) {
            Sach s = ds.get(i);
            if (s.getLoai().equals("SGK")) {
                dauGK++;
                cuonGK += s.getSoLuong();
                tienGK += s.tinhThanhTien();
            } else {
                dauTK++;
                cuonTK += s.getSoLuong();
                tienTK += s.tinhThanhTien();
            }
        }

        System.out.println("===== THỐNG KÊ =====");
        System.out.println("Số đầu sách giáo khoa: " + dauGK);
        System.out.println("Số cuốn sách giáo khoa: " + cuonGK);
        System.out.println("Tổng tiền sách giáo khoa: " + tienGK);
        System.out.println("Số đầu sách tham khảo: " + dauTK);
        System.out.println("Số cuốn sách tham khảo: " + cuonTK);
        System.out.println("Tổng tiền sách tham khảo: " + tienTK);
    }

    public void ghiFile() throws IOException {
        FileWriter fw = new FileWriter("SACH.TXT");
        BufferedWriter bw = new BufferedWriter(fw);
        try {
            for (int i = 0; i < ds.size(); i++) {
                bw.write(ds.get(i).duLieuFile());
                bw.write("\n");
            }
        } finally {
            bw.close();
        }
    }

    private String docDong(BufferedReader br) throws IOException {
        String dong = br.readLine();
        if (dong == null || dong.trim().isEmpty()) {
            throw new IOException("Thiếu dữ liệu sách.");
        }
        return dong.trim();
    }

    public void docFile() throws IOException {
        DSSach tam = new DSSach();
        FileReader fr = new FileReader("SACH.TXT");
        BufferedReader br = new BufferedReader(fr);

        try {
            String loai = br.readLine();
            while (loai != null) {
                String ma = docDong(br);
                String ten = docDong(br);
                String nxb = docDong(br);
                String ngay = docDong(br);
                double gia = Double.parseDouble(docDong(br));
                int sl = Integer.parseInt(docDong(br));
                String rieng = docDong(br);

                if (loai.equals("SGK")) {
                    SachGiaoKhoa s = new SachGiaoKhoa(
                            ma, ten, nxb, ngay, gia, sl, rieng);
                    tam.themSach(s);
                } else if (loai.equals("STK")) {
                    double thue = Double.parseDouble(rieng);
                    SachThamKhao s = new SachThamKhao(
                            ma, ten, nxb, ngay, gia, sl, thue);
                    tam.themSach(s);
                } else {
                    throw new IOException("Sai loại sách: " + loai);
                }

                loai = br.readLine();
            }
        } finally {
            br.close();
        }

        // Giữ danh sách hiện tại nếu quá trình đọc gặp lỗi.
        ds = tam.ds;
    }
}
