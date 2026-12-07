package akademik.kampus.Model;

public class Beasiswa {
    private int id_beasiswa;
    private String nama_beasiswa;
    private String penyelenggara;
    private String keterangan;

    public Beasiswa(int id_beasiswa, String nama_beasiswa, String penyelenggara, String keterangan) {
        setIdBeasiswa(id_beasiswa);
        setNamaBeasiswa(nama_beasiswa);
        setPenyelenggara(penyelenggara);
        setKeterangan(keterangan);
    }

    public int getIdBeasiswa() {
        return id_beasiswa;
    }

    public String getNamaBeasiswa() {
        return nama_beasiswa;
    }

    public String getPenyelenggara() {
        return penyelenggara;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setIdBeasiswa(int id_beasiswa) {
        if (id_beasiswa < 0) {
            throw new IllegalArgumentException("Id Besiswa Tidak Negatif!");
        }

        this.id_beasiswa = id_beasiswa;
    }

    public void setNamaBeasiswa(String nama_beasiswa) {
        if (nama_beasiswa == null || nama_beasiswa.isBlank()) {
            throw new IllegalArgumentException("Nama Beasiswa Tidak Boleh Kosong!");
        }

        this.nama_beasiswa = nama_beasiswa.trim();
    }

    public void setPenyelenggara(String penyelenggara) {
        if (penyelenggara == null || penyelenggara.isBlank()) {
            throw new IllegalArgumentException("Penyelanggara Tidak Boleh Kosong!");
        }

        this.penyelenggara = penyelenggara.trim();
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = (keterangan == null || keterangan.isBlank()) ? null : keterangan.trim();
    }
}
