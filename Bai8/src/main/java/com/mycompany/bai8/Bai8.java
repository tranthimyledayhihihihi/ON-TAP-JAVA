/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai8;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<CBGV> dsCBGV326 = new ArrayList<>();

        System.out.print("Nhap so luong can bo giao vien: ");
        int n326 = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n326; i++) {
            System.out.println("\nNhap thong tin CBGV thu " + (i + 1));
            CBGV cbgv326 = new CBGV();
            cbgv326.nhap326(sc);
            dsCBGV326.add(cbgv326);
        }

        System.out.println("\n=== Danh sach can bo co luong thuc linh >= 8,000,000 ===");
        boolean found326 = false;
        for (CBGV cbgv326 : dsCBGV326) {
            if (cbgv326.getLuongThucLinh326() >= 8000000) {
                cbgv326.hienThi326();
                System.out.println("-----------------");
                found326 = true;
            }
        }

        if (!found326) {
            System.out.println("0");
        }
    }
}
