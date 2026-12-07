/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.smkn;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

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
    private Label labelPesan;

    @Override
    public void start(Stage primaryStage) {
        stageUtama = primaryStage;

        // Membuat objek perpustakaan
        perpusNovel = new Perpustakaan("Koleksi Novel Lavender");
        perpusNovel.bukaPerpustakaan();

        // Menambahkan data contoh jika koleksi masih kosong
        if (perpusNovel.getJumlahNovel() == 0) {
            try {
                perpusNovel.tambahNovel(
                        new NovelFisik(
                                "Laskar Pelangi",
                                "Andrea Hirata",
                                "Fiksi",
                                2005,
                                529,
                                "Baik"
                        )
                );

                perpusNovel.tambahNovel(
                        new NovelDigital(
                                "Bumi",
                                "Tere Liye",
                                "Fantasi",
                                2014,
                                "PDF",
                                5.5
                        )
                );

                perpusNovel.tambahNovel(
                        new NovelAudio(
                                "Negeri 5 Menara",
                                "Ahmad Fuadi",
                                "Inspiratif",
                                2009,
                                300,
                                "Narator SMKN"
                        )
                );

                perpusNovel.simpanDataKeFile();
            } catch (Exception e) {
                System.out.println(
                        "Gagal menambahkan data novel: "
                        + e.getMessage()
                );
            }
        }

        // Membuat halaman login
        buatSceneLogin();

        // Pengaturan Stage Login
        stageUtama.setTitle("SMKN - Login Petugas");
        stageUtama.setScene(sceneLogin);
        stageUtama.setWidth(760);
        stageUtama.setHeight(540);
        stageUtama.setMinWidth(680);
        stageUtama.setMinHeight(480);
        stageUtama.setResizable(false);
        stageUtama.centerOnScreen();

        // Menyimpan data ketika aplikasi ditutup
        stageUtama.setOnCloseRequest(event -> perpusNovel.simpanDataKeFile());

        stageUtama.show();
    }

    // =================================
    // SCENE LOGIN (GAYA SMART LIBRARY)
    // =================================

    private void buatSceneLogin() {
        Label labelJudul = new Label("SMKN KOLEKSI NOVEL");
        labelJudul.setStyle(
                "-fx-font-size: 26px; "
                + "-fx-font-weight: bold; "
                + "-fx-text-fill: #1f3a5f;"
        );

        Label labelSubjudul = new Label(
                "Silakan login menggunakan akun petugas (admin / 1234)"
        );
        labelSubjudul.setStyle(
                "-fx-font-size: 14px; "
                + "-fx-text-fill: #334155;"
        );

        Label labelUsername = new Label("Username:");
        labelUsername.setStyle("-fx-font-size: 14px; -fx-text-fill: #1e293b;");

        Label labelPassword = new Label("Password:");
        labelPassword.setStyle("-fx-font-size: 14px; -fx-text-fill: #1e293b;");

        fieldUsername = new TextField();
        fieldUsername.setPromptText("Masukkan username...");
        fieldUsername.setPrefWidth(270);
        fieldUsername.setStyle("-fx-font-size: 13px; -fx-padding: 7 10;");

        fieldPassword = new PasswordField();
        fieldPassword.setPromptText("Masukkan password...");
        fieldPassword.setPrefWidth(270);
        fieldPassword.setStyle("-fx-font-size: 13px; -fx-padding: 7 10;");

        Button tombolMasuk = new Button("Masuk");
        tombolMasuk.setPrefWidth(120);
        tombolMasuk.setPrefHeight(36);
        tombolMasuk.setStyle(
                "-fx-background-color: #1d6fe8; "
                + "-fx-text-fill: white; "
                + "-fx-font-size: 14px; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 5;"
        );

        Button tombolReset = new Button("Reset");
        tombolReset.setPrefWidth(120);
        tombolReset.setPrefHeight(36);
        tombolReset.setStyle(
                "-fx-background-color: #e2e8f0; "
                + "-fx-text-fill: #1e293b; "
                + "-fx-font-size: 14px; "
                + "-fx-background-radius: 5;"
        );

        labelPesan = new Label();
        labelPesan.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 12px;");

        Label labelTips = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        labelTips.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");

        GridPane formLogin = new GridPane();
        formLogin.setHgap(14);
        formLogin.setVgap(14);
        formLogin.setAlignment(Pos.CENTER);

        formLogin.add(labelUsername, 0, 0);
        formLogin.add(fieldUsername, 1, 0);
        formLogin.add(labelPassword, 0, 1);
        formLogin.add(fieldPassword, 1, 1);

        HBox barisTombol = new HBox(14, tombolMasuk, tombolReset);
        barisTombol.setAlignment(Pos.CENTER);

        Runnable aksiMasuk = () -> {
            String username = fieldUsername.getText().trim();
            String password = fieldPassword.getText();

            if (username.isEmpty() || password.isEmpty()) {
                labelPesan.setText("Username dan password harus diisi!");
            } else {
                labelPesan.setText("");
                bukaDashboard(username);
            }
        };

        Runnable aksiReset = () -> {
            fieldUsername.clear();
            fieldPassword.clear();
            labelPesan.setText("");
            fieldUsername.requestFocus();
        };

        tombolMasuk.setOnAction(event -> aksiMasuk.run());
        tombolReset.setOnAction(event -> aksiReset.run());

        VBox layoutLogin = new VBox(
                18,
                labelJudul,
                labelSubjudul,
                formLogin,
                barisTombol,
                labelPesan,
                labelTips
        );
        layoutLogin.setAlignment(Pos.CENTER);
        layoutLogin.setPadding(new Insets(36));
        layoutLogin.setStyle("-fx-background-color: #f8fafc;");

        layoutLogin.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                aksiMasuk.run();
                event.consume();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                aksiReset.run();
                event.consume();
            }
        });

        sceneLogin = new Scene(layoutLogin, 760, 540);
    }

    // =================================
    // MEMBUKA DASHBOARD DENGAN FXML
    // =================================

    private void bukaDashboard(String namaPetugas) {
        try {
            URL lokasiFXML = SMKN.class.getResource(
                    "/com/mycompany/smkn/DashboardView.fxml"
            );

            System.out.println("Lokasi FXML: " + lokasiFXML);

            if (lokasiFXML == null) {
                throw new IOException(
                        "DashboardView.fxml tidak ditemukan. "
                        + "Periksa lokasi file FXML."
                );
            }

            FXMLLoader loader = new FXMLLoader(lokasiFXML);
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(
                    perpusNovel,
                    namaPetugas,
                    this::kembaliKeLogin
            );

            sceneDashboard = new Scene(root, 1020, 700);

            stageUtama.setTitle("SMKN - Dashboard Utama");
            stageUtama.setScene(sceneDashboard);
            stageUtama.setResizable(true);
            stageUtama.centerOnScreen();

        } catch (Exception e) {
            DialogHelper.tampilkanError(
                    "Kesalahan Dashboard",
                    "Dashboard gagal dibuka.\nTerjadi kesalahan saat memuat FXML:\n"
                    + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    // =================================
    // KEMBALI KE LOGIN
    // =================================

    private void kembaliKeLogin() {
        perpusNovel.simpanDataKeFile();

        stageUtama.setTitle("SMKN - Login Petugas");
        stageUtama.setScene(sceneLogin);
        stageUtama.setResizable(false);
        stageUtama.setWidth(760);
        stageUtama.setHeight(540);
        stageUtama.centerOnScreen();

        fieldPassword.clear();
        labelPesan.setText("");
    }

    // =================================
    // MAIN
    // =================================

    public static void main(String[] args) {
        launch(args);
    }
}
