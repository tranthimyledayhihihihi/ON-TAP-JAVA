/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai2;

import java.util.Scanner;

/**
 *
 * @author WILLIAMMYLE
 */
public class Bai2 {

   public static void main(String[] args) {
        QLCB ql326 = new QLCB();   
        Scanner sc326 = new Scanner(System.in); 

        // Nhap thong tin
        System.out.println("Nhap so luong can bo muon them: ");
        int n326 = Integer.parseInt(sc326.nextLine());

        for (int i = 0; i < n326; i++) {
            ql326.nhapThongTinMoi();
        }

        // Tim kiem
        System.out.print("Nhap ten can bo muon tim: ");
        String ten326 = sc326.nextLine();
        ql326.hienThiThongTinCanBo(ten326);

        sc326.close();
    }}
