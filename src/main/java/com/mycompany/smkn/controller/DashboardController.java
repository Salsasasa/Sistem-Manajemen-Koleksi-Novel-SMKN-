/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.controller;

import com.mycompany.smkn.model.*;
import com.mycompany.smkn.view.DialogHelper;
import java.time.Year;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.*;
/**
 *
 * @author Naila Salsa
 */
public class DashboardController {
    private Perpustakaan perpusNovel;
    private Runnable onLogoutCallback;
    private final List<Novel> novelTampil = new ArrayList<>();

    @FXML private Label lblPetugasHeader;
    @FXML private Label lblNamaPerpus;
    @FXML private Label lblTotalNovelPanel;
    @FXML private Label lblTotalAnggotaPanel;

    @FXML private RadioButton rbNovelFisik;
    @FXML private RadioButton rbNovelDigital;
    @FXML private RadioButton rbNovelAudio;

    @FXML private TextField tfJudul;
    @FXML private TextField tfPenulis;
    @FXML private ComboBox<String> cbGenre;
    @FXML private TextField tfTahun;

    @FXML private Label lblErrorJudul;
    @FXML private Label lblErrorPenulis;
    @FXML private Label lblErrorGenre;
    @FXML private Label lblErrorTahun;

    @FXML private Label lblDetail1;
    @FXML private Label lblDetail2;
    @FXML private TextField tfDetail1;
    @FXML private TextField tfDetail2;

    @FXML private Label lblErrorDetail1;
    @FXML private Label lblErrorDetail2;

    @FXML private CheckBox chkKonfirmasiNovel;
    @FXML private Label lblStatusForm;

    @FXML private Button btnTambahNovel;
    @FXML private Button btnResetNovel;

    @FXML private TextField tfCariNovel;
    @FXML private ListView<String> lvNovel;

    @FXML private TextField tfNpm;
    @FXML private TextField tfNamaAnggota;

    @FXML private Label lblErrorNpm;
    @FXML private Label lblErrorNamaAnggota;
    @FXML private Label lblErrorSetuju;

    @FXML private CheckBox chkSetujuAturan;
    @FXML private Button btnTambahAnggota;
    @FXML private Button btnResetAnggota;
    @FXML private ListView<String> lvAnggota;

    @FXML private TextField tfNpmPinjam;
    @FXML private ComboBox<String> cbPilihNovel;
    @FXML private TextArea taLogTransaksi;

    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML
    public void initialize() {
        if (cbGenre != null) {
            cbGenre.setItems(FXCollections.observableArrayList(
                    "Romance", "Fantasy", "Horror", "Comedy", "Action",
                    "Mystery", "Science Fiction", "Drama", "Adventure", "Thriller"
            ));
        }

        if (rbNovelFisik != null) {
            rbNovelFisik.setSelected(true);
        }

        aturFormBerdasarkanJenis();
    }

    public void initData(Perpustakaan perpus, String namaPetugas, Runnable onLogout) {
        this.perpusNovel = perpus;
        this.onLogoutCallback = onLogout;

        if (lblPetugasHeader != null) {
            lblPetugasHeader.setText("Petugas: " + namaPetugas);
        }

        perbaruiSemuaData();
        setStatus("Status: Siap");
    }

    @FXML
    private void handlePilihJenisNovel(ActionEvent event) {
        aturFormBerdasarkanJenis();
    }

    private void aturFormBerdasarkanJenis() {
        if (tfDetail1 == null || tfDetail2 == null) {
            return;
        }

        if (rbNovelFisik != null && rbNovelFisik.isSelected()) {
            lblDetail1.setText("Jumlah Halaman:");
            lblDetail2.setText("Kondisi:");
            tfDetail1.setPromptText("Contoh: 250");
            tfDetail2.setPromptText("Contoh: Baik");
        } else if (rbNovelDigital != null && rbNovelDigital.isSelected()) {
            lblDetail1.setText("Format File:");
            lblDetail2.setText("Ukuran File (MB):");
            tfDetail1.setPromptText("Contoh: PDF, EPUB");
            tfDetail2.setPromptText("Contoh: 5.5");
        } else if (rbNovelAudio != null && rbNovelAudio.isSelected()) {
            lblDetail1.setText("Durasi (Menit):");
            lblDetail2.setText("Narator:");
            tfDetail1.setPromptText("Contoh: 300");
            tfDetail2.setPromptText("Contoh: Narator SMKN");
        }
    }

    @FXML
    private void handleAksiNovel(ActionEvent event) {
        Object sumber = event.getSource();
        if (sumber == btnResetNovel) {
            resetFormNovel();
            setStatus("Status: Form novel direset.");
        } else {
            tambahNovelBaru();
        }
    }

    @FXML
    private void handleKeyFormNovel(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            tambahNovelBaru();
            event.consume();
        }
    }

    private boolean validasiFormNovel() {
        boolean valid = true;
        resetErrorNovel();

        String judul = tfJudul.getText().trim();
        String penulis = tfPenulis.getText().trim();
        String genre = cbGenre.getValue();
        String tahunText = tfTahun.getText().trim();

        if (judul.isEmpty()) {
            setErrorField(tfJudul, lblErrorJudul, "Judul novel wajib diisi.");
            valid = false;
        }

        if (penulis.isEmpty()) {
            setErrorField(tfPenulis, lblErrorPenulis, "Nama penulis wajib diisi.");
            valid = false;
        }

        if (genre == null || genre.isEmpty()) {
            setErrorLabel(lblErrorGenre, "Genre novel wajib dipilih.");
            valid = false;
        }

        try {
            int tahun = Integer.parseInt(tahunText);
            int tahunSekarang = Year.now().getValue();
            if (tahun < 1 || tahun > tahunSekarang) {
                setErrorField(tfTahun, lblErrorTahun,
                        "Tahun harus antara 1 sampai " + tahunSekarang + ".");
                valid = false;
            }
        } catch (NumberFormatException e) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun harus berupa angka.");
            valid = false;
        }

        if (tfDetail1.getText().trim().isEmpty()) {
            setErrorField(tfDetail1, lblErrorDetail1, "Detail pertama wajib diisi.");
            valid = false;
        }

        if (tfDetail2.getText().trim().isEmpty()) {
            setErrorField(tfDetail2, lblErrorDetail2, "Detail kedua wajib diisi.");
            valid = false;
        }

        if (!chkKonfirmasiNovel.isSelected()) {
            setErrorLabel(lblStatusForm, "Centang konfirmasi terlebih dahulu.");
            valid = false;
        }

        return valid;
    }

    private void resetErrorNovel() {
        hapusErrorField(tfJudul, lblErrorJudul);
        hapusErrorField(tfPenulis, lblErrorPenulis);
        hapusErrorField(tfTahun, lblErrorTahun);
        hapusErrorField(tfDetail1, lblErrorDetail1);
        hapusErrorField(tfDetail2, lblErrorDetail2);
        setErrorLabel(lblErrorGenre, "");
        setErrorLabel(lblStatusForm, "");
    }

    private void setErrorField(TextField field, Label label, String pesan) {
        if (field != null) {
            field.setStyle("-fx-border-color: red;");
        }
        setErrorLabel(label, pesan);
    }

    private void hapusErrorField(TextField field, Label label) {
        if (field != null) {
            field.setStyle("");
        }
        setErrorLabel(label, "");
    }

    private void setErrorLabel(Label label, String pesan) {
        if (label != null) {
            label.setText(pesan);
        }
    }

    private void tambahNovelBaru() {
        if (perpusNovel == null) {
            DialogHelper.tampilkanError("Kesalahan", "Data perpustakaan belum tersedia.");
            return;
        }

        if (!validasiFormNovel()) {
            return;
        }

        String judul = tfJudul.getText().trim();
        String penulis = tfPenulis.getText().trim();
        String genre = cbGenre.getValue();
        int tahun = Integer.parseInt(tfTahun.getText().trim());
        String detail1 = tfDetail1.getText().trim();
        String detail2 = tfDetail2.getText().trim();

        Novel novelBaru;

        try {
            if (rbNovelFisik != null && rbNovelFisik.isSelected()) {
                int halaman = Integer.parseInt(detail1);
                if (halaman <= 0) {
                    setErrorField(tfDetail1, lblErrorDetail1, "Jumlah halaman harus lebih dari 0.");
                    return;
                }
                novelBaru = new NovelFisik(judul, penulis, genre, tahun, halaman, detail2);
            } else if (rbNovelDigital != null && rbNovelDigital.isSelected()) {
                double ukuran = Double.parseDouble(detail2.replace(",", "."));
                if (ukuran <= 0) {
                    setErrorField(tfDetail2, lblErrorDetail2, "Ukuran file harus lebih dari 0.");
                    return;
                }
                novelBaru = new NovelDigital(judul, penulis, genre, tahun, detail1, ukuran);
            } else {
                int durasi = Integer.parseInt(detail1);
                if (durasi <= 0) {
                    setErrorField(tfDetail1, lblErrorDetail1, "Durasi harus lebih dari 0.");
                    return;
                }
                novelBaru = new NovelAudio(judul, penulis, genre, tahun, durasi, detail2);
            }
        } catch (NumberFormatException e) {
            setErrorField(tfDetail1, lblErrorDetail1, "Pastikan input angka sudah benar.");
            return;
        } catch (Exception e) {
            DialogHelper.tampilkanError("Data Novel Tidak Valid", e.getMessage());
            return;
        }

        perpusNovel.tambahNovel(novelBaru);
        perpusNovel.simpanDataKeFile();

        DialogHelper.tampilkanInformasi("Berhasil", "Novel berhasil ditambahkan.");
        setStatus("Status: Novel \"" + judul + "\" ditambahkan.");

        resetFormNovel();
        perbaruiSemuaData();
    }

    private void resetFormNovel() {
        tfJudul.clear();
        tfPenulis.clear();
        cbGenre.setValue(null);
        tfTahun.clear();
        tfDetail1.clear();
        tfDetail2.clear();
        chkKonfirmasiNovel.setSelected(false);

        if (rbNovelFisik != null) {
            rbNovelFisik.setSelected(true);
        }

        aturFormBerdasarkanJenis();
        resetErrorNovel();
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        tampilkanHasilPencarianNovel();
    }

    private void tampilkanHasilPencarianNovel() {
        if (perpusNovel == null || lvNovel == null) {
            return;
        }

        String kataKunci = tfCariNovel != null ? tfCariNovel.getText().trim().toLowerCase() : "";
        novelTampil.clear();

        for (Novel novel : perpusNovel.getDaftarNovel()) {
            if (kataKunci.isEmpty()
                    || novel.getJudul().toLowerCase().contains(kataKunci)
                    || novel.getPenulis().toLowerCase().contains(kataKunci)) {
                novelTampil.add(novel);
            }
        }

        lvNovel.getItems().clear();
        for (Novel novel : novelTampil) {
            lvNovel.getItems().add(novel.getInfoTeks());
        }
    }

    @FXML
    private void handleKlikDaftarNovel(MouseEvent event) {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            tampilkanNovelTerpilih();
        }
    }

    @FXML
    private void handleInfoNovel(ActionEvent event) {
        tampilkanNovelTerpilih();
    }

    private void tampilkanNovelTerpilih() {
        int index = lvNovel != null ? lvNovel.getSelectionModel().getSelectedIndex() : -1;
        if (index >= 0 && index < novelTampil.size()) {
            Novel novel = novelTampil.get(index);
            DialogHelper.tampilkanInformasi("Detail Novel", novel.getInfoTeks());
        } else {
            DialogHelper.tampilkanPeringatan("Info Novel", "Pilih salah satu novel pada daftar terlebih dahulu.");
        }
    }

    @FXML
    private void handleCariJudul(ActionEvent event) {
        if (perpusNovel == null) {
            return;
        }

        Optional<String> hasilInput = DialogHelper.tampilkanInputTeks(
                "Cari Judul Novel", "Masukkan judul novel:");
        if (hasilInput.isEmpty() || hasilInput.get().trim().isEmpty()) {
            return;
        }

        Novel hasil = perpusNovel.cariNovel(hasilInput.get().trim());
        if (hasil != null) {
            DialogHelper.tampilkanInformasi("Novel Ditemukan", hasil.getInfoTeks());
        } else {
            DialogHelper.tampilkanInformasi("Pencarian", "Novel tidak ditemukan.");
        }
    }

    @FXML
    private void handleAksiAnggota(ActionEvent event) {
        Object sumber = event.getSource();
        if (sumber == btnResetAnggota) {
            resetFormAnggota();
            setStatus("Status: Form anggota direset.");
        } else {
            tambahAnggotaBaru();
        }
    }

    private boolean validasiFormAnggota() {
        boolean valid = true;
        setErrorLabel(lblErrorNpm, "");
        setErrorLabel(lblErrorNamaAnggota, "");
        setErrorLabel(lblErrorSetuju, "");

        String npm = tfNpm.getText().trim();
        String nama = tfNamaAnggota.getText().trim();

        if (!npm.matches("\\d{10}")) {
            setErrorLabel(lblErrorNpm, "NPM harus terdiri dari 10 angka.");
            valid = false;
        }

        if (nama.isEmpty()) {
            setErrorLabel(lblErrorNamaAnggota, "Nama anggota wajib diisi.");
            valid = false;
        }

        if (!chkSetujuAturan.isSelected()) {
            setErrorLabel(lblErrorSetuju, "Persetujuan wajib dicentang.");
            valid = false;
        }

        return valid;
    }

    private void tambahAnggotaBaru() {
        if (perpusNovel == null) {
            DialogHelper.tampilkanError("Kesalahan", "Data perpustakaan belum tersedia.");
            return;
        }

        if (!validasiFormAnggota()) {
            return;
        }

        String npm = tfNpm.getText().trim();
        String nama = tfNamaAnggota.getText().trim();

        if (perpusNovel.getAnggota(npm) != null) {
            setErrorLabel(lblErrorNpm, "NPM sudah terdaftar.");
            return;
        }

        perpusNovel.tambahAnggota(new Anggota(npm, nama));
        perpusNovel.simpanDataKeFile();

        DialogHelper.tampilkanInformasi("Berhasil", "Anggota berhasil ditambahkan.");
        setStatus("Status: Anggota " + nama + " terdaftar.");

        resetFormAnggota();
        perbaruiSemuaData();
    }

    private void resetFormAnggota() {
        tfNpm.clear();
        tfNamaAnggota.clear();
        chkSetujuAturan.setSelected(false);
        setErrorLabel(lblErrorNpm, "");
        setErrorLabel(lblErrorNamaAnggota, "");
        setErrorLabel(lblErrorSetuju, "");
    }

    @FXML
    private void handleProsesPinjam(ActionEvent event) {
        if (perpusNovel == null) {
            DialogHelper.tampilkanError("Kesalahan", "Data perpustakaan belum tersedia.");
            return;
        }

        String npm = tfNpmPinjam.getText().trim();
        if (npm.isEmpty()) {
            DialogHelper.tampilkanError("Validasi", "Masukkan NPM anggota.");
            return;
        }

        Anggota anggota = perpusNovel.getAnggota(npm);
        if (anggota == null) {
            DialogHelper.tampilkanError("Validasi", "Anggota tidak ditemukan.");
            return;
        }

        int idxNovel = cbPilihNovel != null ? cbPilihNovel.getSelectionModel().getSelectedIndex() : -1;
        List<Novel> daftarNovel = perpusNovel.getDaftarNovel();
        if (idxNovel < 0 || idxNovel >= daftarNovel.size()) {
            DialogHelper.tampilkanError("Validasi", "Pilih novel yang akan dipinjam.");
            return;
        }

        Novel novelDipilih = daftarNovel.get(idxNovel);
        TransaksiPeminjaman transaksi = new TransaksiPeminjaman();
        String hasil = transaksi.prosesPinjamGUI(anggota, novelDipilih);
        perpusNovel.simpanDataKeFile();

        DialogHelper.tampilkanInformasi("Informasi Peminjaman", hasil);
        setStatus("Status: Peminjaman diproses untuk NPM " + npm + ".");

        perbaruiSemuaData();
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        muatLogTransaksi();
        setStatus("Status: Log transaksi dimuat.");
    }

    private void muatLogTransaksi() {
        if (perpusNovel == null || taLogTransaksi == null) {
            return;
        }
        taLogTransaksi.setText(perpusNovel.bacaLogTransaksiTeks());
    }

    @FXML
    private void handleSimpanData(ActionEvent event) {
        if (perpusNovel == null) {
            DialogHelper.tampilkanError("Kesalahan", "Data perpustakaan belum tersedia.");
            return;
        }

        perpusNovel.simpanDataKeFile();
        DialogHelper.tampilkanInformasi("Berhasil", "Data berhasil disimpan.");
        setStatus("Status: Data disimpan ke file.");
    }

    @FXML
    private void handleMuatUlang(ActionEvent event) {
        perpusNovel.muatDataDariFile();
        perbaruiSemuaData();
        DialogHelper.tampilkanInformasi("Berhasil", "Data berhasil diperbarui.");
        setStatus("Status: Daftar diperbarui.");
    }

    private void perbaruiSemuaData() {
        if (perpusNovel == null) {
            return;
        }

        int jumlahNovel = perpusNovel.getJumlahNovel();
        int jumlahAnggota = perpusNovel.getJumlahAnggota();

        if (lblNamaPerpus != null) {
            lblNamaPerpus.setText("Nama: " + perpusNovel.getNamaPerpustakaan());
        }
        if (lblTotalNovelPanel != null) {
            lblTotalNovelPanel.setText("Total Novel : " + jumlahNovel);
        }
        if (lblTotalAnggotaPanel != null) {
            lblTotalAnggotaPanel.setText("Total Anggota : " + jumlahAnggota);
        }
        if (lblStatistik != null) {
            lblStatistik.setText("Novel: " + jumlahNovel + " | Anggota: " + jumlahAnggota);
        }

        if (cbPilihNovel != null) {
            List<String> opsiNovel = new ArrayList<>();
            for (Novel n : perpusNovel.getDaftarNovel()) {
                opsiNovel.add(n.getJudul() + " (" + n.getPenulis() + ")");
            }
            cbPilihNovel.setItems(FXCollections.observableArrayList(opsiNovel));
        }

        tampilkanHasilPencarianNovel();
        tampilkanSemuaAnggota();
        muatLogTransaksi();
    }

    private void tampilkanSemuaAnggota() {
        if (perpusNovel == null || lvAnggota == null) {
            return;
        }

        lvAnggota.getItems().clear();
        for (Anggota anggota : perpusNovel.getDaftarAnggota()) {
            lvAnggota.getItems().add(anggota.getNpm() + " — " + anggota.getNama());
        }
    }

    private void setStatus(String teks) {
        if (lblStatusBar != null) {
            lblStatusBar.setText(teks);
        }
    }

    @FXML
    public void handleLogout() {
        if (onLogoutCallback != null) {
            onLogoutCallback.run();
        }
    }
}
