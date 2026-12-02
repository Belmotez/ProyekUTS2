/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11;
import java.util.Scanner;
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Latihan2 {
    public static void main(String[] args) {
        Scanner abel = new Scanner(System.in);
        System.out.println("Masukkan Bilangan : ");
        int bilangan = abel.nextInt();
        if (bilangan%2 == 0){
            System.out.println("Bilangan Genap");
        } else {
            System.out.println("Bilangan Ganjil");
        }
    }
}
