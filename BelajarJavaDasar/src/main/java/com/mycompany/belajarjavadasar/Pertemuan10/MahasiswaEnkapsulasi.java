/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan10;

/**
 *
 * @author HP
 */
public class MahasiswaEnkapsulasi {
    private String nama;
    private int umur;
    
    public MahasiswaEnkapsulasi (String nama, int umur){
        this.nama = nama;
        this.umur = umur;
    }
    public String getNama(){
        return nama;
    }
    public int getUmur(){
        return umur;
    }
    public void setUmur(int umurBaru){
        if (umurBaru > 0){
            this.umur = umurBaru;
        }else{
            System.out.println("Error : umur tidak boleh negatif atau nol!");
        }
    }
    public void tampilInfo(){
        System.out.println ("Nama: " + nama +", umur: " + umur);
        
    }

    void setNama(String budi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
