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

public class BienLai {
    private KhachHang khachHang326;
    private int chiSoCu326;
    private int chiSoMoi326;
    private int soTien326;

    public BienLai() {
        khachHang326 = new KhachHang();
    }

    public void nhap326() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap thong tin khach hang: ");
        khachHang326.nhap326();

        System.out.print("Nhap chi so cu: ");
        chiSoCu326 = sc.nextInt();
        System.out.print("Nhap chi so moi: ");
        chiSoMoi326 = sc.nextInt();

        tinhTien326();
    }

    public void hienThi326() {
        khachHang326.hienThi326();
        System.out.println("Chi so cu: " + chiSoCu326 + ", Chi so moi: " + chiSoMoi326 + ", So tien: " + soTien326);
    }

    private void tinhTien326() {
        soTien326 = (chiSoMoi326 - chiSoCu326) * 750;
    }

    // Getter
    public int getSoTien326() { return soTien326; }
}

