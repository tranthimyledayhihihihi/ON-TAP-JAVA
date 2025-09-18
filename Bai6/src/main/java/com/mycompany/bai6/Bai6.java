/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai6;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai6 {

    public static void main(String[] args) {
        KhachSan ks326 = new KhachSan();
        Scanner sc326 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap khach tro");
            System.out.println("2. Hien thi tat ca khach tro");
            System.out.println("3. Xoa khach tro theo CMND");
            System.out.println("4. Tinh tien tra phong theo CMND");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            int chon326 = Integer.parseInt(sc326.nextLine());

            switch (chon326) {
                case 1:
                    ks326.nhapKhachTro326();
                    break;
                case 2:
                    ks326.hienThiTatCa326();
                    break;
                case 3:
                    System.out.print("Nhap CMND can xoa: ");
                    String cmndXoa326 = sc326.nextLine();
                    ks326.xoaKhachTro326(cmndXoa326);
                    break;
                case 4:
                    System.out.print("Nhap CMND can tinh tien: ");
                    String cmndTinh326 = sc326.nextLine();
                    ks326.tinhTien326(cmndTinh326);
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
