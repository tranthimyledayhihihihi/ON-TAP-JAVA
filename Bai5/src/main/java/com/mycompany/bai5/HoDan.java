/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai5;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.ArrayList;

public class HoDan {
    private int soNha326;
    private ArrayList<Nguoi> thanhVien326;

    public HoDan(int soNha326) {
        this.soNha326 = soNha326;
        this.thanhVien326 = new ArrayList<>();
    }

    public void themNguoi326(Nguoi nguoi326) {
        thanhVien326.add(nguoi326);
    }

    public void hienThiThongTin326() {
        System.out.println("So nha: " + soNha326);
        for (Nguoi n326 : thanhVien326) {
            n326.hienThiThongTin326();
        }
    }

    public boolean coNguoi80Tuoi326(int namHienTai326) {
        for (Nguoi n326 : thanhVien326) {
            if (n326.getTuoi326(namHienTai326) == 80) {
                return true;
            }
        }
        return false;
    }
}

