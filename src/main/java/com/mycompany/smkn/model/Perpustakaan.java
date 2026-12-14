/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.model;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author Naila Salsa
 */
public class Perpustakaan {
    private String namaPerpustakaan;
    private RuangBaca ruangBaca;

    private ArrayList<Novel> daftarNovel;
    private HashMap<String, Anggota> dataAnggota;

    private static final String FILE_DATA = "dataSMKN.dat";
    private static final String FILE_LOG = "log_transaksi.txt";

    // Constructor
    public Perpustakaan(String namaPerpustakaan) {
        this.namaPerpustakaan = namaPerpustakaan;
        this.ruangBaca = new RuangBaca("Ruang Baca Utama", 30);

        daftarNovel = new ArrayList<>();
        dataAnggota = new HashMap<>();

        muatDataDariFile();
    }

    // Mengambil nama perpustakaan
    public String getNamaPerpustakaan() {
        return namaPerpustakaan;
    }

    // Mengambil jumlah novel
    public int getJumlahNovel() {
        return daftarNovel.size();
    }

    // Mengambil jumlah anggota
    public int getJumlahAnggota() {
        return dataAnggota.size();
    }

    // Menambahkan novel
    public void tambahNovel(Novel novel) {
        if (novel != null) {
            daftarNovel.add(novel);
        }
    }

    // Mengambil novel berdasarkan indeks
    public Novel getNovelInt(int index) {
        if (index >= 0 && index < daftarNovel.size()) {
            return daftarNovel.get(index);
        }
        return null;
    }

    // Mengambil seluruh daftar novel
    public ArrayList<Novel> getDaftarNovel() {
        return new ArrayList<>(daftarNovel);
    }

    // Menampilkan seluruh novel melalui console
    public void lihatSemuaNovel() {
        if (daftarNovel.isEmpty()) {
            System.out.println("Belum ada novel yang terdaftar.");
            return;
        }

        for (int i = 0; i < daftarNovel.size(); i++) {
            System.out.println("\nNovel ke-" + (i + 1));
            System.out.println(daftarNovel.get(i).getInfoTeks());
        }
    }

    // Mengambil informasi novel dalam bentuk teks
    // Dipertahankan untuk kompatibilitas dengan Controller lama
    public String getSemuaNovelTeks() {
        if (daftarNovel.isEmpty()) {
            return "Belum ada novel yang terdaftar.";
        }

        StringBuilder hasil = new StringBuilder();

        for (int i = 0; i < daftarNovel.size(); i++) {
            hasil.append(i + 1)
                    .append(". ")
                    .append(daftarNovel.get(i).getInfoTeks())
                    .append("\n\n");
        }

        return hasil.toString();
    }

    // Pencarian novel berdasarkan judul atau penulis
    public String cariNovelLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaNovelTeks();
        }

        StringBuilder hasil = new StringBuilder();

        for (Novel novel : daftarNovel) {
            if (novel.getJudul().toLowerCase()
                    .contains(kataKunci.toLowerCase())
                    || novel.getPenulis().toLowerCase()
                    .contains(kataKunci.toLowerCase())) {

                hasil.append(novel.getInfoTeks())
                        .append("\n\n");
            }
        }

        if (hasil.length() == 0) {
            return "Novel tidak ditemukan.";
        }

        return hasil.toString();
    }

    // Mencari novel berdasarkan judul
    public Novel cariNovel(String judul) {
        if (judul == null) {
            return null;
        }

        for (Novel novel : daftarNovel) {
            if (novel.getJudul().equalsIgnoreCase(judul)) {
                return novel;
            }
        }

        return null;
    }

    // Menghapus novel berdasarkan indeks
    public boolean hapusNovel(int index) {
        if (index >= 0 && index < daftarNovel.size()) {
            daftarNovel.remove(index);
            return true;
        }

        return false;
    }

    // Menambahkan anggota
    public void tambahAnggota(Anggota anggota) {
        if (anggota != null
                && !dataAnggota.containsKey(anggota.getNpm())) {
            dataAnggota.put(anggota.getNpm(), anggota);
        }
    }

    // Mencari anggota berdasarkan NPM
    public Anggota cariAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    // Mengambil anggota berdasarkan NPM
    public Anggota getAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    // Mengambil seluruh anggota
    public ArrayList<Anggota> getDaftarAnggota() {
        return new ArrayList<>(dataAnggota.values());
    }

    // Menampilkan seluruh anggota melalui console
    public void lihatSemuaAnggota() {
        if (dataAnggota.isEmpty()) {
            System.out.println("Belum ada anggota.");
            return;
        }

        for (Anggota anggota : dataAnggota.values()) {
            anggota.tampilkanInfo();
            System.out.println("--------------------");
        }
    }

    // Mengambil informasi anggota dalam bentuk teks
    // Dipertahankan untuk kompatibilitas dengan Controller lama
    public String getSemuaAnggotaTeks() {
        if (dataAnggota.isEmpty()) {
            return "Belum ada anggota.";
        }

        StringBuilder hasil = new StringBuilder();

        for (Anggota anggota : dataAnggota.values()) {
            hasil.append("NPM: ")
                    .append(anggota.getNpm())
                    .append("\nNama: ")
                    .append(anggota.getNama())
                    .append("\nEmail: ")
                    .append(anggota.getEmail())
                    .append("\n\n");
        }

        return hasil.toString();
    }

    // Menyimpan data perpustakaan
    public void simpanDataKeFile() {
        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(FILE_DATA))) {

            output.writeObject(daftarNovel);
            output.writeObject(dataAnggota);

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {
            System.out.println(
                    "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Memuat data perpustakaan
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(FILE_DATA))) {

            ArrayList<Novel> novelTersimpan =
                    (ArrayList<Novel>) input.readObject();

            HashMap<String, Anggota> anggotaTersimpan =
                    (HashMap<String, Anggota>) input.readObject();

            daftarNovel = novelTersimpan;
            dataAnggota = anggotaTersimpan;

            System.out.println("Data berhasil dimuat.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(
                    "Belum ada data tersimpan atau gagal memuat data.");
        }
    }

    // Membaca log transaksi
    public void bacaLogTransaksi() {
        System.out.println(bacaLogTransaksiTeks());
    }

    // Mengambil isi log transaksi
    public String bacaLogTransaksiTeks() {
        StringBuilder hasil = new StringBuilder();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(FILE_LOG))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                hasil.append(baris).append("\n");
            }

        } catch (IOException e) {
            return "Belum ada transaksi peminjaman.";
        }

        if (hasil.length() == 0) {
            return "Belum ada transaksi peminjaman.";
        }

        return hasil.toString();
    }
}
