/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Loop5 {
    public static void main(String[] args) {
        for (int baris = 1; baris <= 10; baris++) {
            for (int kolom = 1; kolom <= 10; kolom++) {
                System.out.printf("%5d", baris * kolom);
            }
            System.out.println();
        }
    }
}
