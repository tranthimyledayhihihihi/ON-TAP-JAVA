/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai5;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {
    private ArrayList<HoDan> danhSachHo326 = new ArrayList<>();

    public void nhapThongTin326() {
        Scanner sc326 = new Scanner(System.in);
        System.out.print("Nhap so ho dan: ");
        int n326 = Integer.parseInt(sc326.nextLine());

        for (int i = 0; i < n326; i++) {
            System.out.print("Nhap so nha cua ho dan thu " + (i + 1) + ": ");
            int soNha326 = Integer.parseInt(sc326.nextLine());
            HoDan ho326 = new HoDan(soNha326);

            System.out.print("Nhap so thanh vien trong ho: ");
            int soTV326 = Integer.parseInt(sc326.nextLine());

            for (int j = 0; j < soTV326; j++) {
                System.out.println("Nhap thong tin thanh vien thu " + (j + 1));
                System.out.print("Ho ten: ");
                String ten326 = sc326.nextLine();
                System.out.print("Nam sinh: ");
                int namSinh326 = Integer.parseInt(sc326.nextLine());
                System.out.print("Nghe nghiep: ");
                String nghe326 = sc326.nextLine();

                ho326.themNguoi326(new Nguoi(ten326, namSinh326, nghe326));
            }
            danhSachHo326.add(ho326);
        }
    }

    public void hienThiNguoi80Tuoi326(int namHienTai326) {
    boolean coNguoi80Tuoi326 = false;
    System.out.println("\nCac ho co nguoi 80 tuoi:");
    for (HoDan ho326 : danhSachHo326) {
        if (ho326.coNguoi80Tuoi326(namHienTai326)) {
            ho326.hienThiThongTin326();
            System.out.println("-------------------");
            coNguoi80Tuoi326 = true;
        }
    }
    if (!coNguoi80Tuoi326) {
        System.out.println("0");
    }
}

}

