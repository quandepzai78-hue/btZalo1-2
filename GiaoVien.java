/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo;
import java.util.Scanner;

public class GiaoVien extends Person {
    private String maGiaoVien;
    private String loaiThiDua;

    public GiaoVien() {
        super();
        this.maGiaoVien = "";
        this.loaiThiDua = "";
    }

    public GiaoVien(String hoTen, String ngaySinh, String gioiTinh, String cmnd, String maGiaoVien, String loaiThiDua) {
        super(hoTen, ngaySinh, gioiTinh, cmnd);
        this.maGiaoVien = maGiaoVien;
        this.loaiThiDua = loaiThiDua;
    }

    public String getMaGiaoVien() { return maGiaoVien; }
    public void setMaGiaoVien(String maGiaoVien) { this.maGiaoVien = maGiaoVien; }

    public String getLoaiThiDua() { return loaiThiDua; }
    public void setLoaiThiDua(String loaiThiDua) { this.loaiThiDua = loaiThiDua; }

    public void xepLoaiThiDua(Scanner sc) {
        while (true) {
            System.out.print("Nhap loai thi dua (1-A, 2-B, 3-C): ");
            String line = sc.nextLine().trim();
            int chon;
            try {
                chon = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so 1-3.");
                continue;
            }
            switch (chon) {
                case 1: loaiThiDua = "Loai A"; break;
                case 2: loaiThiDua = "Loai B"; break;
                case 3: loaiThiDua = "Loai C"; break;
                default: loaiThiDua = "Khong hop le"; break;
            }
            System.out.println("Thi dua: " + loaiThiDua);
            break;
        }
    }

    @Override
    public String toString() {
        return "hoTen=" + getHoTen() +
               ", ngaySinh=" + getNgaySinh() +
               ", gioiTinh=" + getGioiTinh() +
               ", cmnd=" + getCmnd() +
               ", maGiaoVien=" + maGiaoVien +
               ", loaiThiDua=" + loaiThiDua;
    }
}
