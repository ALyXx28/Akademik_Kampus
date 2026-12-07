package akademik.kampus.Model;

public class Kecamatan {
    private int id_kecamatan;
    private String nama_kecamatan;
    private String kabupaten_kota;
    private String provinsi;

    public Kecamatan(int id_kecamatan, String nama_kecamatan, String kabupaten_kota, String provinsi) {
        setIdKecamatan(id_kecamatan);
        setNamaKecamatan(nama_kecamatan);
        setKabupatenKota(kabupaten_kota);
        setProvinsi(provinsi);
    }

    public int getIdKecamatan() {
        return id_kecamatan;
    }

    public String getNamaKecamatan() {
        return nama_kecamatan;
    }

    public String getKabupatenKota() {
        return kabupaten_kota;
    }

    public String getProvinsi() {
        return provinsi;
    }

    public void setIdKecamatan(int id_kecamatan) {
        if (id_kecamatan < 0) {
            throw new IllegalArgumentException("Id Kecamatan Tidak Boleh Negatif!");
        }
        
        this.id_kecamatan = id_kecamatan;
    }

    public void setNamaKecamatan(String nama_kecamatan) {
        if (nama_kecamatan == null || nama_kecamatan.isBlank()) {
            throw new IllegalArgumentException("Nama Kecamatan Tidak Boleh Kosong!");
        }
        
        this.nama_kecamatan = nama_kecamatan.trim();
    }

    public void setKabupatenKota(String kabupaten_kota) {
        if (kabupaten_kota == null || kabupaten_kota.isBlank()) {
            throw new IllegalArgumentException("Kabupaten Kota Tidak Boleh Kosong!");
        }

        this.kabupaten_kota = kabupaten_kota.trim();
    }

    public void setProvinsi(String provinsi) {
        if (provinsi == null || provinsi.isBlank()) {
            throw new IllegalArgumentException("Provinsi Tidak Boleh Kosong!");
        }
        
        this.provinsi = provinsi.trim();
    }
}
