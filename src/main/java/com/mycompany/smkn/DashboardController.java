/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
/**
 *
 * @author Naila Salsa
 */
public class DashboardController {
    // Objek utama perpustakaan & callback logout
    private Perpustakaan perpusNovel;
    private Runnable onLogoutCallback;

    // Menyimpan novel yang sedang ditampilkan agar indeks ListView tetap akurat saat difilter
    private final List<Novel> novelTampil = new ArrayList<>();

    // ==============================
    // KOMPONEN HEADER & PANEL KIRI
    // ==============================

    @FXML private Label lblPetugasHeader;
    @FXML private Label lblNamaPerpus;
    @FXML private Label lblTotalNovelPanel;
    @FXML private Label lblTotalAnggotaPanel;

    // ==============================
    // KOMPONEN FORM NOVEL
    // ==============================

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

    // ==============================
    // KOMPONEN FORM ANGGOTA
    // ==============================

    @FXML private TextField tfNpm;
    @FXML private TextField tfNamaAnggota;

    @FXML private Label lblErrorNpm;
    @FXML private Label lblErrorNamaAnggota;
    @FXML private Label lblErrorSetuju;

    @FXML private CheckBox chkSetujuAturan;
    @FXML private Button btnTambahAnggota;
    @FXML private Button btnResetAnggota;
    @FXML private ListView<String> lvAnggota;

    // ==============================
    // KOMPONEN PEMINJAMAN DAN LOG
    // ==============================

    @FXML private TextField tfNpmPinjam;
    @FXML private ComboBox<String> cbPilihNovel;
    @FXML private TextArea taLogTransaksi;

    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    // ==============================
    // INITIALIZE
    // ==============================

    @FXML
    public void initialize() {
        cbGenre.setItems(FXCollections.observableArrayList(
                "Fiksi",
                "Fantasi",
                "Romansa",
                "Misteri",
                "Inspiratif",
                "Sejarah",
                "Petualangan",
                "Umum"
        ));

        rbNovelFisik.setSelected(true);
        aturFormJenisNovel();
        lblStatusBar.setText("Status: Dashboard siap digunakan");
    }

    // Menghubungkan data perpustakaan dengan Controller
    public void initData(
            Perpustakaan perpus,
            String namaPetugas,
            Runnable onLogout) {
        this.perpusNovel = perpus;
        this.onLogoutCallback = onLogout;

        if (namaPetugas != null && !namaPetugas.isBlank()) {
            if (lblPetugasHeader != null) {
                lblPetugasHeader.setText("Petugas: " + namaPetugas);
            }
            lblStatusBar.setText("Status: Siap digunakan | Petugas: " + namaPetugas);
        }

        refreshSemuaTampilan();
    }

    // ==============================
    // PEMILIHAN JENIS NOVEL
    // ==============================

    @FXML
    private void handlePilihJenisNovel(ActionEvent e) {
        aturFormJenisNovel();
    }

    private void aturFormJenisNovel() {
        tfDetail1.clear();
        tfDetail2.clear();

        if (rbNovelFisik.isSelected()) {
            lblDetail1.setText("Jumlah Halaman:");
            lblDetail2.setText("Kondisi:");
            tfDetail1.setPromptText("Contoh: 250");
            tfDetail2.setPromptText("Contoh: Baik");
        } else if (rbNovelDigital.isSelected()) {
            lblDetail1.setText("Format File:");
            lblDetail2.setText("Ukuran File (MB):");
            tfDetail1.setPromptText("Contoh: PDF");
            tfDetail2.setPromptText("Contoh: 5.5");
        } else {
            lblDetail1.setText("Durasi (Menit):");
            lblDetail2.setText("Narator:");
            tfDetail1.setPromptText("Contoh: 120");
            tfDetail2.setPromptText("Nama narator");
        }

        lblErrorDetail1.setText("");
        lblErrorDetail2.setText("");
        tfDetail1.setStyle("");
        tfDetail2.setStyle("");
    }

    // ==============================
    // EVENT HANDLING FORM NOVEL
    // ==============================

    @FXML
    private void handleAksiNovel(ActionEvent e) {
        Object sumber = e.getSource();

        if (sumber == btnTambahNovel) {
            prosesTambahNovel();
        } else if (sumber == btnResetNovel) {
            resetFormNovel();
            lblStatusBar.setText("Status: Form novel dibersihkan.");
        }
    }

    // Menambahkan novel
    private void prosesTambahNovel() {
        if (perpusNovel == null) {
            DialogHelper.tampilkanError(
                    "Kesalahan",
                    "Data perpustakaan belum terhubung."
            );
            return;
        }

        hapusErrorNovel();

        String judul = tfJudul.getText().trim();
        String penulis = tfPenulis.getText().trim();
        String genre = cbGenre.getValue();
        String tahunText = tfTahun.getText().trim();

        boolean valid = true;

        // Validasi judul
        if (judul.isEmpty()) {
            setErrorField(tfJudul, lblErrorJudul, "Judul tidak boleh kosong.");
            valid = false;
        } else if (judul.length() < 3) {
            setErrorField(tfJudul, lblErrorJudul, "Judul minimal terdiri dari 3 karakter.");
            valid = false;
        }

        // Validasi penulis
        if (penulis.isEmpty()) {
            setErrorField(tfPenulis, lblErrorPenulis, "Penulis tidak boleh kosong.");
            valid = false;
        }

        // Validasi genre
        if (genre == null || genre.trim().isEmpty()) {
            cbGenre.setStyle("-fx-border-color: #dc2626;");
            lblErrorGenre.setText("Silakan pilih genre.");
            valid = false;
        }

        // Validasi tahun
        int tahun = 0;
        try {
            tahun = Integer.parseInt(tahunText);
            if (tahun < 1 || tahun > 2026) {
                setErrorField(tfTahun, lblErrorTahun, "Tahun harus antara 1 sampai 2026.");
                valid = false;
            }
        } catch (NumberFormatException ex) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun harus berupa angka.");
            valid = false;
        }

        String detail1 = tfDetail1.getText().trim();
        String detail2 = tfDetail2.getText().trim();

        if (detail1.isEmpty()) {
            setErrorField(tfDetail1, lblErrorDetail1, "Data tidak boleh kosong.");
            valid = false;
        }

        if (detail2.isEmpty()) {
            setErrorField(tfDetail2, lblErrorDetail2, "Data tidak boleh kosong.");
            valid = false;
        }

        if (!valid) {
            lblStatusForm.setText("Periksa kembali data yang dimasukkan.");
            DialogHelper.tampilkanPeringatan(
                    "Validasi Input",
                    "Masih terdapat data yang belum benar."
            );
            return;
        }

        if (!chkKonfirmasiNovel.isSelected()) {
            DialogHelper.tampilkanPeringatan(
                    "Konfirmasi",
                    "Centang konfirmasi sebelum menyimpan novel."
            );
            return;
        }

        // Membuat objek berdasarkan jenis novel
        try {
            Novel novelBaru;

            if (rbNovelFisik.isSelected()) {
                int halaman = Integer.parseInt(detail1);
                if (halaman <= 0) {
                    throw new IllegalArgumentException("Jumlah halaman harus lebih dari 0.");
                }
                novelBaru = new NovelFisik(
                        judul,
                        penulis,
                        genre,
                        tahun,
                        halaman,
                        detail2
                );
            } else if (rbNovelDigital.isSelected()) {
                double ukuran = Double.parseDouble(detail2.replace(",", "."));
                if (ukuran <= 0) {
                    throw new IllegalArgumentException("Ukuran file harus lebih dari 0.");
                }
                novelBaru = new NovelDigital(
                        judul,
                        penulis,
                        genre,
                        tahun,
                        detail1,
                        ukuran
                );
            } else {
                int durasi = Integer.parseInt(detail1);
                if (durasi <= 0) {
                    throw new IllegalArgumentException("Durasi harus lebih dari 0.");
                }
                novelBaru = new NovelAudio(
                        judul,
                        penulis,
                        genre,
                        tahun,
                        durasi,
                        detail2
                );
            }

            perpusNovel.tambahNovel(novelBaru);
            perpusNovel.simpanDataKeFile();

            refreshSemuaTampilan();
            resetFormNovel();

            lblStatusBar.setText("Status: Novel \"" + judul + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanInformasi(
                    "Berhasil",
                    "Novel berhasil ditambahkan."
            );
        } catch (NumberFormatException ex) {
            DialogHelper.tampilkanError(
                    "Kesalahan Input",
                    "Jumlah halaman, durasi, atau ukuran file harus berupa angka."
            );
        } catch (Exception ex) {
            DialogHelper.tampilkanError(
                    "Gagal Menambahkan Novel",
                    ex.getMessage()
            );
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    // Menghapus pesan kesalahan
    private void hapusErrorNovel() {
        tfJudul.setStyle("");
        tfPenulis.setStyle("");
        cbGenre.setStyle("");
        tfTahun.setStyle("");
        tfDetail1.setStyle("");
        tfDetail2.setStyle("");

        lblErrorJudul.setText("");
        lblErrorPenulis.setText("");
        lblErrorGenre.setText("");
        lblErrorTahun.setText("");
        lblErrorDetail1.setText("");
        lblErrorDetail2.setText("");
    }

    // Reset form novel
    private void resetFormNovel() {
        tfJudul.clear();
        tfPenulis.clear();
        tfTahun.clear();
        tfDetail1.clear();
        tfDetail2.clear();

        cbGenre.setValue(null);
        chkKonfirmasiNovel.setSelected(false);

        hapusErrorNovel();
        lblStatusForm.setText("Form berhasil direset.");
    }

    // Event keyboard: tombol ENTER
    @FXML
    private void handleKeyFormNovel(KeyEvent e) {
        if (e.getCode() == KeyCode.ENTER) {
            prosesTambahNovel();
            e.consume();
        }
    }

    // ==============================
    // PENCARIAN NOVEL
    // ==============================

    @FXML
    private void handleLiveSearch(KeyEvent e) {
        tampilkanHasilPencarian();
        lblStatusBar.setText("Status: Filter aktif \"" + tfCariNovel.getText() + "\"");
    }

    private void tampilkanHasilPencarian() {
        if (perpusNovel == null) {
            return;
        }

        String kataKunci = tfCariNovel.getText().trim();
        novelTampil.clear();

        for (Novel novel : perpusNovel.getDaftarNovel()) {
            if (kataKunci.isEmpty()
                    || novel.getJudul().toLowerCase().contains(kataKunci.toLowerCase())
                    || novel.getPenulis().toLowerCase().contains(kataKunci.toLowerCase())) {
                novelTampil.add(novel);
            }
        }

        ArrayList<String> daftarTeks = new ArrayList<>();
        int no = 1;
        for (Novel novel : novelTampil) {
            String jenis = novel instanceof NovelFisik ? "Novel Fisik"
                    : novel instanceof NovelDigital ? "Novel Digital"
                    : novel instanceof NovelAudio ? "Novel Audio"
                    : "Novel";
            daftarTeks.add(no++ + ". [" + jenis + "] " + novel.getJudul()
                    + " | Penulis: " + novel.getPenulis()
                    + " | Tahun: " + novel.getTahunTerbit());
        }

        lvNovel.setItems(FXCollections.observableArrayList(daftarTeks));
    }

    // Event klik dua kali & klik kanan pada daftar novel
    @FXML
    private void handleKlikDaftarNovel(MouseEvent e) {
        int idx = lvNovel.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= novelTampil.size()) {
            return;
        }

        Novel novel = novelTampil.get(idx);

        if (e.getButton() == MouseButton.PRIMARY && e.getClickCount() == 2) {
            DialogHelper.tampilkanInformasi(
                    "Informasi Novel",
                    novel.getInfoTeks()
            );
        } else if (e.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Status: Klik kanan pada '%s' di koordinat (%.0f, %.0f).",
                    novel.getJudul(), e.getX(), e.getY()
            ));
        }
    }

    // Dialog pencarian judul
    @FXML
    private void handleCariJudul(ActionEvent e) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Novel",
                "Masukkan judul novel:"
        );

        hasil.ifPresent(judul -> {
            Novel novel = perpusNovel.cariNovel(judul.trim());
            if (novel != null) {
                DialogHelper.tampilkanInformasi(
                        "Novel Ditemukan",
                        novel.getInfoTeks()
                );
            } else {
                DialogHelper.tampilkanPeringatan(
                        "Tidak Ditemukan",
                        "Novel dengan judul tersebut tidak ditemukan."
                );
            }
        });
    }

    // Dialog pilihan informasi novel
    @FXML
    private void handleInfoNovel(ActionEvent e) {
        if (perpusNovel.getJumlahNovel() == 0) {
            DialogHelper.tampilkanPeringatan(
                    "Informasi",
                    "Belum ada novel yang terdaftar."
            );
            return;
        }

        List<String> pilihan = new ArrayList<>();
        for (Novel novel : perpusNovel.getDaftarNovel()) {
            pilihan.add(novel.getJudul());
        }

        Optional<String> hasil = DialogHelper.tampilkanPilihan(
                "Informasi Novel",
                "Pilih novel:",
                pilihan.toArray(new String[0])
        );

        hasil.ifPresent(judul -> {
            Novel novel = perpusNovel.cariNovel(judul);
            if (novel != null) {
                DialogHelper.tampilkanInformasi(
                        "Detail Novel",
                        novel.getInfoTeks()
                );
            }
        });
    }

    // ==============================
    // MANAJEMEN ANGGOTA
    // ==============================

    @FXML
    private void handleAksiAnggota(ActionEvent e) {
        Object sumber = e.getSource();

        if (sumber == btnResetAnggota) {
            resetFormAnggota();
            lblStatusBar.setText("Status: Form anggota dibersihkan.");
            return;
        }

        prosesTambahAnggota();
    }

    private void prosesTambahAnggota() {
        tfNpm.setStyle("");
        tfNamaAnggota.setStyle("");
        lblErrorNpm.setText("");
        lblErrorNamaAnggota.setText("");
        lblErrorSetuju.setText("");

        String npm = tfNpm.getText().trim();
        String nama = tfNamaAnggota.getText().trim();

        boolean valid = true;

        // Validasi NPM
        if (npm.isEmpty()) {
            setErrorField(tfNpm, lblErrorNpm, "NPM tidak boleh kosong.");
            valid = false;
        } else if (!npm.matches("\\d{10}")) {
            setErrorField(tfNpm, lblErrorNpm, "NPM harus terdiri dari 10 angka.");
            valid = false;
        }

        // Validasi nama
        if (nama.isEmpty()) {
            setErrorField(tfNamaAnggota, lblErrorNamaAnggota, "Nama tidak boleh kosong.");
            valid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaAnggota, lblErrorNamaAnggota, "Nama minimal 3 karakter.");
            valid = false;
        }

        // Validasi persetujuan
        if (!chkSetujuAturan.isSelected()) {
            lblErrorSetuju.setText("Persetujuan harus dicentang.");
            valid = false;
        }

        if (!valid) {
            DialogHelper.tampilkanPeringatan(
                    "Validasi Anggota",
                    "Periksa kembali data anggota."
            );
            return;
        }

        try {
            if (perpusNovel.getAnggota(npm) != null) {
                setErrorField(tfNpm, lblErrorNpm, "NPM sudah terdaftar.");
                DialogHelper.tampilkanPeringatan(
                        "NPM Duplikat",
                        "NPM tersebut sudah terdaftar."
                );
                return;
            }

            Anggota anggotaBaru = new Anggota(npm, nama);
            perpusNovel.tambahAnggota(anggotaBaru);
            perpusNovel.simpanDataKeFile();

            refreshSemuaTampilan();
            resetFormAnggota();

            lblStatusBar.setText("Status: Anggota baru terdaftar: " + nama + " (" + npm + ")");
            DialogHelper.tampilkanInformasi(
                    "Berhasil",
                    "Anggota berhasil didaftarkan."
            );
        } catch (Exception ex) {
            DialogHelper.tampilkanError(
                    "Kesalahan",
                    ex.getMessage()
            );
        }
    }

    private void resetFormAnggota() {
        tfNpm.clear();
        tfNamaAnggota.clear();
        chkSetujuAturan.setSelected(false);

        tfNpm.setStyle("");
        tfNamaAnggota.setStyle("");
        lblErrorNpm.setText("");
        lblErrorNamaAnggota.setText("");
        lblErrorSetuju.setText("");
    }

    // ==============================
    // PEMINJAMAN NOVEL
    // ==============================

    @FXML
    private void handleProsesPinjam(ActionEvent e) {
        String npm = tfNpmPinjam.getText().trim();

        if (npm.isEmpty()) {
            DialogHelper.tampilkanPeringatan(
                    "Validasi",
                    "NPM anggota harus diisi."
            );
            return;
        }

        Anggota anggota = perpusNovel.getAnggota(npm);
        if (anggota == null) {
            DialogHelper.tampilkanError(
                    "Anggota Tidak Ditemukan",
                    "NPM tersebut belum terdaftar."
            );
            return;
        }

        int index = cbPilihNovel.getSelectionModel().getSelectedIndex();
        if (index < 0 || index >= perpusNovel.getJumlahNovel()) {
            DialogHelper.tampilkanPeringatan(
                    "Validasi",
                    "Silakan pilih novel yang akan dipinjam."
            );
            return;
        }

        Novel novel = perpusNovel.getNovelInt(index);

        boolean konfirmasi = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Peminjaman",
                "Apakah Anda yakin ingin meminjam novel " + novel.getJudul() + "?"
        );

        if (!konfirmasi) {
            return;
        }

        try {
            TransaksiPeminjaman transaksi = new TransaksiPeminjaman();
            String hasil = transaksi.prosesPinjamGUI(anggota, novel);

            if (hasil.startsWith("Peminjaman gagal:")) {
                DialogHelper.tampilkanError(
                        "Peminjaman Gagal",
                        hasil
                );
            } else {
                perpusNovel.simpanDataKeFile();
                taLogTransaksi.setText(perpusNovel.bacaLogTransaksiTeks());
                refreshSemuaTampilan();

                lblStatusBar.setText("Status: Transaksi peminjaman dicatat untuk " + anggota.getNama() + ".");
                DialogHelper.tampilkanInformasi(
                        "Peminjaman Berhasil",
                        hasil
                );
            }
        } catch (Exception ex) {
            DialogHelper.tampilkanError(
                    "Kesalahan Transaksi",
                    ex.getMessage()
            );
        }
    }

    // Memuat log transaksi
    @FXML
    private void handleMuatLog(ActionEvent e) {
        taLogTransaksi.setText(perpusNovel.bacaLogTransaksiTeks());
        lblStatusBar.setText("Status: Log transaksi berhasil dimuat ulang.");
    }

    // ==============================
    // SIMPAN DATA & MUAT ULANG
    // ==============================

    @FXML
    private void handleSimpanData(ActionEvent e) {
        if (perpusNovel == null) {
            return;
        }

        perpusNovel.simpanDataKeFile();
        lblStatusBar.setText("Status: Data berhasil disimpan.");
        DialogHelper.tampilkanInformasi(
                "Simpan Data",
                "Proses penyimpanan data telah dijalankan."
        );
    }

    @FXML
    private void handleMuatUlang(ActionEvent e) {
        refreshSemuaTampilan();
        lblStatusBar.setText("Status: Daftar novel & anggota diperbarui.");
    }

    // ==============================
    // REFRESH TAMPILAN
    // ==============================

    private void refreshSemuaTampilan() {
        if (perpusNovel == null) {
            return;
        }

        tampilkanHasilPencarian();

        ArrayList<String> daftarAnggota = new ArrayList<>();
        for (Anggota anggota : perpusNovel.getDaftarAnggota()) {
            daftarAnggota.add(anggota.getNpm() + " - " + anggota.getNama());
        }
        lvAnggota.setItems(FXCollections.observableArrayList(daftarAnggota));

        ArrayList<String> daftarNovel = new ArrayList<>();
        for (Novel novel : perpusNovel.getDaftarNovel()) {
            daftarNovel.add(novel.getJudul() + " [" + novel.getGenre() + "]");
        }
        cbPilihNovel.setItems(FXCollections.observableArrayList(daftarNovel));

        if (lblNamaPerpus != null) {
            lblNamaPerpus.setText("Nama: Koleksi Novel Lavender");
        }
        if (lblTotalNovelPanel != null) {
            lblTotalNovelPanel.setText("Total Novel : " + perpusNovel.getJumlahNovel());
        }
        if (lblTotalAnggotaPanel != null) {
            lblTotalAnggotaPanel.setText("Total Anggota : " + perpusNovel.getJumlahAnggota());
        }

        lblStatistik.setText(
                "Novel: " + perpusNovel.getJumlahNovel()
                + " | Anggota: " + perpusNovel.getJumlahAnggota()
        );

        taLogTransaksi.setText(perpusNovel.bacaLogTransaksiTeks());
    }

    // Logout
    public void handleLogout() {
        boolean konfirmasi = DialogHelper.tampilkanKonfirmasi(
                "Keluar",
                "Apakah Anda yakin ingin keluar dari dashboard?"
        );

        if (konfirmasi && onLogoutCallback != null) {
            onLogoutCallback.run();
        }
    }
}
