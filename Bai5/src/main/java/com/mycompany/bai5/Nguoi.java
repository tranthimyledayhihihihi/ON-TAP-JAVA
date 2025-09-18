/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai5;

/**
 *
 * @author WILLIAMMYLE
 */
public class Nguoi {
    private String hoTen326;
    private int namSinh326;
    private String ngheNghiep326;

    public Nguoi(String hoTen326, int namSinh326, String ngheNghiep326) {
        this.hoTen326 = hoTen326;
        this.namSinh326 = namSinh326;
        this.ngheNghiep326 = ngheNghiep326;
    }

    public int getTuoi326(int namHienTai326) {
        return namHienTai326 - namSinh326;
    }

    public void hienThiThongTin326() {
        System.out.println("Ho ten: " + hoTen326 +
                           ", Nam sinh: " + namSinh326 +
                           ", Nghe nghiep: " + ngheNghiep326);
    }
}

