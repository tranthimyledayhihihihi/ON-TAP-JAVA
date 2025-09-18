/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai4;

/**
 *
 * @author WILLIAMMYLE
 */
public class ThiSinh {
    protected String soBaoDanh326;
    protected String hoTen326;
    protected String diaChi326;
    protected String uuTien326;

    public ThiSinh(String soBaoDanh326, String hoTen326, String diaChi326, String uuTien326) {
        this.soBaoDanh326 = soBaoDanh326;
        this.hoTen326 = hoTen326;
        this.diaChi326 = diaChi326;
        this.uuTien326 = uuTien326;
    }

    public String getSoBaoDanh326() {
        return soBaoDanh326;
    }

    public void hienThiThongTin326() {
        System.out.println("SBD: " + soBaoDanh326 +
                           ", Ho ten: " + hoTen326 +
                           ", Dia chi: " + diaChi326 +
                           ", Uu tien: " + uuTien326);
    }
}
