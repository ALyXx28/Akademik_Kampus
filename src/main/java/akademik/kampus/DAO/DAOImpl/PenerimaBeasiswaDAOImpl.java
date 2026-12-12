package akademik.kampus.DAO.DAOImpl;

import java.time.Year;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import akademik.kampus.DAO.PenerimaBeasiswaDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.MethodClass.JenisKelamin;
import akademik.kampus.Model.Mahasiswa;
import akademik.kampus.Model.PenerimaBeasiswa;
import akademik.kampus.Model.Beasiswa;
import akademik.kampus.Model.Kecamatan;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.AsalSekolah;

public class PenerimaBeasiswaDAOImpl implements PenerimaBeasiswaDAO {

    private static final String SELECT_JOIN = "SELECT pb.id_penerima, pb.tahun_terima, pb.nominal, pb.status, " +
            "m.nim, m.nama_mahasiswa, m.jenis_kelamin, m.tempat_lahir, m.tanggal_lahir, " +
            "m.alamat, m.tahun_masuk, m.status_mahasiswa, m.no_hp, m.email, " +
            "k.id_kecamatan AS mhs_id_kecamatan, k.nama_kecamatan AS mhs_nama_kecamatan, " +
            "k.kabupaten_kota AS mhs_kabupaten_kota, k.provinsi AS mhs_provinsi, " +
            "j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, " +
            "j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, " +
            "s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, " +
            "s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, " +
            "sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, "
            + "sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi, " +
            "b.id_beasiswa, b.nama_beasiswa, b.penyelenggara, b.keterangan " +
            "FROM penerima_beasiswa pb " +
            "JOIN mahasiswa m ON pb.nim = m.nim " +
            "JOIN kecamatan k ON m.id_kecamatan = k.id_kecamatan " +
            "JOIN jurusan j ON m.id_jurusan = j.id_jurusan " +
            "JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah " +
            "JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan " +
            "JOIN beasiswa b ON pb.id_beasiswa = b.id_beasiswa";

    @Override
    public void insert(PenerimaBeasiswa pb) throws SQLException {
        String sql = "INSERT INTO penerima_beasiswa (nim, id_beasiswa, tahun_terima, nominal, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pb.getMahasiswa().getNim());
            ps.setInt(2, pb.getBeasiswa().getIdBeasiswa());
            ps.setInt(3, pb.getTahunTerima().getValue());
            ps.setBigDecimal(4, pb.getNominal());
            ps.setString(5, pb.getStatus());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    pb.setIdPenerima(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<PenerimaBeasiswa> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY pb.id_penerima";
        List<PenerimaBeasiswa> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatPenerimaBeasiswa(rs));
            }
        }

        return isiData;
    }

    @Override
    public PenerimaBeasiswa findById(int id_penerima) throws SQLException {
        String sql = SELECT_JOIN + " WHERE pb.id_penerima = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_penerima);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatPenerimaBeasiswa(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(PenerimaBeasiswa pb) throws SQLException {
        String sql = "UPDATE SET penerima_beasiswa INTO nim = ?, id_beasiswa = ?, tahun_terima = ?, nominal = ?, status = ? WHERE id_penerima = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pb.getMahasiswa().getNim());
            ps.setInt(2, pb.getBeasiswa().getIdBeasiswa());
            ps.setInt(3, pb.getTahunTerima().getValue());
            ps.setBigDecimal(4, pb.getNominal());
            ps.setString(5, pb.getStatus());
            ps.setInt(6, pb.getIdPenerima());

            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Penerima Beasiswa Dengan Id " + pb.getIdPenerima() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_penerima) throws SQLException {
        String sql = "DELETE FROM penerima_beasiswa WHERE id_penerima = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_penerima);
            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Penerima Beasiswa Dengan Id " + id_penerima + " Tidak Di Temukan");
            }
        }
    }

    public Kecamatan buatKecamatan(ResultSet rs, String alias) throws SQLException {
        return new Kecamatan(
                rs.getInt(alias + "id_kecamatan"),
                rs.getString(alias + "nama_kecamatan"),
                rs.getString(alias + "kabupaten_kota"),
                rs.getString(alias + "provinsi"));
    }

    public PenerimaBeasiswa buatPenerimaBeasiswa(ResultSet rs) throws SQLException {

        String jk = rs.getString("jenis_kelamin");

        char jenisKelamin = JenisKelamin.validasiJenisKelamin(jk, "Mahasiswa Dengan Nim", rs.getString("nim"));

        Kecamatan kecamatanMahasiswa = buatKecamatan(rs, "mhs_");
        Kecamatan kecamatanAsalSekolah = buatKecamatan(rs, "sek_");

        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        AsalSekolah asalSekolah = new AsalSekolah(
                rs.getInt("id_sekolah"),
                rs.getString("npsn"),
                rs.getString("nama_sekolah"),
                rs.getString("jenis_sekolah"),
                kecamatanAsalSekolah);

        Mahasiswa mahasiswa = new Mahasiswa(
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

        Beasiswa beasiswa = new Beasiswa(
                rs.getInt("id_beasiswa"),
                rs.getString("nama_beasiswa"),
                rs.getString("penyelenggara"),
                rs.getString("keterangan"));

        return new PenerimaBeasiswa(
                rs.getInt("id_penerima"),
                mahasiswa,
                beasiswa,
                Year.of(rs.getInt("tahun_terima")),
                rs.getBigDecimal("nominal"),
                rs.getString("status"));
    }
}
