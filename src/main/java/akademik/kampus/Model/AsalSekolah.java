package akademik.kampus.Model;

public class AsalSekolah {
    private int id_sekolah;
    private String npsn;
    private String nama_sekolah;
    private String jenis_sekolah;
    private Kecamatan kecamatan;

    public AsalSekolah(int id_sekolah, String npsn, String nama_sekolah, String jenis_sekolah, Kecamatan kecamatan) {
        setIdSekolah(id_sekolah);
        setNpsn(npsn);
        setNamaSekolah(nama_sekolah);
        setJenisSekolah(jenis_sekolah);
        setKecamatan(kecamatan);
    }

    public int getIdSekolah() {
        return id_sekolah;
    }

    public String getNpsn() {
        return npsn;
    }

    public String getNamaSekolah() {
        return nama_sekolah;
    }

    public String getJenisSekolah() {
        return jenis_sekolah;
    }

    public Kecamatan getKecamatan() {
        return kecamatan;
    }

    public void setIdSekolah(int id_sekolah) {
        if (id_sekolah < 0) {
            throw new IllegalArgumentException("Id Sekolah Tidak Boleh Negatif!");
        }

        this.id_sekolah = id_sekolah;
    }

    public void setNpsn(String npsn) {
        if (npsn == null || npsn.isBlank()) {
            throw new IllegalArgumentException("NPSN Tidak Boleh Kosong!");
        }

        if (!npsn.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("NPSN Harus 8 Digit Angka!");
        }

        this.npsn = npsn.trim();
    }

    public void setNamaSekolah(String nama_sekolah) {
        if (nama_sekolah == null || nama_sekolah.isBlank()) {
            throw new IllegalArgumentException("Nama Sekolah Tidak Boleh Kosong!");
        }

        this.nama_sekolah = nama_sekolah.trim();
    }

    public void setJenisSekolah(String jenis_sekolah) {
        if (jenis_sekolah == null || jenis_sekolah.isBlank()) {
            throw new IllegalArgumentException("Jenis Sekolah Tidak Boleh Kosong!");
        }

        this.jenis_sekolah = jenis_sekolah.trim();
    }

    public void setKecamatan(Kecamatan kecamatan) {
        if (kecamatan == null) {
            throw new IllegalArgumentException("Kecamatan Tidak Boleh Kosong!");
        }

        this.kecamatan = kecamatan;
    }
}
