package akademik.kampus.Model;

import java.time.Year;

public class Kurikulum {
    private int id_kurikulum;
    private Year tahun_kurikulum;
    private String nama_kurikulum;
    private Jurusan jurusan;

    public Kurikulum(int id_kurikulum, Year tahun_kurikulum, String nama_kurikulum, Jurusan jurusan) {
        setIdKurikulum(id_kurikulum);
        setTahunKurikulum(tahun_kurikulum);
        setNamaKurikulum(nama_kurikulum);
        setJurusan(jurusan);
    }

    public int getIdKurikulum() {
        return id_kurikulum;
    }

    public Year getTahunKurikulum() {
        return tahun_kurikulum;
    }

    public String getNamaKurikulum() {
        return nama_kurikulum;
    }

    public Jurusan getJurusan() {
        return jurusan;
    }

    public void setIdKurikulum(int id_kurikulum) {
        if (id_kurikulum < 0) {
            throw new IllegalArgumentException("Id Kurikulum Tidak Boleh Negatif!");
        }

        this.id_kurikulum = id_kurikulum;
    }

    public void setTahunKurikulum(Year tahun_kurikulum) {
        if (tahun_kurikulum == null) {
            throw new IllegalArgumentException("Tahun KuriKulum Tidak Boleh Kosong!");
        }

        if (tahun_kurikulum.isAfter(Year.now())) {
            throw new IllegalArgumentException("Tahun Tidak Boleh Dari Masa Depan!");
        }

        this.tahun_kurikulum = tahun_kurikulum;
    }

    public void setNamaKurikulum(String nama_kurikulum) {
        if (nama_kurikulum == null || nama_kurikulum.isBlank()) {
            throw new IllegalArgumentException("Nama Kurikulum Tidak Boleh Kosong!");
        }

        this.nama_kurikulum = nama_kurikulum.trim();
    }

    public void setJurusan(Jurusan jurusan) {
        if (jurusan == null) {
            throw new IllegalArgumentException("Jurusan Tidak Boleh Kosong");
        }

        this.jurusan = jurusan;
    }
}
