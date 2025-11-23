/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor5;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        Rekursif r = new Rekursif();
        
        System.out.print("Masukkan angka : ");
        int a = sc.nextInt();
        
        System.out.println("Faktorial dari " + a + " adalah " + r.faktorial(a));
    }
}
