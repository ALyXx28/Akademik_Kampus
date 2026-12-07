package akademik.kampus.Model;

import java.time.LocalDate;

public class Dosen {
    private String nidn;
    private String nama_dosen;
    private char jenis_kelamin;
    private String tempat_lahir;
    private LocalDate tanggal_lahir;
    private String alamat;
    private String no_hp;
    private String email;
    private Jurusan jurusan;
    private BidangIlmu bidang_Ilmu;
    private PangkatAkademik pangkat_akademik;
    private Golongan golongan;

    public Dosen(String nidn, String nama_dosen, char jenis_kelamin, String tempat_lahir,
            LocalDate tanggal_lahir, String alamat, String no_hp, String email, Jurusan jurusan,
            BidangIlmu bidang_ilmu, PangkatAkademik pangkat_akademik, Golongan golongan) {
        setNidn(nidn);
        setNamaDosen(nama_dosen);
        setJenisKelamin(jenis_kelamin);
        setTempatLahir(tempat_lahir);
        setTanggalLahir(tanggal_lahir);
        setAlamat(alamat);
        setNoHp(no_hp);
        setEmail(email);
        setJurusan(jurusan);
        setBidang(bidang_ilmu);
        setPangkatAkademik(pangkat_akademik);
        setGolongan(golongan);
    }

    public String getNidn() {
        return nidn;
    }

    public String getNamaDosen() {
        return nama_dosen;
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

    public String getNoHp() {
        return no_hp;
    }

    public String getEmail() {
        return email;
    }

    public Jurusan getJurusan() {
        return jurusan;
    }

    public BidangIlmu getBidangIlmu() {
        return bidang_Ilmu;
    }

    public PangkatAkademik getPangkatAkademik() {
        return pangkat_akademik;
    }

    public Golongan getGolongan() {
        return golongan;
    }

    public void setNidn(String nidn) {
        if (nidn == null || nidn.isBlank()) {
            throw new IllegalArgumentException("NIDN Tidak Boleh Kosong!");
        }

        if (!nidn.trim().matches("\\d{10}")) {
            throw new IllegalArgumentException("NIDN Harus 10 Digit Anggka!");
        }

        this.nidn = nidn.trim();
    }

    public void setNamaDosen(String nama_dosen) {
        if (nama_dosen == null || nama_dosen.isBlank()) {
            throw new IllegalArgumentException("Nama Dosen Tidak Boleh Kosong!");
        }

        this.nama_dosen = nama_dosen.trim();
    }

    public void setJenisKelamin(char jenis_kelamin) {
        // if (jenis_kelamin == null || jenis_kelamin.isBlank()) {
        // throw new IllegalArgumentException("Jenis Tidak Boleh Kosong!");
        // }

        // if (!jenis_kelamin.equals("L") && !jenis_kelamin.equals("P")) {
        // throw new IllegalArgumentException("Jenis Kelamin Harus L Atau P!");
        // }

        char nilai = Character.toUpperCase(jenis_kelamin);

        if (nilai != 'L' && nilai != 'P') {
            throw new IllegalArgumentException("Jenis Kelamin Harus L Atau P!");
        }

        this.jenis_kelamin = nilai;
    }

    public void setTempatLahir(String tempat_lahir) {
        if (tempat_lahir == null || tempat_lahir.isBlank()) {
            throw new IllegalArgumentException("Tempat Lahir Tidak Boleh Kosong");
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

    public void setNoHp(String no_hp) {
        if (no_hp == null || no_hp.isBlank()) {
            throw new IllegalArgumentException("Nomor Hp Tidak Boleh Kosong!");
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

    public void setJurusan(Jurusan jurusan) {
        if (jurusan == null) {
            throw new IllegalArgumentException("jurusan Tidak Boleh Kosong!");
        }

        this.jurusan = jurusan;
    }

    public void setBidang(BidangIlmu bidang_ilmu) {
        if (bidang_ilmu == null) {
            throw new IllegalArgumentException("Bidang Ilmu Tidak Boleh Kosong!");
        }

        this.bidang_Ilmu = bidang_ilmu;
    }

    public void setPangkatAkademik(PangkatAkademik pangkat_akademik) {
        if (pangkat_akademik == null) {
            throw new IllegalArgumentException("Pangkat Akademik Tidak Boleh Kosong!");
        }

        this.pangkat_akademik = pangkat_akademik;
    }

    public void setGolongan(Golongan golongan) {
        if (golongan == null) {
            throw new IllegalArgumentException("Golongan Tidak Boleh Kosong!");
        }

        this.golongan = golongan;
    }
}
