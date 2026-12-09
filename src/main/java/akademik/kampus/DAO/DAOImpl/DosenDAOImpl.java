package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.List;

import akademik.kampus.DAO.DosenDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.MethodClass.JenisKelamin;
import akademik.kampus.Model.BidangIlmu;
import akademik.kampus.Model.Dosen;
import akademik.kampus.Model.Golongan;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.PangkatAkademik;

import java.util.ArrayList;

public class DosenDAOImpl implements DosenDAO {
    private static final String SELECT_JOIN =
            "SELECT d.nidn, d.nama_dosen, d.jenis_kelamin, d.tempat_lahir, d.tanggal_lahir, " +
            "d.alamat, d.no_hp, d.email, " +
            "j.id_jurusan, j.kode_jurusan, j.nama_jurusan, j.jenjang, " +
            "b.id_bidang, b.nama_bidang, " +
            "p.id_pangkat, p.nama_pangkat, " +
            "g.id_golongan, g.kode_golongan, g.keterangan " +
            "FROM dosen d " +
            "JOIN jurusan j ON d.id_jurusan = j.id_jurusan " +
            "JOIN bidang_ilmu b ON d.id_bidang = b.id_bidang " +
            "JOIN pangkat_akademik p ON d.id_pangkat = p.id_pangkat " +
            "JOIN golongan g ON d.id_golongan = g.id_golongan";

    @Override
    public void insert(Dosen ds) throws SQLException {
        String sql = "INSERT INTO dosen (nidn, nama_dosen, jenis_kelamin, tempat_lahir, tanggal_lahir, alamat, no_hp, email, id_jurusan, id_bidang, id_pangkat, id_golongan) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ds.getNidn());
            ps.setString(2, ds.getNamaDosen());
            ps.setString(3, String.valueOf(ds.getJenisKelamin()));
            ps.setString(4, ds.getTempatLahir());
            ps.setDate(5, Date.valueOf(ds.getTanggalLahir()));
            ps.setString(6, ds.getAlamat());
            ps.setString(7, ds.getNoHp());
            ps.setString(8, ds.getEmail());
            ps.setInt(9, ds.getJurusan().getIdJurusan());
            ps.setInt(10, ds.getBidangIlmu().getIdBidang());
            ps.setInt(11, ds.getPangkatAkademik().getIdPangkat());
            ps.setInt(12, ds.getGolongan().getIdGolongan());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Dosen> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY d.nidn";
        List<Dosen> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatDosen(rs));
            }
        }
        return isiData;
    }

    @Override
    public Dosen findByNidn(String nidn) throws SQLException {
        String sql = SELECT_JOIN + " WHERE d.nidn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nidn);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatDosen(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Dosen ds) throws SQLException {
        String sql = "UPDATE dosen SET nama_dosen = ?, jenis_kelamin = ?, tempat_lahir = ?, tanggal_lahir = ?, alamat = ?, no_hp = ?, email = ?, id_jurusan = ?, id_bidang = ?, id_pangkat = ?, id_golongan = ? WHERE nidn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ds.getNamaDosen());
            ps.setString(2, String.valueOf(ds.getJenisKelamin()));
            ps.setString(3, ds.getTempatLahir());
            ps.setDate(4, Date.valueOf(ds.getTanggalLahir()));
            ps.setString(5, ds.getAlamat());
            ps.setString(6, ds.getNoHp());
            ps.setString(7, ds.getEmail());
            ps.setInt(8, ds.getJurusan().getIdJurusan());
            ps.setInt(9, ds.getBidangIlmu().getIdBidang());
            ps.setInt(10, ds.getPangkatAkademik().getIdPangkat());
            ps.setInt(11, ds.getGolongan().getIdGolongan());
            ps.setString(12, ds.getNidn());

            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Dosen dengan NIDN " + ds.getNidn() + " tidak ditemukan");
            }
        }
    }

    @Override
    public void delete(String nidn) throws SQLException {
        String sql = "DELETE FROM dosen WHERE nidn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nidn);

            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Dosen dengan NIDN " + nidn + " tidak ditemukan");
            }
        }
    }

    private Dosen buatDosen(ResultSet rs) throws SQLException {

        String jk = rs.getString("jenis_kelamin");

        char jenisKelamin = JenisKelamin.validasiJenisKelamin(jk, "Dosen Dengan Nidn", rs.getString("nidn"));

        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        BidangIlmu bidangIlmu = new BidangIlmu(
                rs.getInt("id_bidang"),
                rs.getString("nama_bidang"));

        PangkatAkademik pangkat_akademik = new PangkatAkademik(
                rs.getInt("id_pangkat"),
                rs.getString("nama_pangkat"));

        Golongan golongan = new Golongan(
                rs.getInt("id_golongan"),
                rs.getString("kode_golongan"),
                rs.getString("keterangan"));

        return new Dosen(
                rs.getString("nidn"),
                rs.getString("nama_dosen"),
                jenisKelamin,
                rs.getString("tempat_lahir"),
                rs.getDate("tanggal_lahir").toLocalDate(),
                rs.getString("alamat"),
                rs.getString("no_hp"),
                rs.getString("email"),
                jurusan,
                bidangIlmu,
                pangkat_akademik,
                golongan);
    }
}
