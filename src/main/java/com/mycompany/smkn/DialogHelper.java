/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;
/**
 *
 * @author Naila Salsa
 */
public class DialogHelper {
    // Menampilkan informasi
    public static void tampilkanInformasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Menampilkan peringatan
    public static void tampilkanPeringatan(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Menampilkan pesan kesalahan
    public static void tampilkanError(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Meminta konfirmasi pengguna
    public static boolean tampilkanKonfirmasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        Optional<ButtonType> hasil = alert.showAndWait();

        return hasil.isPresent()
                && hasil.get() == ButtonType.OK;
    }

    // Dialog untuk memasukkan teks
    public static Optional<String> tampilkanInputTeks(
            String judul, String pesan) {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        return dialog.showAndWait();
    }

    // Dialog untuk memilih salah satu pilihan
    public static Optional<String> tampilkanPilihan(
            String judul, String pesan, String... pilihan) {

        ChoiceDialog<String> dialog =
                new ChoiceDialog<>(pilihan[0], pilihan);

        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        return dialog.showAndWait();
    }
}
