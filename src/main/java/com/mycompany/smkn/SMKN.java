/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.smkn;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.scene.input.KeyEvent;

/**
 *
 * @author Naila Salsa
 */

public class SMKN extends Application {

    private Perpustakaan perpusNovel;
    private Stage stageUtama;

    private Scene sceneLogin;
    private Scene sceneDashboard;

    private TextField fieldUsername;
    private PasswordField fieldPassword;
    private TextField fieldCari;
    private TextArea areaDaftarNovel;

    private Label labelJumlah;
    private Label labelPesan;

    @Override
    public void start(Stage primaryStage) {

        stageUtama = primaryStage;

        // Membuat objek perpustakaan
        perpusNovel = new Perpustakaan("Koleksi Novel Lavender");

        // Memuat data dari file
        perpusNovel.bukaPerpustakaan();
        perpusNovel.muatDataDariFile();

        
        // Menambahkan data contoh jika koleksi masih kosong
        if (perpusNovel.getJumlahNovel() == 0) {

            try {
                perpusNovel.tambahNovel(
                    new NovelFisik("Laskar Pelangi", "Andrea Hirata", "Fiksi", 2005, 529, "Baik")
                );

                perpusNovel.tambahNovel(
                    new NovelDigital("Bumi", "Tere Liye", "Fantasi", 2014, "PDF", 5.5)
                );

                perpusNovel.tambahNovel(
                    new NovelAudio("Negeri 5 Menara", "Ahmad Fuadi", "Inspiratif", 2009, 300, "Narator SMKN")
                );

                perpusNovel.simpanDataKeFile();

            } catch (Exception e) {
                System.out.println(
                    "Gagal menambahkan data novel: " + e.getMessage()
                );
            }
        }


        // Membuat dua Scene
        buatSceneLogin();
        buatSceneDashboard();

        // Pengaturan Stage
        stageUtama.setTitle("SMKN - Sistem Manajemen Koleksi Novel");
        stageUtama.setMinWidth(700);
        stageUtama.setMinHeight(500);
        stageUtama.setScene(sceneLogin);
        stageUtama.setResizable(false);
        stageUtama.centerOnScreen();

        // Menyimpan data ketika aplikasi ditutup
        stageUtama.setOnCloseRequest(event -> {
            perpusNovel.simpanDataKeFile();
        });

        stageUtama.show();
    }

    // =================================
    // SCENE 1: LOGIN
    // =================================
    private void buatSceneLogin() {

        Label labelJudul = new Label("SMKN");
        labelJudul.setStyle(
            "-fx-font-size: 28px; -fx-font-weight: bold;"
        );

        Label labelSubjudul = new Label(
            "Sistem Manajemen Koleksi Novel"
        );

        Label labelUsername = new Label("Username");
        Label labelPassword = new Label("Password");

        fieldUsername = new TextField();
        fieldUsername.setPromptText("Masukkan username");

        fieldPassword = new PasswordField();
        fieldPassword.setPromptText("Masukkan password");

        Button tombolMasuk = new Button("Masuk");

        labelPesan = new Label();

        // Layout GridPane
        GridPane formLogin = new GridPane();
        formLogin.setHgap(10);
        formLogin.setVgap(12);
        formLogin.setAlignment(Pos.CENTER);

        formLogin.add(labelUsername, 0, 0);
        formLogin.add(fieldUsername, 1, 0);

        formLogin.add(labelPassword, 0, 1);
        formLogin.add(fieldPassword, 1, 1);

        // ActionEvent: tombol masuk
        tombolMasuk.setOnAction(event -> {

            if (fieldUsername.getText().isEmpty()
                    || fieldPassword.getText().isEmpty()) {

                labelPesan.setText(
                    "Username dan password harus diisi!"
                );

            } else {

                stageUtama.setTitle("SMKN - Dashboard");
                stageUtama.setScene(sceneDashboard);
                stageUtama.setResizable(true);

                tampilkanSemuaNovel();
                perbaruiJumlahNovel();
            }
        });

        // MouseEvent: efek hover tombol
        tombolMasuk.setOnMouseEntered(event -> {
            tombolMasuk.setStyle(
                "-fx-background-color: #b69acb;"
            );
        });

        tombolMasuk.setOnMouseExited(event -> {
            tombolMasuk.setStyle("");
        });

        // Layout VBox
        VBox layoutLogin = new VBox(
            15,
            labelJudul,
            labelSubjudul,
            formLogin,
            tombolMasuk,
            labelPesan
        );

        layoutLogin.setAlignment(Pos.CENTER);
        layoutLogin.setPadding(new Insets(30));

        sceneLogin = new Scene(layoutLogin, 800, 550);
    }

    // =================================
    // SCENE 2: DASHBOARD
    // =================================
    private void buatSceneDashboard() {

        Label labelJudul = new Label(
            "Dashboard Koleksi Novel"
        );

        labelJudul.setStyle(
            "-fx-font-size: 22px; -fx-font-weight: bold;"
        );

        labelJumlah = new Label();

        fieldCari = new TextField();
        fieldCari.setPromptText("Cari judul novel...");

        areaDaftarNovel = new TextArea();
        areaDaftarNovel.setEditable(false);
        areaDaftarNovel.setWrapText(true);

        Button tombolRefresh = new Button("Refresh");
        Button tombolSimpan = new Button("Simpan Data");
        Button tombolKeluar = new Button("Keluar");

        Label labelStatus = new Label(
            "Selamat datang di Dashboard SMKN."
        );

        // Layout HBox bagian atas
        HBox bagianAtas = new HBox(
            15,
            labelJudul,
            labelJumlah
        );

        bagianAtas.setAlignment(Pos.CENTER_LEFT);
        bagianAtas.setPadding(new Insets(15));

        // Layout VBox bagian pencarian
        VBox bagianPencarian = new VBox(
            10,
            new Label("Pencarian Novel"),
            fieldCari
        );

        bagianPencarian.setPadding(new Insets(15));
        bagianPencarian.setPrefWidth(230);

        // ActionEvent: tombol refresh
        tombolRefresh.setOnAction(event -> {

            fieldCari.clear();
            tampilkanSemuaNovel();
            perbaruiJumlahNovel();

            labelStatus.setText(
                "Daftar novel berhasil diperbarui."
            );
        });

        // ActionEvent: tombol simpan
        tombolSimpan.setOnAction(event -> {

            perpusNovel.simpanDataKeFile();

            labelStatus.setText(
                "Data berhasil disimpan."
            );
        });

        // ActionEvent: tombol keluar
        tombolKeluar.setOnAction(event -> {

            perpusNovel.simpanDataKeFile();

            stageUtama.setTitle("SMKN - Login");
            stageUtama.setScene(sceneLogin);
            stageUtama.setResizable(false);
            stageUtama.setWidth(800);
            stageUtama.setHeight(550);
            stageUtama.centerOnScreen();
        });

        // KeyEvent: pencarian saat mengetik
        fieldCari.setOnKeyReleased((KeyEvent event) -> {

            cariNovel(fieldCari.getText());

            labelStatus.setText(
                "Pencarian: " + fieldCari.getText()
            );
        });

        // MouseEvent: double-click daftar novel
        areaDaftarNovel.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                fieldCari.clear();
                tampilkanSemuaNovel();

                labelStatus.setText(
                    "Daftar novel ditampilkan kembali."
                );
            }
        });

        // Layout BorderPane
        BorderPane layoutDashboard = new BorderPane();

        layoutDashboard.setTop(bagianAtas);
        layoutDashboard.setLeft(bagianPencarian);
        layoutDashboard.setCenter(areaDaftarNovel);

        // Layout HBox bagian bawah
        HBox bagianBawah = new HBox(
            10,
            tombolRefresh,
            tombolSimpan,
            tombolKeluar,
            labelStatus
        );

        bagianBawah.setAlignment(Pos.CENTER_LEFT);
        bagianBawah.setPadding(new Insets(15));

        layoutDashboard.setBottom(bagianBawah);

        BorderPane.setMargin(
            areaDaftarNovel,
            new Insets(15)
        );

        sceneDashboard = new Scene(
            layoutDashboard,
            900,
            600
        );
    }

    // =================================
    // MENAMPILKAN SEMUA NOVEL
    // =================================
    private void tampilkanSemuaNovel() {

        StringBuilder hasil = new StringBuilder();

        hasil.append("KOLEKSI NOVEL LAVENDER\n");
        hasil.append("==============================\n\n");

        if (perpusNovel.getJumlahNovel() == 0) {

            hasil.append(
                "Belum ada novel yang tersimpan."
            );

        } else {

            for (int i = 0;
                    i < perpusNovel.getJumlahNovel();
                    i++) {

                Novel novel = perpusNovel.getNovelInt(i);

                hasil.append("Nomor: ")
                    .append(i + 1)
                    .append("\n");

                hasil.append("Judul: ")
                    .append(novel.getJudul())
                    .append("\n");

                hasil.append("Penulis: ")
                    .append(novel.getPenulis())
                    .append("\n");

                hasil.append("Genre: ")
                    .append(novel.getGenre())
                    .append("\n");

                hasil.append("Tahun Terbit: ")
                    .append(novel.getTahunTerbit())
                    .append("\n");

                hasil.append("------------------------------\n");
            }
        }

        areaDaftarNovel.setText(hasil.toString());
    }

    // =================================
    // PENCARIAN NOVEL
    // =================================
    private void cariNovel(String kataKunci) {

        StringBuilder hasil = new StringBuilder();

        for (int i = 0;
                i < perpusNovel.getJumlahNovel();
                i++) {

            Novel novel = perpusNovel.getNovelInt(i);

            if (novel.getJudul()
                    .toLowerCase()
                    .contains(kataKunci.toLowerCase())) {

                hasil.append("Judul: ")
                    .append(novel.getJudul())
                    .append("\n");

                hasil.append("Penulis: ")
                    .append(novel.getPenulis())
                    .append("\n");

                hasil.append("Genre: ")
                    .append(novel.getGenre())
                    .append("\n");

                hasil.append("Tahun Terbit: ")
                    .append(novel.getTahunTerbit())
                    .append("\n");

                hasil.append("------------------------------\n");
            }
        }

        if (hasil.length() == 0) {

            areaDaftarNovel.setText(
                "Novel tidak ditemukan."
            );

        } else {

            areaDaftarNovel.setText(hasil.toString());
        }
    }

    // =================================
    // MEMPERBARUI JUMLAH NOVEL
    // =================================
    private void perbaruiJumlahNovel() {

        labelJumlah.setText(
            "Jumlah Novel: " + perpusNovel.getJumlahNovel()
        );
    }

    // =================================
    // MAIN
    // =================================
    public static void main(String[] args) {
        launch(args);
    }
}
