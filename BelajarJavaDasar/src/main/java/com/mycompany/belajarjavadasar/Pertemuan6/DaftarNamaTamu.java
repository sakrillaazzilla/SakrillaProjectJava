/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan6;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class DaftarNamaTamu {
    public static void main(String [] args){
        Scanner scan = new Scanner (System.in);
        System.out.print("Masukkan jumlah tamu: ");
        int jumlahTamu = scan.nextInt();
        scan.nextLine();
        
        String[] namaTamu = new String[jumlahTamu];
        int tamuAwalanA=0;
        
        for (int i = 0; i < jumlahTamu; i++){
            System.out.print("Masukkan nama tamu ke-" + (i+1) +":");
            namaTamu[i] = scan.nextLine();
            
            if (namaTamu [i].startsWith("A")){
            tamuAwalanA++;
            }  
        }
        System.out.println("\n-- Daftar Nama Tamu ---");
        for (int i = 0; i < jumlahTamu; i++){
            System.out.println ("Tamu " + (i + 1)+ ":" + namaTamu[i]);     
        }
        
        System.out.println ("-------------------------------------");
        System.out.println("Jumlah tamu dengan awalan 'A': " +tamuAwalanA);
        
        scan.close();
    }
}
