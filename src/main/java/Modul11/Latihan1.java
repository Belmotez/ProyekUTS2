/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11;

/**
 *
 * @author Brozert
 */
public class Latihan1 {
    public static void main(String[] args) {
        int x, y, z, u;
        boolean a, b, c, d, e; 
        x = 3;
        y = 5;
        z = 2;
        u = 3;
        a = x==u;
        b = x!=u;
        c = !(x>=u)&&(y!=z);
        d = (y==x)||(u>z);
        e = (x+2<10)&&(y-2<5)||(u+4<z);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
    }
}
