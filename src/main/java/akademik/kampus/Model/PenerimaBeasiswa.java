package akademik.kampus.Model;

import java.math.BigDecimal;
import java.time.Year;

public class PenerimaBeasiswa {
    private int id_penerima;
    private Mahasiswa mahasiswa;
    private Beasiswa beasiswa;
    private Year tahun_terima;
    private BigDecimal nominal;
    private String status;

    public PenerimaBeasiswa(int id_penerima, Mahasiswa mahasiswa, Beasiswa beasiswa, Year tahun_terima,
            BigDecimal nominal, String status) {
        setIdPenerima(id_penerima);
        setMahasiswa(mahasiswa);
        setBeasiswa(beasiswa);
        setTahunTerima(tahun_terima);
        setNominal(nominal);
        setStatus(status);
    }

    public int getIdPenerima() {
        return id_penerima;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public Beasiswa getBeasiswa() {
        return beasiswa;
    }

    public Year getTahunTerima() {
        return tahun_terima;
    }

    public BigDecimal getNominal() {
        return nominal;
    }

    public String getStatus() {
        return status;
    }

    public void setIdPenerima(int id_penerima) {
        if (id_penerima < 0) {
            throw new IllegalArgumentException("Id Penerima Tidak Boleh Negatif!");
        }

        this.id_penerima = id_penerima;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        if (mahasiswa == null) {
            throw new IllegalArgumentException("Mahasiswa Tidak Boleh Kosong!");
        }

        this.mahasiswa = mahasiswa;
    }

    public void setBeasiswa(Beasiswa beasiswa) {
        if (beasiswa == null) {
            throw new IllegalArgumentException("Beasiswa Tidak Boleh Kosong!");
        }

        this.beasiswa = beasiswa;
    }

    public void setTahunTerima(Year tahun_terima) {
        if (tahun_terima == null) {
            throw new IllegalArgumentException("Tahun Terima Tidak Boleh Kosong!");
        }

        if (tahun_terima.isAfter(Year.now())) {
            throw new IllegalArgumentException("Tahun Terima Tidak Boleh Di Masa Depan!");
        }

        this.tahun_terima = tahun_terima;
    }

    public void setNominal(BigDecimal nominal) {
        if (nominal == null || nominal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih besar dari 0");
        }

        this.nominal = nominal;
    }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status Tidak Boleh Kosong!");
        }

        this.status = status.trim();
    }
}