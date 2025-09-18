/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai3;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai3 {

    public static void main(String[] args) {
        QuanLySach ql326 = new QuanLySach();
        Scanner sc326 = new Scanner(System.in);

        System.out.print("Nhap so luong tai lieu muon them: ");
        int n326 = Integer.parseInt(sc326.nextLine());

        for (int i = 0; i < n326; i++) {
            ql326.nhapTaiLieu326();
        }

        System.out.print("Nhap loai tai lieu muon tim (sach/tapchi/bao): ");
        String loaiTim326 = sc326.nextLine();
        ql326.timKiemTheoLoai326(loaiTim326);

        System.out.print("Nhap ma tai lieu muon tim: ");
        String maTim326 = sc326.nextLine();
        ql326.timKiemTheoMa326(maTim326);

        sc326.close();
    }
}
