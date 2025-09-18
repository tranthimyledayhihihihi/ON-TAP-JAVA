/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai10;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.Scanner;

public class KhachHang {
    private String hoTen326;
    private String soNha326;
    private String maCongTo326;

    public KhachHang() {}

    public KhachHang(String hoTen326, String soNha326, String maCongTo326) {
        this.hoTen326 = hoTen326;
        this.soNha326 = soNha326;
        this.maCongTo326 = maCongTo326;
    }

    public void nhap326() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten chu ho: ");
        hoTen326 = sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha326 = sc.nextLine();
        System.out.print("Nhap ma cong to: ");
        maCongTo326 = sc.nextLine();
    }

    public void hienThi326() {
        System.out.println("Chu ho: " + hoTen326 + ", So nha: " + soNha326 + ", Ma cong to: " + maCongTo326);
    }

    // Getter
    public String getHoTen326() { return hoTen326; }
    public String getSoNha326() { return soNha326; }
    public String getMaCongTo326() { return maCongTo326; }
}

