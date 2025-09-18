/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai7;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<HSHocSinh> dsHocSinh326 = new ArrayList<>();

        System.out.print("Nhap so hoc sinh: ");
        int n326 = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n326; i++) {
            System.out.println("\nNhap thong tin hoc sinh thu " + (i + 1));
            HSHocSinh hs326 = new HSHocSinh();
            hs326.nhap326(sc);
            dsHocSinh326.add(hs326);
        }

        // Học sinh sinh năm 1985 và quê Thái Nguyên
        System.out.println("\n=== Hoc sinh sinh nam 1985 va que Thai Nguyen ===");
        boolean found1985 = false;
        for (HSHocSinh hs326 : dsHocSinh326) {
            if (hs326.getNamSinh326().equals("1985") &&
                hs326.getQueQuan326().equalsIgnoreCase("Thai Nguyen")) {
                hs326.hienThi326();
                System.out.println("-----------------");
                found1985 = true;
            }
        }
        if (!found1985) {
            System.out.println("0");
        }

        // Học sinh lớp 10A1
        System.out.println("\n=== Hoc sinh lop 10A1 ===");
        boolean found10A1 = false;
        for (HSHocSinh hs326 : dsHocSinh326) {
            if (hs326.getLop326().equalsIgnoreCase("10A1")) {
                hs326.hienThi326();
                System.out.println("-----------------");
                found10A1 = true;
            }
        }
        if (!found10A1) {
            System.out.println("0");
        }
    }
}
