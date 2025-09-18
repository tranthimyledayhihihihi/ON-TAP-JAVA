/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai1;

/**
 *
 * @author WILLIAMMYLE
 */
import java.util.Scanner;

public class PhanSo {
    private int tuSo;
    private int mauSo;

    // constructor khong tham so
    public PhanSo() {
        this.tuSo = 0;
        this.mauSo = 1;
    }

    // constructor co tham so
    public PhanSo(int tuSo, int mauSo) {
        if (mauSo == 0) {
            throw new IllegalArgumentException("Mau so khong the bang 0");
        }
        this.tuSo = tuSo;
        this.mauSo = mauSo;
    }

    // nhap phan so tu ban phim
    public void nhapPS(Scanner sc) {
        System.out.print("Nhap tu so: ");
        tuSo = sc.nextInt();
        System.out.print("Nhap mau so: ");
        mauSo = sc.nextInt();
        if (mauSo == 0) {
            throw new IllegalArgumentException("Mau so khong the bang 0");
        }
    }

    // tim ucln
    public static int ucln(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // toi gian
    public PhanSo toiGian() {
        int u = ucln(tuSo, mauSo);
        return new PhanSo(tuSo / u, mauSo / u);
    }

    // cong
    public PhanSo cong(PhanSo ps) {
        int tu = this.tuSo * ps.mauSo + ps.tuSo * this.mauSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau).toiGian();
    }

    // tru
    public PhanSo tru(PhanSo ps) {
        int tu = this.tuSo * ps.mauSo - ps.tuSo * this.mauSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau).toiGian();
    }

    // nhan
    public PhanSo nhan(PhanSo ps) {
        int tu = this.tuSo * ps.tuSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau).toiGian();
    }

    // chia
    public PhanSo chia(PhanSo ps) {
        if (ps.tuSo == 0) {
            throw new ArithmeticException("Khong the chia cho 0");
        }
        int tu = this.tuSo * ps.mauSo;
        int mau = this.mauSo * ps.tuSo;
        return new PhanSo(tu, mau).toiGian();
    }

    @Override
    public String toString() {
        if (mauSo == 1) return tuSo + "";
        return tuSo + "/" + mauSo;
    }
}
