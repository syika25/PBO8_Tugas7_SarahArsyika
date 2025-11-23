/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor6;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Dosen dosen = new Dosen("Dr. Rina Andriani", "DSN198765");
        Mahasiswa mahasiswa = new Mahasiswa("Ahmad Fauzi", "231402001", "TI-2B");
        Staff staff = new Staff("Budi Santoso", "STF2024001");
        
        System.out.println("=== CIVITAS AKADEMIKA FAKULTAS TEKNIK ===");
        System.out.println();
        
        // Menampilkan informasi masing-masing civitas
        dosen.tampilkanInfo();
        mahasiswa.tampilkanInfo();
        staff.tampilkanInfo();
    }
}
