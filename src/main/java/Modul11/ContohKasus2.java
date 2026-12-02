/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11;

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
import java.util.Scanner;

public class ContohKasus2 {
    public static void main(String[] args) {
    Scanner speedo = new Scanner(System.in);
        System.out.print("masukkan kecepatan anda: ");
        double v0 = speedo.nextDouble();
        System.out.print("Masukkan percepatan mu: ");
        double a = speedo.nextDouble();
        System.out.print("Masukkan berapa lama kamu berjalan: ");
        double t = speedo.nextDouble();
        
        double st = (v0*t)+(0.5*a*t*t);
        System.out.println("jarak yang kamu tempuh adalah: "+st);
    }
}
