/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai8;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.Scanner;

public class CBGV extends Nguoi {
    private double luongCung326;
    private double thuong326;
    private double phat326;
    private double luongThucLinh326;

    public void nhap326(Scanner sc) {
        super.nhap326(sc);
        System.out.print("Nhap luong cung: ");
        luongCung326 = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap tien thuong: ");
        thuong326 = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap tien phat: ");
        phat326 = Double.parseDouble(sc.nextLine());
        tinhLuongThucLinh326();
    }

    public void tinhLuongThucLinh326() {
        luongThucLinh326 = luongCung326 + thuong326 - phat326;
    }

    public void hienThi326() {
        super.hienThi326();
        System.out.println("Luong cung: " + luongCung326);
        System.out.println("Thuong: " + thuong326);
        System.out.println("Phat: " + phat326);
        System.out.println("Luong thuc linh: " + luongThucLinh326);
    }

    public double getLuongThucLinh326() {
        return luongThucLinh326;
    }
}

