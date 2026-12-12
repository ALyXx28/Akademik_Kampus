package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.time.Year;
import java.util.List;

import akademik.kampus.DAO.MahasiswaDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.MethodClass.JenisKelamin;
import akademik.kampus.Model.AsalSekolah;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.Kecamatan;
import akademik.kampus.Model.Mahasiswa;

import java.util.ArrayList;

public class MahasiswaDAOImpl implements MahasiswaDAO {
    private static final String SELECT_JOIN = "SELECT m.nim, m.nama_mahasiswa, m.jenis_kelamin, m.tempat_lahir, m.tanggal_lahir, "
            +
            "m.alamat, m.tahun_masuk, m.status_mahasiswa, m.no_hp, m.email, " +
            "k.id_kecamatan AS mhs_id_kecamatan, k.nama_kecamatan AS mhs_nama_kecamatan, " +
            "k.kabupaten_kota AS mhs_kabupaten_kota, k.provinsi AS mhs_provinsi, " +
            "j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, " +
            "j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, " +
            "s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, " +
            "s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, " +
            "sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, " +
            "sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi " +
            "FROM mahasiswa m " +
            "JOIN kecamatan k ON m.id_kecamatan = k.id_kecamatan " +
            "JOIN jurusan j ON m.id_jurusan = j.id_jurusan " +
            "JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah " +
            "JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan";

    @Override
    public void insert(Mahasiswa m) throws SQLException {
        String sql = "INSERT INTO mahasiswa (nim, nama_mahasiswa, jenis_kelamin, tempat_lahir, tanggal_lahir, alamat, id_kecamatan, id_jurusan, id_sekolah, tahun_masuk, status_mahasiswa, no_hp, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNim());
            ps.setString(2, m.getNamaMahasiswa());
            ps.setString(3, String.valueOf(m.getJenisKelamin()));
            ps.setString(4, m.getTempatLahir());
            ps.setDate(5, Date.valueOf(m.getTanggalLahir()));
            ps.setString(6, m.getAlamat());
            ps.setInt(7, m.getKecamatan().getIdKecamatan());
            ps.setInt(8, m.getJurusan().getIdJurusan());
            ps.setInt(9, m.getAsalSekolah().getIdSekolah());
            ps.setInt(10, m.getTahunMasuk().getValue());
            ps.setString(11, m.getStatusMahasiswa());
            ps.setString(12, m.getNoHp());
            ps.setString(13, m.getEmail());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Mahasiswa> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY m.nim";
        List<Mahasiswa> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatMahasiswa(rs));
            }
        }

        return isiData;
    }

    @Override
    public Mahasiswa findByNim(String nim) throws SQLException {
        String sql = SELECT_JOIN + " WHERE m.nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatMahasiswa(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Mahasiswa m) throws SQLException {
        String sql = "UPDATE mahasiswa SET nama_mahasiswa = ?, jenis_kelamin = ?, tempat_lahir = ?, tanggal_lahir = ?, alamat = ?, id_kecamatan = ?, id_jurusan = ?, id_sekolah = ?, tahun_masuk = ?, status_mahasiswa = ?, no_hp = ?, email = ? WHERE nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNamaMahasiswa());
            ps.setString(2, String.valueOf(m.getJenisKelamin()));
            ps.setString(3, m.getTempatLahir());
            ps.setDate(4, Date.valueOf(m.getTanggalLahir()));
            ps.setString(5, m.getAlamat());
            ps.setInt(6, m.getKecamatan().getIdKecamatan());
            ps.setInt(7, m.getJurusan().getIdJurusan());
            ps.setInt(8, m.getAsalSekolah().getIdSekolah());
            ps.setInt(9, m.getTahunMasuk().getValue());
            ps.setString(10, m.getStatusMahasiswa());
            ps.setString(11, m.getNoHp());
            ps.setString(12, m.getEmail());
            ps.setString(13, m.getNim());

            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Mahasiswa Dengan Nim " + m.getNim() + " Tidak Di Temukan!");
            }
        }
    }

    @Override
    public void delete(String nim) throws SQLException {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);

            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Mahasiswa Dengan Nim " + nim + " Tidak Di Temukan!");
            }
        }
    }

    private Kecamatan buatKecamatan(ResultSet rs, String alias) throws SQLException {
        return new Kecamatan(
                rs.getInt(alias + "id_kecamatan"),
                rs.getString(alias + "nama_kecamatan"),
                rs.getString(alias + "kabupaten_kota"),
                rs.getString(alias + "provinsi"));
    }

    private Mahasiswa buatMahasiswa(ResultSet rs) throws SQLException {

        String jk = rs.getString("jenis_kelamin");

        char jenisKelamin = JenisKelamin.validasiJenisKelamin(jk, "Mahasiswa Dengan Nim", rs.getString("nim"));

        Kecamatan kecamatanMahasiswa = buatKecamatan(rs, "mhs_");
        Kecamatan kecamatanSekolah = buatKecamatan(rs, "sek_");

        Jurusan jurusan = new Jurusan(
                rs.getInt("mhs_id_jurusan"),
                rs.getString("mhs_kode_jurusan"),
                rs.getString("mhs_nama_jurusan"),
                rs.getString("mhs_jenjang"));

        AsalSekolah asalSekolah = new AsalSekolah(
                rs.getInt("mhs_id_sekolah"),
                rs.getString("mhs_npsn"),
                rs.getString("mhs_nama_sekolah"),
                rs.getString("mhs_jenis_sekolah"),
                kecamatanSekolah);

        return new Mahasiswa(
                rs.getString("nim"),
                rs.getString("nama_mahasiswa"),
                jenisKelamin,
                rs.getString("tempat_lahir"),
                rs.getDate("tanggal_lahir").toLocalDate(),
                rs.getString("alamat"),
                kecamatanMahasiswa,
                jurusan,
                asalSekolah,
                Year.of(rs.getInt("tahun_masuk")),
                rs.getString("status_mahasiswa"),
                rs.getString("no_hp"),
                rs.getString("email"));
    }
}
