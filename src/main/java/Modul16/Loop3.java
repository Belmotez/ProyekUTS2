/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Loop3 {
    public static void main(String[] args) {
        for (int j = 1; j <= 10; j++) {
            for (int i = 1; i <= 10 - j; i++) {
                System.out.print("*");
            }
            System.out.println();
        } 
    }
}
