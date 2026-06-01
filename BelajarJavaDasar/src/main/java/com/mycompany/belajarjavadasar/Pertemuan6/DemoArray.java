/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan6;

/**
 *
 * @author HP
 */
public class DemoArray {
    public static void main (String[] args){
        String[] namaBuah = {"Apel", "Jeruk", "Mangga"};
        
        System.out.println("Buah Pertama : " + namaBuah[0]);
        System.out.println("BUah Kedua : " + namaBuah[1]);
        System.out.println("Buah Ketiga: " + namaBuah[2]);
        
        namaBuah[1] = "Nanas";
        System.out.println("Buah Kedua (Seelah diubah): " + namaBuah[1]);
        System.out.println("Jumlah Buah : " + namaBuah.length);
        
    }
}
