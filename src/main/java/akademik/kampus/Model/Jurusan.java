package akademik.kampus.Model;

public class    Jurusan {
    private int id_jurusan;
    private String kode_jurusan;
    private String nama_jurusan;
    private String jenjang;

    public Jurusan(int id_jurusan, String kode_jurusan, String nama_jurusan, String jenjang) {
        setIdJurusan(id_jurusan);
        setKodeJurusan(kode_jurusan);
        setNamaJurusan(nama_jurusan);
        setJenjang(jenjang);
    }

    public int getIdJurusan() {
        return id_jurusan;
    }

    public String getKodeJurusan() {
        return kode_jurusan;
    }

    public String getNamaJurusan() {
        return nama_jurusan;
    }

    public String getJenjang() {
        return jenjang;
    }

    public void setIdJurusan(int id_jurusan) {
        if (id_jurusan < 0) {
            throw new IllegalArgumentException("Id Tidak Boleh Negatif!");
        }
        this.id_jurusan = id_jurusan;
    }

    public void setKodeJurusan(String kode_jurusan) {
        if (kode_jurusan == null || kode_jurusan.isBlank()) {
            throw new IllegalArgumentException("Kode Jurusan Tidak Boleh Kosong!");
        }

        this.kode_jurusan = kode_jurusan.trim().toUpperCase();
    }

    public void setNamaJurusan(String nama_jurusan) {
        if (nama_jurusan == null || nama_jurusan.isBlank()) {
            throw new IllegalArgumentException("Nama Jurusan Tidak Boleh Kosong!");
        }

        this.nama_jurusan = nama_jurusan.trim();
    }

    public void setJenjang(String jenjang) {
        if (jenjang == null || jenjang.isBlank()) {
            throw new IllegalArgumentException("Jenjang Tidak Boleh Kosong!");
        }

        this.jenjang = jenjang.trim();
    }
}
