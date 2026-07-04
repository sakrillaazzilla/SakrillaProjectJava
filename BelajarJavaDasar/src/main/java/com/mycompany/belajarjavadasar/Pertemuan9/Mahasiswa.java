/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.belajarjavadasar.Pertemuan9;

/**
 *
 * @author HP
 */
public class Mahasiswa {
    public String nama;
    public String nim;
    public double ipk;
    
    public Mahasiswa(String nama, String nim, double ipk){
        this.nama = nama;
        this.ipk = ipk;
    }
    public void tampilInfo(){
        System.out.println("Nim :" + nim );
        System.out.println("Nama :" + nama );
        System.out.println("Ipk :" + ipk );
        System.out.println("..........................." );
    }
    public void belajar(){
        System.out.println(nama +" sedang belajar java OOP." );
    }
}
