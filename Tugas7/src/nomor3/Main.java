/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor3;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        TrikHitung t = new TrikHitung();
        
        System.out.print("Masukkan Bulan Lahir : ");
        String bulan = sc.nextLine();
        System.out.print("Masukkan Tanggal Lahir : ");
        int tanggal = sc.nextInt();
        
        int hasil = t.hitung(bulan, tanggal);
        
        System.out.println("Seseorang lahir pada bulan " + bulan + " tanggal " + tanggal + " Maka hasil akhirnya = " + hasil);
    }
}
