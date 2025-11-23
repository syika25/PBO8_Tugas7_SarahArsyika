/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor3;

/**
 *
 * @author SARAH ARSYIKA
 */
public class TrikHitung {
    
    int hitung(String bulan, int tanggal){
        int angkaBul = 0;
        
        switch(bulan){
            case "Januari":
                angkaBul = 1;
                break;
            case "Februari":
                angkaBul = 2;
                break;
            case "Maret":
                angkaBul = 3;
                break;
            case "April":
                angkaBul = 4;
                break;
            case "Mei":
                angkaBul = 5;
                break;
            case "Juni":
                angkaBul = 6;
                break;
            case "Juli":
                angkaBul = 7;
                break;
            case "Agustus":
                angkaBul = 8;
                break;
            case "September":
                angkaBul = 9;
                break;
            case "Oktober":
                angkaBul = 10;
                break;
            case "November":
                angkaBul = 11;
                break;
            case "Desember":
                angkaBul = 12;
                break;
        }
        return angkaBul * 100 + tanggal;
    }
}
