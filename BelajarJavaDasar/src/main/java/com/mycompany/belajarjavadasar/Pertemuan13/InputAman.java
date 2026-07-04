/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan13;
import java.util.Scanner;
import java.util.InputMismatchException;
/**
 *
 * @author HP
 */
public class InputAman {
    public static void main (String [] args){
        Scanner scan = new Scanner (System.in);
        
        try {
            System.out.print("Masukkan angka bulat:");
            int angka = scan.nextInt();
            System.out.println("angka yang anda masukkan: "+ angka);
        }catch(InputMismatchException e){
            System.out.println("Error: Input harus berupa angka, bukan huruf");
        }finally{
            System.out.println("blok finally: Selesai");
            scan.close();
        }
    }
}
