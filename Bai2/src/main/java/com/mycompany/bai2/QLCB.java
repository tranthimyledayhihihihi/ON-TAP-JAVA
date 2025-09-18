/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai2;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void nhapThongTinMoi() {
        System.out.println("Nhap loai can bo (1. Cong nhan, 2. Ky su, 3. Nhan vien): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        String ngaySinh = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        String gioiTinh = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        String diaChi = sc.nextLine();

        if (loai == 1) {
            System.out.print("Nhap bac cong nhan: ");
            int bac = Integer.parseInt(sc.nextLine());
            danhSach.add(new CongNhan(hoTen, ngaySinh, gioiTinh, diaChi, bac));
        } else if (loai == 2) {
            System.out.print("Nhap nganh dao tao: ");
            String nganh = sc.nextLine();
            danhSach.add(new KySu(hoTen, ngaySinh, gioiTinh, diaChi, nganh));
        } else if (loai == 3) {
            System.out.print("Nhap cong viec: ");
            String cv = sc.nextLine();
            danhSach.add(new NhanVien(hoTen, ngaySinh, gioiTinh, diaChi, cv));
        }
    }

    public CanBo timKiemTheoHoTen(String ten) {
        for (CanBo cb : danhSach) {
            if (cb.getHoTen().equalsIgnoreCase(ten)) {
                return cb;
            }
        }
        return null;
    }

    public void hienThiThongTinCanBo(String ten) {
        CanBo cb = timKiemTheoHoTen(ten);
        if (cb != null) {
            cb.hienThiThongTin();
        } else {
            System.out.println("Khong tim thay can bo co ten: " + ten);
        }
    }
}
