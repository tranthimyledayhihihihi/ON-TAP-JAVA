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

public class TheMuon {
    private String soPhieuMuon326;
    private String ngayMuon326;
    private String hanTra326;
    private String tenSach326;
    private SinhVien sinhVien326;

    public TheMuon() {
        sinhVien326 = new SinhVien();
    }

    public void nhap326() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so phieu muon: ");
        soPhieuMuon326 = sc.nextLine();
        System.out.print("Nhap ngay muon (dd/mm/yyyy): ");
        ngayMuon326 = sc.nextLine();
        System.out.print("Nhap han tra (dd/mm/yyyy): ");
        hanTra326 = sc.nextLine();
        System.out.print("Nhap ten sach muon: ");
        tenSach326 = sc.nextLine();

        System.out.println("Nhap thong tin sinh vien: ");
        sinhVien326.nhap326();
    }

    public void hienThi326() {
        System.out.println("So phieu muon: " + soPhieuMuon326 +
                ", Ngay muon: " + ngayMuon326 +
                ", Han tra: " + hanTra326 +
                ", Ten sach: " + tenSach326);
        sinhVien326.hienThi326();
    }

    public boolean canTraCuoiThang326() {
        return hanTra326.startsWith("30/") || hanTra326.startsWith("31/");
    }

    // Getter
    public String getTenSach326() { return tenSach326; }
    public SinhVien getSinhVien326() { return sinhVien326; }
}

