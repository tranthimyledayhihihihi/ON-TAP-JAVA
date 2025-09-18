/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai9;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.Scanner;

public class SinhVien {
    private String hoTen326;
    private String msv326;
    private String ngaySinh326;
    private String lop326;

    public SinhVien() {
    }

    public SinhVien(String hoTen326, String msv326, String ngaySinh326, String lop326) {
        this.hoTen326 = hoTen326;
        this.msv326 = msv326;
        this.ngaySinh326 = ngaySinh326;
        this.lop326 = lop326;
    }

    public void nhap326() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        hoTen326 = sc.nextLine();
        System.out.print("Nhap MSV: ");
        msv326 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        ngaySinh326 = sc.nextLine();
        System.out.print("Nhap lop: ");
        lop326 = sc.nextLine();
    }

    public void hienThi326() {
        System.out.println("Ho ten: " + hoTen326 + ", MSV: " + msv326 +
                ", Ngay sinh: " + ngaySinh326 + ", Lop: " + lop326);
    }

    // Getter
    public String getHoTen326() { return hoTen326; }
    public String getMsv326() { return msv326; }
    public String getNgaySinh326() { return ngaySinh326; }
    public String getLop326() { return lop326; }
}

