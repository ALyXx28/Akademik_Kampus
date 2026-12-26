# Akademik Kampus

Aplikasi desktop akademik berbasis JavaFX dan MySQL untuk mengelola data kampus. Proyek ini menggunakan Maven dan pola DAO (Data Access Object) untuk memisahkan akses basis data dari model aplikasi.

## Fitur

Proyek menyediakan DAO untuk mengelola:

- Mahasiswa
- Dosen
- Jurusan
- Kurikulum
- Mata kuliah dan kategori mata kuliah
- Pengampu mata kuliah
- Kartu rencana studi (KRS)
- Nilai mahasiswa
- Beasiswa dan penerima beasiswa
- Asal sekolah
- Kecamatan
- Bidang ilmu
- Pangkat akademik
- Golongan

## Teknologi

- Java 25
- JavaFX 27
- Maven
- MySQL / MariaDB
- MySQL Connector/J

## Persyaratan

Pastikan perangkat telah memiliki:

- JDK 25
- Apache Maven
- MySQL atau MariaDB
- Database dengan nama `db_akademik_kampus`

## Konfigurasi Database

Pengaturan koneksi database berada di:

`src/main/java/akademik/kampus/Database/DatabaseConnection.java`

Konfigurasi bawaan:

```java
URL      = jdbc:mysql://localhost:3306/db_akademik_kampus
USER     = root
PASSWORD =
```

Sesuaikan URL, username, dan password apabila konfigurasi MySQL pada komputer Anda berbeda.

Database harus menyediakan tabel yang digunakan oleh DAO, antara lain:

- `mahasiswa`
- `dosen`
- `jurusan`
- `kurikulum`
- `matakuliah`
- `kategori_matakuliah`
- `pengampu_matakuliah`
- `krs`
- `nilai`
- `beasiswa`
- `penerima_beasiswa`
- `asal_sekolah`
- `kecamatan`
- `bidang_ilmu`
- `pangkat_akademik`
- `golongan`

## Menjalankan Aplikasi

Masuk ke direktori proyek, lalu jalankan:

```bash
mvn clean javafx:run
```

Atau kompilasi terlebih dahulu dengan:

```bash
mvn clean compile
mvn javafx:run
```

## Struktur Direktori

```text
src/
└── main/
    └── java/
        ├── akademik/kampus/App.java
        ├── akademik/kampus/Database/
        ├── akademik/kampus/DAO/
        ├── akademik/kampus/DAOImpl/
        ├── akademik/kampus/Model/
        └── akademik/kampus/MethodClass/
```

## Pengembangan

- Model aplikasi berada pada package `akademik.kampus.Model`
- Interface DAO berada pada package `akademik.kampus.DAO`
- Implementasi operasi SQL berada pada package `akademik.kampus.DAO.DAOImpl`
- Konfigurasi koneksi database berada pada package `akademik.kampus.Database`
