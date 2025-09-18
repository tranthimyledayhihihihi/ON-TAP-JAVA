/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai7;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.Scanner;

public class HSHocSinh extends Nguoi {
    private String lop326;
    private String khoaHoc326;
    private String kyHoc326;

    public void nhap326(Scanner sc) {
        super.nhap326(sc);
        System.out.print("Nhap lop: ");
        lop326 = sc.nextLine();
        System.out.print("Nhap khoa hoc: ");
        khoaHoc326 = sc.nextLine();
        System.out.print("Nhap ky hoc: ");
        kyHoc326 = sc.nextLine();
    }

    public void hienThi326() {
        super.hienThi326();
        System.out.println("Lop: " + lop326);
        System.out.println("Khoa hoc: " + khoaHoc326);
        System.out.println("Ky hoc: " + kyHoc326);
    }

    public String getLop326() {
        return lop326;
    }

    public String getNamSinh326() {
        if (ngaySinh326 != null && ngaySinh326.length() >= 4) {
            return ngaySinh326.substring(ngaySinh326.length() - 4);
        }
        return "";
    }
}

