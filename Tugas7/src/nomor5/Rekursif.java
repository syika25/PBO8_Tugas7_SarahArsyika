/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor5;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Rekursif {
    
    int faktorial(int n){
        if(n == 1){
            return 1;
        }else{
            return n * faktorial(n - 1);
        }
    }
}
