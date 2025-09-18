/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai3;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> danhSach326 = new ArrayList<>();
    private Scanner sc326 = new Scanner(System.in);

    public void nhapTaiLieu326() {
        System.out.println("Chon loai tai lieu (1. Sach, 2. Tap chi, 3. Bao): ");
        int loai326 = Integer.parseInt(sc326.nextLine());

        System.out.print("Nhap ma tai lieu: ");
        String ma326 = sc326.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nxb326 = sc326.nextLine();
        System.out.print("Nhap so ban phat hanh: ");
        int sbph326 = Integer.parseInt(sc326.nextLine());

        if (loai326 == 1) {
            System.out.print("Nhap ten tac gia: ");
            String tg326 = sc326.nextLine();
            System.out.print("Nhap so trang: ");
            int st326 = Integer.parseInt(sc326.nextLine());
            danhSach326.add(new Sach(ma326, nxb326, sbph326, tg326, st326));
        } else if (loai326 == 2) {
            System.out.print("Nhap so phat hanh: ");
            int sph326 = Integer.parseInt(sc326.nextLine());
            System.out.print("Nhap thang phat hanh: ");
            int tph326 = Integer.parseInt(sc326.nextLine());
            danhSach326.add(new TapChi(ma326, nxb326, sbph326, sph326, tph326));
        } else if (loai326 == 3) {
            System.out.print("Nhap ngay phat hanh: ");
            String ngay326 = sc326.nextLine();
            danhSach326.add(new Bao(ma326, nxb326, sbph326, ngay326));
        }
    }

    public void timKiemTheoLoai326(String loai326) {
        for (TaiLieu tl326 : danhSach326) {
            if ((loai326.equalsIgnoreCase("sach") && tl326 instanceof Sach) ||
                (loai326.equalsIgnoreCase("tapchi") && tl326 instanceof TapChi) ||
                (loai326.equalsIgnoreCase("bao") && tl326 instanceof Bao)) {
                tl326.hienThiThongTin();
                System.out.println("-----------------");
            }
        }
    }

    public void timKiemTheoMa326(String ma326) {
        for (TaiLieu tl326 : danhSach326) {
            if (tl326.getMaTaiLieu().equalsIgnoreCase(ma326)) {
                tl326.hienThiThongTin();
                return;
            }
        }
        System.out.println("Khong tim thay tai lieu voi ma: " + ma326);
    }
}

