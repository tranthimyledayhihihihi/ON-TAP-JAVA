/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai4;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> danhSach326 = new ArrayList<>();
    private Scanner sc326 = new Scanner(System.in);

    public void nhapThongTinThiSinh326() {
        System.out.print("Nhap so bao danh: ");
        String sbd326 = sc326.nextLine();
        System.out.print("Nhap ho ten: ");
        String ten326 = sc326.nextLine();
        System.out.print("Nhap dia chi: ");
        String diaChi326 = sc326.nextLine();
        System.out.print("Nhap dien uu tien: ");
        String uuTien326 = sc326.nextLine();

        System.out.print("Chon khoi thi (A/B/C): ");
        String khoi326 = sc326.nextLine().toUpperCase();

        ThiSinh ts326 = null;
        switch (khoi326) {
            case "A":
                ts326 = new ThiSinhKhoiA(sbd326, ten326, diaChi326, uuTien326);
                break;
            case "B":
                ts326 = new ThiSinhKhoiB(sbd326, ten326, diaChi326, uuTien326);
                break;
            case "C":
                ts326 = new ThiSinhKhoiC(sbd326, ten326, diaChi326, uuTien326);
                break;
            default:
                System.out.println("Khoi thi khong hop le!");
        }

        if (ts326 != null) {
            danhSach326.add(ts326);
            System.out.println("Them thi sinh thanh cong!");
        }
    }

    public void hienThiTatCaThiSinh326() {
        for (ThiSinh ts326 : danhSach326) {
            ts326.hienThiThongTin326();
            System.out.println("-----------------");
        }
    }

    public void timKiemTheoSBD326(String sbd326) {
        for (ThiSinh ts326 : danhSach326) {
            if (ts326.getSoBaoDanh326().equalsIgnoreCase(sbd326)) {
                ts326.hienThiThongTin326();
                return;
            }
        }
        System.out.println("Khong tim thay thi sinh co SBD: " + sbd326);
    }
}

