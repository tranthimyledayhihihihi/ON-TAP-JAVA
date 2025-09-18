/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai6;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class KhachSan {
    private ArrayList<KhachTro> danhSach326 = new ArrayList<>();
    private Scanner sc326 = new Scanner(System.in);

    public void nhapKhachTro326() {
        System.out.print("Nhap ho ten: ");
        String ten326 = sc326.nextLine();
        System.out.print("Nhap ngay sinh: ");
        String ngaySinh326 = sc326.nextLine();
        System.out.print("Nhap so CMND: ");
        String cmnd326 = sc326.nextLine();

        System.out.print("Nhap loai phong: ");
        String loaiPhong326 = sc326.nextLine();
        System.out.print("Nhap gia phong: ");
        double giaPhong326 = Double.parseDouble(sc326.nextLine());
        System.out.print("Nhap so ngay tro: ");
        int soNgay326 = Integer.parseInt(sc326.nextLine());

        Nguoi nguoi326 = new Nguoi(ten326, ngaySinh326, cmnd326);
        KhachTro khach326 = new KhachTro(nguoi326, soNgay326, loaiPhong326, giaPhong326);

        danhSach326.add(khach326);
    }

    public void hienThiTatCa326() {
        if (danhSach326.isEmpty()) {
            System.out.println("Khong co khach tro nao.");
            return;
        }
        for (KhachTro k326 : danhSach326) {
            k326.hienThiThongTin326();
            System.out.println("-------------------");
        }
    }

    public void xoaKhachTro326(String cmnd326) {
        Iterator<KhachTro> it326 = danhSach326.iterator();
        while (it326.hasNext()) {
            KhachTro k326 = it326.next();
            if (k326.getSoCMND326().equals(cmnd326)) {
                it326.remove();
                System.out.println("Da xoa khach co CMND: " + cmnd326);
                return;
            }
        }
        System.out.println("Khong tim thay khach co CMND: " + cmnd326);
    }

    public void tinhTien326(String cmnd326) {
        for (KhachTro k326 : danhSach326) {
            if (k326.getSoCMND326().equals(cmnd326)) {
                System.out.println("Tien khach can tra: " + k326.tinhTien326());
                return;
            }
        }
        System.out.println("Khong tim thay khach co CMND: " + cmnd326);
    }
}

