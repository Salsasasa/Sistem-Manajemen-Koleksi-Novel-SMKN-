/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 *
 * @author Naila Salsa
 */
public class Perpustakaan {
    private String namaPerpustakaan;
    private RuangBaca ruangBaca;

    private ArrayList<Novel> daftarNovel;
    private HashMap<String, Anggota> dataAnggota;
    
    public String getNamaPerpustakaan() {
    return this.namaPerpustakaan;
    }
    
    public int getJumlahAnggota() {
    return this.dataAnggota.size();
    }
    
    // Mengembalikan seluruh daftar novel sebagai String untuk ditampilkan di GUI
    public String getSemuaNovelTeks() {
        if (daftarNovel.isEmpty()) {
            return "Belum ada novel yang tersimpan di perpustakaan.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < daftarNovel.size(); i++) {
            sb.append(i + 1).append(". ")
            .append(daftarNovel.get(i).getInfoTeks())
            .append("\n");
        }

        return sb.toString();
    }
    
    // Pencarian real-time (Live Search) untuk KeyEvent di GUI
    public String cariNovelLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaNovelTeks();
        }

        StringBuilder sb = new StringBuilder();
        int nomor = 1;

        for (Novel novel : daftarNovel) {
            if (novel.getJudul().toLowerCase()
                    .contains(kataKunci.trim().toLowerCase())) {

                sb.append(nomor++).append(". ")
                .append(novel.getInfoTeks())
                .append("\n");
            }
        }

        if (sb.length() == 0) {
            return "Tidak ada novel yang cocok dengan kata kunci: \""
                    + kataKunci + "\"";
        }

        return sb.toString();
    }
    
    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("dataSMKN.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            mesinPembeku.writeObject(this.daftarNovel);
            mesinPembeku.writeObject(this.dataAnggota);

            mesinPembeku.close();
            System.out.println("~> [SYSTEM LOG] Seluruh data novel dan anggota berhasil disimpan!");
        } catch (IOException e) {
            System.out.println("~> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("dataSMKN.dat");
            if (!cekFile.exists()) {
                System.out.println("Belum ada data tersimpan.");
                return;
            }

            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);

            this.daftarNovel = (ArrayList<Novel>) mesinPembangkit.readObject();
            this.dataAnggota = (HashMap<String, Anggota>) mesinPembangkit.readObject();
            mesinPembangkit.close();

            Novel.totalNovelBerhasilDibuat = this.daftarNovel.size();

            System.out.println("[SYSTEM LOG] Data novel dan anggota berhasil dimuat ulang.");

        } catch (IOException e) {
            System.out.println("[SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("[SYSTEM ERROR] Class tidak ditemukan: " + e.getMessage());
        }
    }
    
    public void bacaLogTransaksi() {
        try {
            System.out.println("\n=== RIWAYAT LOG TRANSAKSI ===");
            File fileLog = new File("log_transaksi.txt");
            if (!fileLog.exists()) {System.out.println("Belum ada log transaksi SMKN.");
                return;
            }

            Scanner mesinBaca = new Scanner(fileLog);
            if (!mesinBaca.hasNextLine()) {
                System.out.println("File log transaksi masih kosong.");
            }

            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }

            mesinBaca.close();

        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log transaksi.");
        }
    }

    public Perpustakaan(String namaPerpustakaan) {
        this.namaPerpustakaan = namaPerpustakaan;

        this.ruangBaca = new RuangBaca("Ruang Baca Novel", 20);

        this.daftarNovel = new ArrayList<>();
        this.dataAnggota = new HashMap<>();
    }

    public void bukaPerpustakaan() {
        System.out.println("\n=== " + namaPerpustakaan + " ===");
        System.out.println("Perpustakaan berhasil dibuka.");

        System.out.println("\nInformasi Ruang Baca:");
        ruangBaca.tampilkanInfo();
    }

    public void tambahNovel(Novel novel) {
        daftarNovel.add(novel);
        System.out.println("Novel berhasil ditambahkan.");
    }

    public void lihatSemuaNovel() {
        System.out.println("\n=== DAFTAR KOLEKSI NOVEL ===");

        if (daftarNovel.isEmpty()) {
            System.out.println("Belum ada novel yang tersimpan.");
            return;
        }

        for (int i = 0; i < daftarNovel.size(); i++) {
            System.out.println("\nNovel ke-" + (i + 1));
            daftarNovel.get(i).tampilkanInfo();
        }
    }

    public void tambahAnggota(Anggota anggota) {
        dataAnggota.put(anggota.getNpm(), anggota);
        System.out.println("Anggota berhasil ditambahkan.");
    }

    public Anggota cariAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    public Anggota getAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    public void lihatSemuaAnggota() {
        System.out.println("\n=== DAFTAR ANGGOTA ===");

        if (dataAnggota.isEmpty()) {
            System.out.println("Belum ada anggota.");
            return;
        }

        for (Anggota anggota : dataAnggota.values()) {
            anggota.tampilkanInfo();
            System.out.println("--------------------");
        }
    }

    public Novel getNovelInt(int index) {
        return daftarNovel.get(index);
    }

    public int getJumlahNovel() {
        return daftarNovel.size();
    }
}
