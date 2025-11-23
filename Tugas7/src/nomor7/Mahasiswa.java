/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor7;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Mahasiswa {
    private String nama;
    private String npm;
    private String kelas;
    
    public Mahasiswa(String nama, String npm, String kelas){
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }
    
    public void tampil(){
        System.out.println("===Data Mahasiswa===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}
