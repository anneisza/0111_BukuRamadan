### Pertemuan 9 (5 – 12 November 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Dokumentasi & Perancangan | `7a7d596` | Menyusun dokumen SRS BukuRamadan (Software Requirement Specification). |

### Pertemuan 10 (12 – 19 November 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Inisialisasi Project | `7040c21` | Setup project Android Studio dari template Jetpack Compose, penyesuaian nama project, package, dan minimum SDK. |
| Konfigurasi Library | `f4344ab` | Penambahan library Retrofit, OkHttp, DataStore, dan Coil di `libs.versions.toml` dan `build.gradle.kts`. |
| Konfigurasi Permission & Network | `e5591a9` | Penambahan izin INTERNET dan CAMERA di AndroidManifest, serta penggunaan cleartext traffic untuk development lokal. |
| Resource Dasar | `f4a2663` | Pembuatan `strings.xml` untuk menampung label, judul layar, dan pesan error agar rapi dan mudah digunakan ulang. |

### Pertemuan 11 (19 – 26 November 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Model & DTO | `1e66fff` | Membuat model `User` dan DTO autentikasi (Register, Login, AuthResponse) untuk menampung data dari API. |

### Pertemuan 12 (26 November – 3 Desember 2026)
- Penyesuaian desain endpoint API pada dokumen SRS dan sinkronisasi struktur respons dengan pembaruan backend (ORM Sequelize).

### Pertemuan 13 (3 – 10 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Restrukturisasi Project & Konfigurasi Gradle | `2a7301b` – `60d5726` | Menyesuaikan struktur package/folder terbaru, menghapus file lama, mengganti Gson ke Kotlinx Serialization, serta menambahkan dependensi Navigation, ViewModel, dan Coil. |
| Tema, Resource & Aset Visual | `c6b39cc` – `9328a94` | Menambahkan izin akses jaringan, mengatur tema warna, `dimens.xml`, `strings.xml`, serta mengimpor aset logo dan ikon aplikasi. |
| Layer Network & Repository Autentikasi | `2609305` – `2303304` | Membuat DTO autentikasi (`RegisterRequest`, `UserData`, `RegisterResponse`), endpoint `ServiceApiAuth`, helper `HasilApi` untuk penanganan error API, dan `RepositoryAuth`. |
| Dependency Injection & Konfigurasi Aplikasi | `47e4d00` – `4a2684d` | Membuat `ContainerApp` untuk konfigurasi OkHttp & Retrofit, inisialisasi `AplikasiBukuRamadan`, dan mendaftarkannya ke `AndroidManifest.xml`. |
| Validasi & ViewModel Register | `27bb97a` – `7499b71` | Membuat logika validasi input autentikasi, membangun `RegisterViewModel`, dan mendaftarkannya ke `PenyediaViewModel`. |
| Komponen UI & Halaman Register | `b982aec` – `d80b4be` | Membuat komponen reusable `KolomTeks` (dengan mode sandi), `DialogValidasi`, dan membangun antarmuka `HalamanRegister`. |
| Konfigurasi Navigasi | `1803de0` – `f8c1589` | Membuat interface dan objek destinasi registrasi, menyusun `PetaNavigasi`, dan menghubungkannya sebagai rute awal di `MainActivity`. |

### Pertemuan 14 (10 – 17 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Fitur Login & Kerangka Navigasi Utama | `ae711a3` – `093644c` | Membangun halaman Login, mengatur pembaruan logo aplikasi, serta menyusun kerangka UI utama (Top Bar, Bottom Bar, dan alur navigasi antar menu). |
| Fitur Amalan & Tilawah | `3e6f07e` – `9b39ddc` | Mengimplementasikan fitur pencatatan, daftar riwayat, detail, dan pengelolaan data amalan harian serta tilawah Al-Qur'an. |
| Fitur Puasa, Salat & Ceramah | `5744cd9` | Membangun fitur pencatatan ibadah puasa harian, salat wajib (termasuk rawatib), salat sunah, serta catatan ceramah. |
| Fitur Beranda, Profil & Rekap Laporan | `889e628` – `88d4c6e` | Membuat halaman Beranda (ringkasan harian & capaian ibadah), halaman Profil, serta fitur pratinjau, ekspor PDF, bagikan laporan, hapus foto orang tua, multi-surah tilawah, dan penyempurnaan validasi form. |

### Pertemuan 15 (17 – 24 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Perbaikan Format PDF Laporan | `ec3cf28` | Memperbaiki tata letak dan format tampilan pada file ekspor PDF laporan Ramadan. |

### Pertemuan 16 (24 – 31 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Tautan Foto Bukti di PDF | `0110284` | Menambahkan tautan (link) foto bukti ibadah langsung pada dokumen PDF laporan. |
| Perbaikan Kerapian Kode | `42a78b6` | Melakukan pembersihan (*refactoring*) dan merapikan struktur kode aplikasi. |
