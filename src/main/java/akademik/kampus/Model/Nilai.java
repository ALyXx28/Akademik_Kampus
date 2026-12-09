package akademik.kampus.Model;

import java.math.BigDecimal;
import java.time.Year;
import java.util.Set;

public class Nilai {
    private int id_nilai;
    private Mahasiswa mahasiswa;
    private Matakuliah matakuliah;
    private PengampuMatakuliah pengampu_matakuliah;
    private Year tahun_akademik;
    private int semester_akademik;
    private BigDecimal nilai_tugas;
    private BigDecimal nilai_uts;
    private BigDecimal nilai_uas;
    private BigDecimal nilai_angka;
    private String nilai_huruf;
    private BigDecimal bobot;
    private static final BigDecimal MAX_NILAI = new BigDecimal("100");
    private static final Set<String> VALID_HURUF = Set.of("A", "A-", "B+", "B", "B-", "C+", "C", "D", "E");

    private BigDecimal validasiRentangNilai(BigDecimal nilai, String namaField) {
        if (nilai == null || nilai.compareTo(BigDecimal.ZERO) < 0 || nilai.compareTo(MAX_NILAI) > 0) {
            throw new IllegalArgumentException(namaField + " harus antara 0 sampai 100!");
        }
        return nilai;
    }

    public Nilai(int id_nilai, Mahasiswa mahasiswa, Matakuliah matakuliah, PengampuMatakuliah pengampu_matakuliah,
            Year tahun_akademik, int semester_akademik, BigDecimal nilai_tugas, BigDecimal nilai_uts,
            BigDecimal nilai_uas, BigDecimal nilai_angka, String nilai_huruf, BigDecimal bobot) {
        setIdNilai(id_nilai);
        setMahasiswa(mahasiswa);
        setMataKuliah(matakuliah);
        setPengampuMatakuliah(pengampu_matakuliah);
        setTahunAkademik(tahun_akademik);
        setSemesterAkademik(semester_akademik);
        setNilaiTugas(nilai_tugas);
        setNilaiUts(nilai_uts);
        setNilaiUas(nilai_uas);
        setNilaiAngka(nilai_angka);
        setNilaiHuruf(nilai_huruf);
        setBobot(bobot);
    }

    public int getIdNilai() {
        return id_nilai;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public Matakuliah getMataKuliah() {
        return matakuliah;
    }

    public PengampuMatakuliah getPengampuMatakuliah() {
        return pengampu_matakuliah;
    }

    public Year getTahunAkademik() {
        return tahun_akademik;
    }

    public int getSemesterAkademik() {
        return semester_akademik;
    }

    public BigDecimal getNilaiTugas() {
        return nilai_tugas;
    }

    public BigDecimal getNilaiUts() {
        return nilai_uts;
    }

    public BigDecimal getNilaiUas() {
        return nilai_uas;
    }

    public BigDecimal getNilaiAngka() {
        return nilai_angka;
    }

    public String getNilaiHuruf() {
        return nilai_huruf;
    }

    public BigDecimal getBobot() {
        return bobot;
    }

    public void setIdNilai(int id_nilai) {
        if (id_nilai < 0) {
            throw new IllegalArgumentException("Id Nilai Tidak Boleh Negatif!");
        }

        this.id_nilai = id_nilai;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        if (mahasiswa == null) {
            throw new IllegalArgumentException("Mahasiswa Tidak Boleh Kosong!");
        }

        this.mahasiswa = mahasiswa;
    }

    public void setMataKuliah(Matakuliah matakuliah) {
        if (matakuliah == null) {
            throw new IllegalArgumentException("Matakuliah Tidak Boleh Kosong!");
        }

        this.matakuliah = matakuliah;
    }

    public void setPengampuMatakuliah(PengampuMatakuliah pengampu_matakuliah) {
        if (pengampu_matakuliah == null) {
            throw new IllegalArgumentException("Pengampu Matakuliah Tidak Boleh Kosong!");
        }

        this.pengampu_matakuliah = pengampu_matakuliah;
    }

    public void setTahunAkademik(Year tahun_akademik) {
        if (tahun_akademik == null) {
            throw new IllegalArgumentException("Tahun Akademik Tidak Boleh Kosong!");
        }

        if (tahun_akademik.isAfter(Year.now())) {
            throw new IllegalArgumentException("Tahun Akademik Tidak Boleh Di Masadepan!");
        }

        this.tahun_akademik = tahun_akademik;
    }

    public void setSemesterAkademik(int semester_akademik) {
        if (semester_akademik <= 0) {
            throw new IllegalArgumentException("Semester Akademik Tidak Boleh Negatif!");
        }

        this.semester_akademik = semester_akademik;
    }

    public void setNilaiTugas(BigDecimal nilai_tugas) {
        this.nilai_tugas = validasiRentangNilai(nilai_tugas, "Nilai Tugas");
    }

    public void setNilaiUts(BigDecimal nilai_uts) {
        this.nilai_uts = validasiRentangNilai(nilai_uts, "Nilai UTS");
    }

    public void setNilaiUas(BigDecimal nilai_uas) {
        this.nilai_uas = validasiRentangNilai(nilai_uas, "Nilai UAS");
    }

    public void setNilaiAngka(BigDecimal nilai_angka) {
        this.nilai_angka = validasiRentangNilai(nilai_angka, "Nilai Angka");
    }

    public void setNilaiHuruf(String nilai_huruf) {
        if (nilai_huruf == null || nilai_huruf.isBlank()) {
            throw new IllegalArgumentException("Nilai Huruf Tidak Boleh Kosong!");
        }
        String nilai = nilai_huruf.trim().toUpperCase();
        if (!VALID_HURUF.contains(nilai)) {
            throw new IllegalArgumentException("Nilai Huruf Tidak Valid!");
        }
        this.nilai_huruf = nilai;
    }

    public void setBobot(BigDecimal bobot) {
        if (bobot == null || bobot.compareTo(BigDecimal.ZERO) < 0 || bobot.compareTo(new BigDecimal("4.00")) > 0) {
            throw new IllegalArgumentException("Bobot harus antara 0 sampai 4!");
        }

        this.bobot = bobot;
    }

}
