/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai9;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so the muon: ");
        int n326 = sc.nextInt();
        sc.nextLine();

        TheMuon[] ds326 = new TheMuon[n326];
        for (int i = 0; i < n326; i++) {
            System.out.println("\nNhap thong tin the muon thu " + (i + 1) + ":");
            ds326[i] = new TheMuon();
            ds326[i].nhap326();
        }

        System.out.println("\n--- Danh sach sinh vien muon sach ---");
        for (int i = 0; i < n326; i++) {
            ds326[i].hienThi326();
        }

        System.out.println("\n--- Danh sach sinh vien phai tra sach cuoi thang ---");
        boolean coNguoi326 = false;
        for (int i = 0; i < n326; i++) {
            if (ds326[i].canTraCuoiThang326()) {
                ds326[i].hienThi326();
                coNguoi326 = true;
            }
        }
        if (!coNguoi326) {
            System.out.println("0");
        }
    }
}
