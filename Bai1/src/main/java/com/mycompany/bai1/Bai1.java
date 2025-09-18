/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai1;
import java.util.Scanner;
/**
 *
 * @author WILLIAMMYLE
 */
public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao phan so thu nhat:");
        PhanSo sp1_326 = new PhanSo();
        sp1_326.nhapPS(sc);

        System.out.println("Nhap vao phan so thu hai:");
        PhanSo sp2_326 = new PhanSo();
        sp2_326.nhapPS(sc);

        // tinh tong
        PhanSo spTong_326 = sp1_326.cong(sp2_326);

        System.out.println("Phan so 1: " + sp1_326);
        System.out.println("Phan so 2: " + sp2_326);
        System.out.println("Tong: " + spTong_326);
        System.out.println("Hieu: " + sp1_326.tru(sp2_326));
        System.out.println("Tich: " + sp1_326.nhan(sp2_326));
        System.out.println("Thuong: " + sp1_326.chia(sp2_326));

        sc.close();
    }
}

