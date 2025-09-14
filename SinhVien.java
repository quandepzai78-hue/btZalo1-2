/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo;
import java.util.Scanner;

public class SinhVien extends Person {
    private String maSinhVien;
    private String renLuyen;

    public SinhVien() {
        super();
        this.maSinhVien = "";
        this.renLuyen = "";
    }

    public SinhVien(String hoTen, String ngaySinh, String gioiTinh, String cmnd, String maSinhVien, String renLuyen) {
        super(hoTen, ngaySinh, gioiTinh, cmnd);
        this.maSinhVien = maSinhVien;
        this.renLuyen = renLuyen;
    }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getRenLuyen() { return renLuyen; }
    public void setRenLuyen(String renLuyen) { this.renLuyen = renLuyen; }

    public void danhGiaRenLuyen(Scanner sc) {
        while (true) {
            System.out.print("Nhap ren luyen (1-Tot, 2-Kha, 3-TB, 4-Yeu): ");
            String line = sc.nextLine().trim();
            int chon;
            try {
                chon = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so 1-4.");
                continue;
            }
            switch (chon) {
                case 1: renLuyen = "Tot"; break;
                case 2: renLuyen = "Kha"; break;
                case 3: renLuyen = "Trung binh"; break;
                case 4: renLuyen = "Yeu"; break;
                default: renLuyen = "Khong hop le"; break;
            }
            System.out.println("Ren luyen: " + renLuyen);
            break;
        }
    }

    @Override
    public String toString() {
        return "hoTen=" + getHoTen() +
               ", ngaySinh=" + getNgaySinh() +
               ", gioiTinh=" + getGioiTinh() +
               ", cmnd=" + getCmnd() +
               ", maSinhVien=" + maSinhVien +
               ", renLuyen=" + renLuyen;
    }
}
