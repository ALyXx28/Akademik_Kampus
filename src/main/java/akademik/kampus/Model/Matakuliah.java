package akademik.kampus.Model;

public class Matakuliah {
    private String kode_mk;
    private String nama_mk;
    private int sks;
    private int semester;
    private KategoriMatakuliah kategori_Matakuliah;
    private Kurikulum kurikulum;

    public Matakuliah(String kode_mk, String nama_mk, int sks, int semester,
            KategoriMatakuliah kategori_Matakuliah, Kurikulum kurikulum) {
        setKodeMk(kode_mk);
        setNamaMk(nama_mk);
        setSks(sks);
        setSemester(semester);
        setKategoriMatakuliah(kategori_Matakuliah);
        setKurikulum(kurikulum);
    }

    public String getKodeMk() {
        return kode_mk;
    }

    public String getNamaMk() {
        return nama_mk;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public KategoriMatakuliah getKategoriMatakuliah() {
        return kategori_Matakuliah;
    }

    public Kurikulum getKurikulum() {
        return kurikulum;
    }

    public void setKodeMk(String kode_mk) {
        if (kode_mk == null || kode_mk.isBlank()) {
            throw new IllegalArgumentException("Kode Matakuliah Tidak Boleh Kosong!");
        }

        this.kode_mk = kode_mk.trim();
    }

    public void setNamaMk(String nama_mk) {
        if (nama_mk == null || nama_mk.isBlank()) {
            throw new IllegalArgumentException("Nama Matakuliah Tidak Boleh Kosong!");
        }

        this.nama_mk = nama_mk.trim();
    }

    public void setSks(int sks) {
        if (sks <= 0) {
            throw new IllegalArgumentException("Sks Tidak Boleh Negatif!");
        }

        this.sks = sks;
    }

    public void setSemester(int semester) {
        if (semester <= 0) {
            throw new IllegalArgumentException("Semester Tidak Boleh Negatif!");
        }

        this.semester = semester;
    }

    public void setKategoriMatakuliah(KategoriMatakuliah kategori_Matakuliah) {
        if (kategori_Matakuliah == null) {
            throw new IllegalArgumentException("Kategori Matakuliah Tidak Boleh Kosong!");
        }

        this.kategori_Matakuliah = kategori_Matakuliah;
    }

    public void setKurikulum(Kurikulum kurikulum) {
        if (kurikulum == null) {
            throw new IllegalArgumentException("Kurikulum Tidak Boleh Kosong!");
        }

        this.kurikulum = kurikulum;
    }
}
