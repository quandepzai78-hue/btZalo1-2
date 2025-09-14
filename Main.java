/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Nhap lua chon (1-Sinh vien, 2-Giao vien, so khac de thoat): ");
            String choiceLine = sc.nextLine().trim();
            int luaChon;
            try {
                luaChon = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("Ket thuc chuong trinh.");
                break;
            }

            if (luaChon == 1) {
                SinhVien sv = new SinhVien();

                System.out.print("Ho ten: ");
                sv.setHoTen(sc.nextLine());

                System.out.print("Ngay sinh: ");
                sv.setNgaySinh(sc.nextLine());

                System.out.print("Gioi tinh: ");
                sv.setGioiTinh(sc.nextLine());

                System.out.print("CMND: ");
                sv.setCmnd(sc.nextLine());

                System.out.print("Ma sinh vien: ");
                sv.setMaSinhVien(sc.nextLine());

                sv.danhGiaRenLuyen(sc);

                System.out.println("Ket qua: " + sv);

            } else if (luaChon == 2) {
                GiaoVien gv = new GiaoVien();

                System.out.print("Ho ten: ");
                gv.setHoTen(sc.nextLine());

                System.out.print("Ngay sinh: ");
                gv.setNgaySinh(sc.nextLine());

                System.out.print("Gioi tinh: ");
                gv.setGioiTinh(sc.nextLine());

                System.out.print("CMND: ");
                gv.setCmnd(sc.nextLine());

                System.out.print("Ma giao vien: ");
                gv.setMaGiaoVien(sc.nextLine());

                gv.xepLoaiThiDua(sc);

                System.out.println("Ket qua: " + gv);

            } else {
                System.out.println("Thoat.");
                break;
            }

            System.out.print("Tiep tuc? (1-Yes, 0-No): ");
            String cont = sc.nextLine().trim();
            int t;
            try {
                t = Integer.parseInt(cont);
            } catch (NumberFormatException e) {
                break;
            }
            if (t != 1) break;
        }

        sc.close();
    }
}
