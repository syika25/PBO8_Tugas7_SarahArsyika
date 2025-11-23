/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor2;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        PersegiPanjang pp = new PersegiPanjang();
        
        System.out.print("Masukkan Panjang : ");
        int p =sc.nextInt();
        System.out.print("Masukkan Lebar   : ");
        int l = sc.nextInt();
        
        System.out.println("Keliling Persegi Panjang adalah " + pp.keliling(p, l));
    }
}
