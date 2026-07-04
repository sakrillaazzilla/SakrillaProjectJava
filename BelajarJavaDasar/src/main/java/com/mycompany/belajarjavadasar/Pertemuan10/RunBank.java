/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan10;

/**
 *
 * @author HP
 */
public class RunBank {
    public static void main (String [] args){
        RekeningBank rek = new RekeningBank("123456", 1000000);
        
        rek.tarik(500000);;
        rek.tarik(200000);
        rek.tarik(2000000000);
        
        System.out.println("Saldo Akhir: Rp"+ rek.getSaldo());
    }
}
