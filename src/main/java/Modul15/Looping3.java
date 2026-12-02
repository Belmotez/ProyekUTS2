/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Looping3 {
    public static void main(String[] args) {
        int jumlah = 0;
        for ( int bilangan=0; bilangan<=100; bilangan=bilangan+5 ){
            jumlah = jumlah + bilangan;
        }
        System.out.println("Jumlah dari 5+10+15+20+25+30+35+40+45+50+55+60+65+70+75+80+85+90+95+100 = "+ jumlah);
    }
}
