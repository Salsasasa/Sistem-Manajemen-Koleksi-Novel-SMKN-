/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.model;

import java.io.Serializable;
import java.time.LocalDate;
/**
 *
 * @author Naila Salsa
 */
public abstract class Novel implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String judul;
    private String penulis;
    private String genre;
    private int tahunTerbit;
    
    // Atribut tambahan untuk Form Input
    private String kategori = "Umum";
    private LocalDate tanggalMasuk;
    private String sinopsis = "-";
    private boolean tersedia = true;

    public static int totalNovelBerhasilDibuat = 0;

    public Novel(String judul, String penulis, String genre, int tahunTerbit) throws Exception {
        if (tahunTerbit < 1 || tahunTerbit > 2026) {
            throw new Exception("Tahun terbit harus berada pada rentang 1–2026.");
        }
        
        this.judul = judul;
        this.penulis = penulis;
        this.genre = genre;
        this.tahunTerbit = tahunTerbit;
        totalNovelBerhasilDibuat++;
    }

    public String getJudul() {
        return this.judul;
    }

    public void setJudul(String judul) {
        if (judul != null && !judul.isEmpty()) {
            this.judul = judul;
        } else {
            System.out.println("Judul tidak valid!");
        }
    }

    public String getPenulis() {
        return this.penulis;
    }

    public void setPenulis(String penulis) {
        if (penulis != null && !penulis.isEmpty()) {
            this.penulis = penulis;
        } else {
            System.out.println("Penulis tidak valid!");
        }
    }

    public String getGenre() {
        return this.genre;
    }

    public void setGenre(String genre) {
        if (genre != null && !genre.isEmpty()) {
            this.genre = genre;
        } else {
            System.out.println("Genre tidak valid!");
        }
    }

    public int getTahunTerbit() {
        return this.tahunTerbit;
    }

    public void setTahunTerbit(int tahunTerbit) {
        if (tahunTerbit > 0) {
            this.tahunTerbit = tahunTerbit;
        } else {
            System.out.println("Tahun terbit tidak valid!");
        }
    }

    // method yang akan di override subclass
    public abstract void tampilkanInfo();
    
    public String getInfoTeks() {
        return String.format(
            "Judul          : %s\n" + 
            "Penulis        : %s\n" + 
            "Genre          : %s\n" + 
            "Tahun Terbit   : %d\n",
            this.judul,
            this.penulis,
            this.genre,
            this.tahunTerbit
        );
    }
    
    public void tampilkanKategori() {
        System.out.println("Kategori: Koleksi Novel");
    }
    
    public String getKategori() {
    return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }
    
    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getSinopsis() {
        return (sinopsis == null || sinopsis.isBlank()) ? "-" : sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}
