/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan11;

/**
 *
 * @author HP
 */
public class Manajer extends Pegawai {
    private double tunjangan;
    
    public Manajer(String nama, double gajiPokok, double tunjangan){
        super (nama, gajiPokok);
        this.tunjangan = tunjangan;
    }
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("=== DATA MANAJER ===");
        System.out.println("Nama      :  " + nama);
        System.out.println("Gaji Pokok : Rp " + gajiPokok);
        System.out.println("tunjangan : Rp " + tunjangan);
        System.out.println ("Total    : Rp " + (gajiPokok + tunjangan));
        
    }
}
