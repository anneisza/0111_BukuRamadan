## Progress Mingguan (Pertemuan 9-16)

### Pertemuan 9 (11 - 17 November 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Dokumentasi & Perancangan | `7a7d596` | Menyusun dokumen SRS BukuRamadan (Software Requirement Specification). |

### Pertemuan 10 (18 November 2026 - 24 November 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Inisialisasi Project | `7040c21` | Setup project Android Studio dari template Jetpack Compose, penyesuaian nama project, package, dan minimum SDK. |
| Konfigurasi Library | `f4344ab` | Penambahan library Retrofit, OkHttp, DataStore, dan Coil di `libs.versions.toml` dan `build.gradle.kts`. |
| Konfigurasi Permission & Network | `e5591a9` | Penambahan izin INTERNET dan CAMERA di AndroidManifest, serta penggunaan cleartext traffic untuk development lokal. |
| Resource Dasar | `f4a2663` | Pembuatan `strings.xml` untuk menampung label, judul layar, dan pesan error agar rapi dan mudah digunakan ulang. |

### Pertemuan 11 (25 November 2026 - 1 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Model & DTO | `1e66fff` | Membuat model `User` dan DTO autentikasi (Register, Login, AuthResponse) untuk menampung data dari API. |

### Pertemuan 12 (2 - 8 Desember 2026)
- Penyesuaian desain endpoint API pada dokumen SRS dan sinkronisasi struktur respons dengan pembaruan backend (ORM Sequelize).

### Pertemuan 13 (9 - 15 Desember 2026)

| Nama Pekerjaan | Hash Commit | Deskripsi |
| :--- | :--- | :--- |
| Restrukturisasi Project & Konfigurasi Gradle | `2a7301b` – `60d5726` | Menyesuaikan struktur package/folder terbaru, menghapus file lama, mengganti Gson ke Kotlinx Serialization, serta menambahkan dependensi Navigation, ViewModel, dan Coil. |
| Tema, Resource & Aset Visual | `c6b39cc` – `9328a94` | Menambahkan izin akses jaringan, mengatur tema warna, `dimens.xml`, `strings.xml`, serta mengimpor aset logo dan ikon aplikasi. |
| Layer Network & Repository Autentikasi | `2609305` – `2303304` | Membuat DTO autentikasi (`RegisterRequest`, `UserData`, `RegisterResponse`), endpoint `ServiceApiAuth`, helper `HasilApi` untuk penanganan error API, dan `RepositoryAuth`. |
| Dependency Injection & Konfigurasi Aplikasi | `47e4d00` – `4a2684d` | Membuat `ContainerApp` untuk konfigurasi OkHttp & Retrofit, inisialisasi `AplikasiBukuRamadan`, dan mendaftarkannya ke `AndroidManifest.xml`. |
| Validasi & ViewModel Register | `27bb97a` – `7499b71` | Membuat logika validasi input autentikasi, membangun `RegisterViewModel`, dan mendaftarkannya ke `PenyediaViewModel`. |
| Komponen UI & Halaman Register | `b982aec` – `d80b4be` | Membuat komponen reusable `KolomTeks` (dengan mode sandi), `DialogValidasi`, dan membangun antarmuka `HalamanRegister`. |
| Konfigurasi Navigasi | `1803de0` – `f8c1589` | Membuat interface dan objek destinasi registrasi, menyusun `PetaNavigasi`, dan menghubungkannya sebagai rute awal di `MainActivity`. |

### Pertemuan 14
(menyusul)

### Pertemuan 15
(menyusul)

### Pertemuan 16
(menyusul)
