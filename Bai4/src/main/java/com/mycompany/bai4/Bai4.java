/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai4;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai4 {

    public static void main(String[] args) {
        TuyenSinh tuyenSinh326 = new TuyenSinh();
        Scanner sc326 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap thi sinh");
            System.out.println("2. Hien thi tat ca thi sinh");
            System.out.println("3. Tim kiem theo SBD");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            int chon326 = sc326.nextInt();
            sc326.nextLine(); // bo enter

            switch (chon326) {
                case 1:
                    tuyenSinh326.nhapThongTinThiSinh326();
                    break;
                case 2:
                    tuyenSinh326.hienThiTatCaThiSinh326();
                    break;
                case 3:
                    System.out.print("Nhap SBD can tim: ");
                    String sbd326 = sc326.nextLine();
                    tuyenSinh326.timKiemTheoSBD326(sbd326);
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
