/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sepeda;

/**
 *
 * @author lenov
 */
public class SepedaDemo {
    public static void main(String[] args) {
        Sepeda s1 = new Sepeda();
        s1.kode = "S001";
        s1.merek = "Polygon";
        s1.jenis = "XC";

        s1.start();
        s1.tambahKecepatan(15);
        s1.kurangiKecepatan(3);
        s1.tampilData();              
    }
}
