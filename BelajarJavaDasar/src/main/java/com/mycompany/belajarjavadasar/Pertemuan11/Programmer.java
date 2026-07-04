/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan11;

/**
 *
 * @author HP
 */
public class Programmer extends Pegawai {
    private double bonus;
    
    public Programmer(String nama, double gajiPokok, double bonus){
        super(nama, gajiPokok);
        this.bonus = bonus;
    }
    public void tampilInfo(){
        System.out.println("--- DATA PROGRAMMER ---");
        System.out.println("Nama: Nama: " + gajiPokok);
        System.out.println("Gaji:Rp " + gajiPokok);
        System.out.println("Bonus: Rp "+ bonus);
    }
}
