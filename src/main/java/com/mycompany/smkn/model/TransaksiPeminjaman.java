/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.model;

import com.mycompany.smkn.model.Novel;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
/**
 *
 * @author Naila Salsa
 */
public class TransaksiPeminjaman {
    private static final String NAMA_FILE = "log_transaksi.txt";

    // Method lama untuk peminjaman melalui console
    public void prosesPinjam(Anggota anggota, Novel novel) {
        try {
            String hasil = buatTransaksi(anggota, novel);

            System.out.println(hasil);
            simpanLog(hasil);

        } catch (Exception e) {
            System.out.println("Gagal melakukan peminjaman: "
                    + e.getMessage());
        }
    }

    // Method tambahan untuk peminjaman melalui GUI
    public String prosesPinjamGUI(Anggota anggota, Novel novel) {

        try {
            if (anggota == null) {
                throw new Exception("Anggota tidak ditemukan!");
            }

            if (novel == null) {
                throw new Exception("Novel tidak ditemukan!");
            }

            if (!novel.isTersedia()) {
                throw new Exception("Novel sedang dipinjam!");
            }

            String hasil = buatTransaksi(anggota, novel);

            // Mengubah status novel menjadi tidak tersedia
            novel.setTersedia(false);

            // Menyimpan transaksi ke file
            simpanLog(hasil);

            return hasil;

        } catch (Exception e) {
            return "Peminjaman gagal: " + e.getMessage();
        }
    }

    // Membuat informasi transaksi
    private String buatTransaksi(Anggota anggota, Novel novel) {

        return "===== TRANSAKSI PEMINJAMAN =====\n"
                + "Tanggal       : " + LocalDate.now() + "\n"
                + "NPM           : " + anggota.getNpm() + "\n"
                + "Nama Anggota  : " + anggota.getNama() + "\n"
                + "Judul Novel   : " + novel.getJudul() + "\n"
                + "Penulis       : " + novel.getPenulis() + "\n"
                + "Status        : Berhasil dipinjam\n"
                + "================================";
    }

    // Menyimpan transaksi ke file log
    private void simpanLog(String hasil) throws IOException {

        try (FileWriter writer = new FileWriter(NAMA_FILE, true)) {
            writer.write(hasil);
            writer.write(System.lineSeparator());
            writer.write(System.lineSeparator());
        }
    }
}
