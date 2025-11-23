/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor1;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Pesawat {
    String nama;
    String jenis;
    
    void tampil(){
        System.out.println("Nama Pesawat  : " + nama);
        System.out.println("Jenis Pesawat : "+ jenis);
    }
    
    void info(){
        System.out.println(nama + " sedang melakukan penerbangan...");
        System.out.println(nama + " sedang melakukan pendaratan...");
    }
}
