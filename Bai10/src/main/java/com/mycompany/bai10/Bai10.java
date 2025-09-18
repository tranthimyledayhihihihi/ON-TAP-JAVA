/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai10;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so ho su dung dien: ");
        int n326 = sc.nextInt();
        sc.nextLine();

        BienLai[] ds326 = new BienLai[n326];
        for (int i = 0; i < n326; i++) {
            System.out.println("\nNhap thong tin bien lai thu " + (i + 1) + ":");
            ds326[i] = new BienLai();
            ds326[i].nhap326();
        }

        System.out.println("\n--- Danh sach bien lai ---");
        for (int i = 0; i < n326; i++) {
            ds326[i].hienThi326();
        }
    }
}
