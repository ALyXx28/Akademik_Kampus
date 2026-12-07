package akademik.kampus.Model;

import java.time.LocalDate;
import java.time.Year;

public class Mahasiswa {
    private String nim;
    private String nama_mahasiswa;
    private char jenis_kelamin;
    private String tempat_lahir;
    private LocalDate tanggal_lahir;
    private String alamat;
    private Kecamatan kecamatan;
    private Jurusan jurusan;
    private AsalSekolah asal_sekolah;
    private Year tahun_masuk;
    private String status_mahasiswa;
    private String no_hp;
    private String email;

    public Mahasiswa(String nim, String nama_mahasiswa, char jenis_kelamin, String tempat_lahir,
            LocalDate tanggal_lahir, String alamat, Kecamatan kecamatan, Jurusan jurusan,
            AsalSekolah asal_Sekolah, Year tahun_masuk, String status_mahasiswa, String no_hp,
            String email) {
        setNim(nim);
        setNamaMahasiswa(nama_mahasiswa);
        setJenisKelamin(jenis_kelamin);
        setTempatLahir(tempat_lahir);
        setTanggalLahir(tanggal_lahir);
        setAlamat(alamat);
        setKecamatan(kecamatan);
        setJurusan(jurusan);
        setAsalSekolah(asal_Sekolah);
        setTahunMasuk(tahun_masuk);
        setStatusMahasiswa(status_mahasiswa);
        setNoHp(no_hp);
        setEmail(email);
    }

    public String getNim() {
        return nim;
    }

    public String getNamaMahasiswa() {
        return nama_mahasiswa;
    }

    public char getJenisKelamin() {
        return jenis_kelamin;
    }

    public String getTempatLahir() {
        return tempat_lahir;
    }

    public LocalDate getTanggalLahir() {
        return tanggal_lahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public Kecamatan getKecamatan() {
        return kecamatan;
    }

    public Jurusan getJurusan() {
        return jurusan;
    }

    public AsalSekolah getAsalSekolah() {
        return asal_sekolah;
    }

    public Year getTahunMasuk() {
        return tahun_masuk;
    }

    public String getStatusMahasiswa() {
        return status_mahasiswa;
    }

    public String getNoHp() {
        return no_hp;
    }

    public String getEmail() {
        return email;
    }

    public void setNim(String nim) {
        if (nim == null || nim.isBlank()) {
            throw new IllegalArgumentException("Nim Tidak Boleh Kosong!");
        }

        if (!nim.trim().matches("\\d{15}")) {
            throw new IllegalArgumentException("Nim Harus 15 Digit Anggka!");
        }

        this.nim = nim.trim();
    }

    public void setNamaMahasiswa(String nama_mahasiswa) {
        if (nama_mahasiswa == null || nama_mahasiswa.isBlank()) {
            throw new IllegalArgumentException("Nama Mahasiswa Tidak Boleh Kosong!");
        }

        this.nama_mahasiswa = nama_mahasiswa.trim();
    }

    public void setJenisKelamin(char jenis_kelamin) {
        char nilai = Character.toUpperCase(jenis_kelamin);

        if (nilai != 'L' && nilai != 'P') {
            throw new IllegalArgumentException("Jenis Kelamin Harus L Atau P!");
        }

        this.jenis_kelamin = nilai;
    }

    public void setTempatLahir(String tempat_lahir) {
        if (tempat_lahir == null || tempat_lahir.isBlank()) {
            throw new IllegalArgumentException("Tempat Lahir Tidak Boleh Kosong!");
        }

        this.tempat_lahir = tempat_lahir.trim();

    }

    public void setTanggalLahir(LocalDate tanggal_lahir) {
        if (tanggal_lahir == null) {
            throw new IllegalArgumentException("Tanggal Lahir Tidak Boleh Kosong!");
        }

        if (tanggal_lahir.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal Lahir Tidak Boleh Di Masa Depan!");
        }

        this.tanggal_lahir = tanggal_lahir;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isBlank()) {
            throw new IllegalArgumentException("Alamat Tidak Boleh Kosong!");
        }

        this.alamat = alamat.trim();
    }

    public void setKecamatan(Kecamatan kecamatan) {
        if (kecamatan == null) {
            throw new IllegalArgumentException("Kecamatan Tidak Boleh Kosong!");
        }

        this.kecamatan = kecamatan;
    }

    public void setJurusan(Jurusan jurusan) {
        if (jurusan == null) {
            throw new IllegalArgumentException("Jurusan Tidak Boleh Kosong!");
        }

        this.jurusan = jurusan;
    }

    public void setAsalSekolah(AsalSekolah asal_Sekolah) {
        if (asal_Sekolah == null) {
            throw new IllegalArgumentException("Asal Sekolah Tidak Boleh Kosong!");
        }

        this.asal_sekolah = asal_Sekolah;
    }

    public void setTahunMasuk(Year tahun_masuk) {
        if (tahun_masuk == null) {
            throw new IllegalArgumentException("Tahun Masuk Tidak Boleh Kosong!");
        }

        if (tahun_masuk.isAfter(Year.now())) {
            throw new IllegalArgumentException("Tahun Masuk Tidak Di Masa Depan!");
        }

        this.tahun_masuk = tahun_masuk;

    }

    public void setStatusMahasiswa(String status_mahasiswa) {
        if (status_mahasiswa == null || status_mahasiswa.isBlank()) {
            throw new IllegalArgumentException("Status Mahasiswa Tidak Boleh Kosong!");
        }

        this.status_mahasiswa = status_mahasiswa.trim();
    }

    public void setNoHp(String no_hp) {
        if (no_hp == null || no_hp.isBlank()) {
            throw new IllegalArgumentException("No Hp Tidak Boleh Kosong!");
        }

        if (!no_hp.trim().matches("\\+?\\d{10,15}")) {
            throw new IllegalArgumentException("No Hp Tidak Valid!");
        }

        this.no_hp = no_hp.trim();
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email Tidak Boleh Kosong!");
        }

        if (!email.trim().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new IllegalArgumentException("Format Email Tidak valid!");
        }

        this.email = email.trim();
    }
}
