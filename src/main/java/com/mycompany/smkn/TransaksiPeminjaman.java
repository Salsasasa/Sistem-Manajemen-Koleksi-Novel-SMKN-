/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn;

import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author Naila Salsa
 */
public class TransaksiPeminjaman {
    public void prosesPinjam(Anggota anggota, Novel novel) {
        System.out.println("\n=== TRANSAKSI PEMINJAMAN NOVEL ===");
        System.out.println("Data Anggota:");
        System.out.println("NPM  : " + anggota.getNpm());
        System.out.println("Nama : " + anggota.getNama());

        System.out.println("\nData Novel:");
        novel.tampilkanInfo();

        System.out.println("\nTransaksi berhasil diproses.");
        
        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = "Peminjam: " + anggota.getNama() + " | NPM: " + anggota.getNpm() + " | Novel: " + novel.getJudul() + "\n";
            pipaTulis.write(log);    
            System.out.println("Log transaksi berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        }
    }
}
