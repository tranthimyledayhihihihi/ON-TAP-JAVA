/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai4;

/**
 *
 * @author WILLIAMMYLE
 */
public class ThiSinhKhoiB extends ThiSinh {
    private final String khoiThi326 = "B - Toan, Hoa, Sinh";

    public ThiSinhKhoiB(String soBaoDanh326, String hoTen326, String diaChi326, String uuTien326) {
        super(soBaoDanh326, hoTen326, diaChi326, uuTien326);
    }

    @Override
    public void hienThiThongTin326() {
        super.hienThiThongTin326();
        System.out.println("Khoi thi: " + khoiThi326);
    }
}
