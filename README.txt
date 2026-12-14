# SMKN — Sistem Manajemen Koleksi Novel

Aplikasi desktop berbasis **JavaFX** dengan arsitektur **Model-View-Controller (MVC)** untuk mengelola koleksi novel (Novel Fisik, Novel Digital, dan Novel Audio), pendaftaran anggota, peminjaman dan log transaksi, serta penyimpanan data persisten (`.dat` dan `.txt`).

## Gambaran Aplikasi
- **Login Petugas (`SMKN.java`)**: Autentikasi awal petugas sebelum masuk ke halaman utama.
- **Dashboard Utama (`DashboardView.fxml` & `DashboardController.java`)**:
  - **Manajemen Novel**: Tambah novel baru sesuai jenis (`NovelFisik`, `NovelDigital`, `NovelAudio`), validasi input, pencarian langsung (*live search*), dan lihat detail novel.
  - **Manajemen Anggota**: Pendaftaran anggota baru (NPM & nama) serta daftar anggota.
  - **Peminjaman dan Log**: Proses peminjaman novel berdasarkan NPM anggota dan pemuatan log transaksi.
- **Persistensi Data**: Menyimpan dan memuat data koleksi/anggota ke berkas `.dat` serta mencatat log transaksi ke berkas `.txt`.

## Arsitektur Paket MVC
Struktur utama proyek disusun berdasarkan peran agar terpisah dan mudah dirawat:

- `com.mycompany.smkn`: Kelas utama aplikasi (`SMKN.java`, `Launcher.java`) dan exception domain (`KoleksiTidakDitemukanException.java`).
- `com.mycompany.smkn.model`: Kelas domain & logika bisnis (`Perpustakaan.java`, `Novel.java`, `NovelFisik.java`, `NovelDigital.java`, `NovelAudio.java`, `Anggota.java`, `TransaksiPeminjaman.java`, `RuangBaca.java`, serta interface terkait). Bebas dari dependensi `javafx.*`.
- `com.mycompany.smkn.view`: Komponen bantuan tampilan/dialog (`DialogHelper.java`).
- `com.mycompany.smkn.controller`: Pengendali antarmuka (`DashboardController.java`, `LoginController.java`).
- `src/main/resources/fxml`: Berkas tata letak antarmuka (`DashboardView.fxml`, `LoginView.fxml`).
- `src/test/java` (*Test Packages*): Kelas pengujian unit/integrasi lapisan model (misalnya `ModelTest.java`).

## Prasyarat Sistem
- **JDK** (Java Development Kit versi 17 atau 21 sesuai konfigurasi proyek).
- **JavaFX SDK** (atau dependensi JavaFX pada proyek Maven/NetBeans).
- **Apache NetBeans** (atau IDE Java / Maven).

## Cara Menjalankan Aplikasi
1. Buka proyek **SMKN** di NetBeans.
2. Pastikan konfigurasi JavaFX dan *VM options* (jika diperlukan pada environment-mu) sudah sesuai.
3. Klik kanan proyek **SMKN** → pilih **Clean and Build**, lalu **Run** (menjalankan `SMKN` atau `Launcher`).
4. Login pada halaman awal untuk membuka dashboard.

## Cara Menjalankan Pengujian
- Jalankan kelas pengujian lapisan model (seperti `ModelTest.java`) tanpa membuka GUI dengan mengaktifkan *assertion* menggunakan opsi VM `-ea` (`-enableassertions`).
- Lakukan juga pengujian UI secara manual (Black-Box Testing) pada form login, tambah novel, daftar anggota, peminjaman, simpan/muat data, dan logout.