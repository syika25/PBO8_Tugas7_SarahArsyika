/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor6;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Civitas {
    
    protected String name;
    protected String status;

    public Civitas(String name, String status) {
        this.name = name;
        this.status = status;
    }

    public void tampilkanInfo() { // Diperbaiki dari tempilkanInfo
        System.out.println("Status: " + status);
        System.out.println("Name: " + name);
    }
}

class Dosen extends Civitas {
    private String nip;
    
    public Dosen(String name, String nip) {
        super(name, "Dosen");
        this.nip = nip;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("=== DATA DOSEN ===");
        super.tampilkanInfo();
        System.out.println("NIP: " + nip);
        System.out.println("------------------------");
    }
}

class Mahasiswa extends Civitas {
    private String npm;
    private String kelas;
    
    public Mahasiswa(String name, String npm, String kelas) {
        super(name, "Mahasiswa");
        this.npm = npm;
        this.kelas = kelas;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("=== DATA MAHASISWA ===");
        super.tampilkanInfo();
        System.out.println("NPM: " + npm);
        System.out.println("Kelas: " + kelas);
        System.out.println("------------------------");
    }
}

class Staff extends Civitas {
    private String idStaff;
    
    public Staff(String name, String idStaff) {
        super(name, "Staff");
        this.idStaff = idStaff;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("=== DATA STAFF ===");
        super.tampilkanInfo();
        System.out.println("ID Staff: " + idStaff);
        System.out.println("------------------------");
    }
}
