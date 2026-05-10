# Aplikasi Registrasi Calon Mahasiswa Baru

Tugas Ujian Akhir Semester (UAS) mata kuliah Framework Based Programming.

## Spesifikasi Teknis
* **Java Version:** 21
* **Framework:** Spring Boot 3.2.x
* **View:** Thymeleaf & Bootstrap 5
* **Database:** MySQL

## Fitur Aplikasi
* **Sesuai Soal Utama:** Pendaftaran mandiri dengan validasi ketat, notifikasi pendaftaran, login admin, statistik, pencarian data, dan verifikasi (Pending, Verified, Rejected).
* **Fitur Tambahan (+5 Poin):** Penggunaan Open API Emsifa untuk *dropdown* Provinsi secara otomatis.
* **Fitur Unik Tambahan (+15 Poin):** Fitur Export ke file CSV/Excel di halaman Admin Dashboard.

## Panduan Instalasi dan Menjalankan Aplikasi
1. Clone repositori ini.
2. Buat database di MySQL dengan nama `db_uas_registrasi`.
3. Buka file `src/main/resources/application.properties` dan ubah `spring.datasource.password` sesuai dengan password MySQL di perangkat Anda.
4. Jalankan aplikasi melalui IDE dengan mengeksekusi file `Nim0420230008Application.java`.
5. Akses form pendaftaran di browser: `http://localhost:8080/`
6. Akses Admin Panel: `http://localhost:8080/admin/login`
   * Username: `admin`
   * Password: `admin123`

## Identitas Pengembang
* **Nama:** Jonatan Hutabarat
* **NIM:** 0420230008