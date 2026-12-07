package akademik.kampus.Model;

public class PangkatAkademik {
    private int id_pangkat;
    private String nama_pangkat;

    public PangkatAkademik(int id_pangkat, String nama_pangkat) {
        setIdPangkat(id_pangkat);
        setNamaPangkat(nama_pangkat);
    }

    public int getIdPangkat() {
        return id_pangkat;
    }

    public String getNamaPangkat() {
        return nama_pangkat;
    }

    public void setIdPangkat(int id_pangkat) {
        if (id_pangkat < 0) {
            throw new IllegalArgumentException("Id Pangkat Tidak Boleh Negatif!");
        }

        this.id_pangkat = id_pangkat;
    }

    public void setNamaPangkat(String nama_pangkat) {
        if (nama_pangkat == null || nama_pangkat.isBlank()) {
            throw new IllegalArgumentException("Nama Pangkat Tidak Boleh Kosong!");
        }

        this.nama_pangkat = nama_pangkat.trim();
    }
}
