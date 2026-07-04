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
public class KalkulatorPembagianAman {
    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
        Boolean berhasil = false;
        
        while(!berhasil){
            try{
                System.out.print("Masukkan angka pertama:");
                double angka1 = scanner.nextDouble();
                System.out.print("Masukkan angka kedua:");
                double angka2 = scanner.nextDouble();
                double hasil = angka1 / angka2;
                
                if (angka2 ==0){
                    throw new ArithmeticException("Angka keduatidak boleh nol!");
                }
                System.out.println("HAsil pembagian: + hasil");
                berhasil = true;
            }catch(InputMismatchException e){
                System.out.println("Error: Input harusberupa angka,bukan huruf");
                scanner.nextLine();
            }catch(ArithmeticException e){
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
