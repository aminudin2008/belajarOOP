/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.belajaroop;

import java.util.Scanner;

public class BelajarOOP {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Masukan nama ");
        String nama = sc.next();
        
        System.out.println("Masukna umur : ");
        int umur = sc.nextInt();
        
        System.out.println("nama adalah : "+nama+" umur : "+umur);
    }
}
