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

public class Nguoi {
    protected String hoTen326;
    protected String ngaySinh326;
    protected String queQuan326;

    public void nhap326(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen326 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        ngaySinh326 = sc.nextLine();
        System.out.print("Nhap que quan: ");
        queQuan326 = sc.nextLine();
    }

    public void hienThi326() {
        System.out.println("Ho ten: " + hoTen326);
        System.out.println("Ngay sinh: " + ngaySinh326);
        System.out.println("Que quan: " + queQuan326);
    }

    public String getNgaySinh326() {
        return ngaySinh326;
    }

    public String getQueQuan326() {
        return queQuan326;
    }
}

