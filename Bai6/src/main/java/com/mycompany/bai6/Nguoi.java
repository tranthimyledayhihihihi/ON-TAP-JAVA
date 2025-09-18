/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai6;

/**
 *
 * @author WILLIAMMYLE
 */
public class Nguoi {
    private String hoTen326;
    private String ngaySinh326;
    private String soCMND326;

    public Nguoi(String hoTen326, String ngaySinh326, String soCMND326) {
        this.hoTen326 = hoTen326;
        this.ngaySinh326 = ngaySinh326;
        this.soCMND326 = soCMND326;
    }

    public String getSoCMND326() {
        return soCMND326;
    }

    public void hienThiThongTin326() {
        System.out.println("Ho ten: " + hoTen326 +
                           ", Ngay sinh: " + ngaySinh326 +
                           ", CMND: " + soCMND326);
    }
}
