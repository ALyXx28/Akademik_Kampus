package akademik.kampus.Model;

public class Golongan {
    private int id_golongan;
    private String kode_golongan;
    private String keterangan;

    public Golongan(int id_golongan, String kode_golongan, String keterangan) {
        setIdGolongan(id_golongan);
        setKodeGolongan(kode_golongan);
        setKeterangan(keterangan);
    }

    public int getIdGolongan() {
        return id_golongan;
    }

    public String getKodeGolongan() {
        return kode_golongan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setIdGolongan(int id_golongan) {
        if (id_golongan < 0) {
            throw new IllegalArgumentException("Id Golongan Tidak Boleh Negatif!");
        }

        this.id_golongan = id_golongan;
    }

    public void setKodeGolongan(String kode_golongan) {
        if (kode_golongan == null || kode_golongan.isBlank()) {
            throw new IllegalArgumentException("Kode Golongan Tidak Boleh Kosong!");
        }

        this.kode_golongan = kode_golongan.trim();
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = (keterangan == null || keterangan.isBlank()) ? null : keterangan.trim();
    }
}
