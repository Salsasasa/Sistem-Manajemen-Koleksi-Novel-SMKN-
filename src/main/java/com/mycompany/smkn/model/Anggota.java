/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.model;

import java.io.Serializable;
/**
 *
 * @author Naila Salsa
 */
public class Anggota implements Serializable{
    private static final long serialVersionUID = 1L;

    private String npm;
    private String nama;
    private String email;

    // Constructor lama tetap dipertahankan
    public Anggota(String npm, String nama) {
        this(npm, nama, "-");
    }

    // Constructor baru dengan email
    public Anggota(String npm, String nama, String email) {
        this.npm = npm;
        this.nama = nama;
        this.email = email;
    }

    public String getNpm() {
        return npm;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return (email == null || email.isBlank()) ? "-" : email;
    }

    public void tampilkanInfo() {
        System.out.println("NPM   : " + npm);
        System.out.println("Nama  : " + nama);
        System.out.println("Email : " + getEmail());
    }
}
