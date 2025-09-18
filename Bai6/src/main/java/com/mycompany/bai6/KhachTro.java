/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai6;

/**
 *
 * @author WILLIAMMYLE
 */
public class KhachTro {
    private Nguoi nguoi326;
    private int soNgayTro326;
    private String loaiPhong326;
    private double giaPhong326;

    public KhachTro(Nguoi nguoi326, int soNgayTro326, String loaiPhong326, double giaPhong326) {
        this.nguoi326 = nguoi326;
        this.soNgayTro326 = soNgayTro326;
        this.loaiPhong326 = loaiPhong326;
        this.giaPhong326 = giaPhong326;
    }

    public String getSoCMND326() {
        return nguoi326.getSoCMND326();
    }

    public double tinhTien326() {
        return soNgayTro326 * giaPhong326;
    }

    public void hienThiThongTin326() {
        nguoi326.hienThiThongTin326();
        System.out.println("Loai phong: " + loaiPhong326 +
                           ", So ngay tro: " + soNgayTro326 +
                           ", Gia phong: " + giaPhong326);
    }
}

