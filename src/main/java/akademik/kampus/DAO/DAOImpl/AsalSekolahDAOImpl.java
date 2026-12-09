package akademik.kampus.DAO.DAOImpl;

import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.AsalSekolahDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.AsalSekolah;
import akademik.kampus.Model.Kecamatan;

import java.sql.*;

public class AsalSekolahDAOImpl implements AsalSekolahDAO {

    private static final String SELECT_JOIN =
            "SELECT s.id_sekolah, s.npsn, s.nama_sekolah, s.jenis_sekolah, " +
            "k.id_kecamatan, k.nama_kecamatan, k.kabupaten_kota, k.provinsi " +
            "FROM asal_sekolah s " +
            "JOIN kecamatan k ON s.id_kecamatan = k.id_kecamatan";

    @Override
    public void insert(AsalSekolah as) throws SQLException {
        String sql = "INSERT INTO asal_sekolah (npsn, nama_sekolah, jenis_sekolah, id_kecamatan) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, as.getNpsn());
            ps.setString(2, as.getNamaSekolah());
            ps.setString(3, as.getJenisSekolah());
            ps.setInt(4, as.getKecamatan().getIdKecamatan());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    as.setIdSekolah(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<AsalSekolah> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY s.id_sekolah";
        List<AsalSekolah> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatAsalSekolah(rs));
            }
        }
        return isiData;
    }

    @Override
    public AsalSekolah findById(int id_sekolah) throws SQLException {
        String sql = SELECT_JOIN + " WHERE s.id_sekolah = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_sekolah);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatAsalSekolah(rs);
                }
            }
        }
        return null;

    }

    @Override
    public void update(AsalSekolah as) throws SQLException {
        String sql = "UPDATE asal_sekolah SET npsn = ?, nama_sekolah = ?, jenis_sekolah = ?, id_kecamatan = ? WHERE id_sekolah = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, as.getNpsn());
            ps.setString(2, as.getNamaSekolah());
            ps.setString(3, as.getJenisSekolah());
            ps.setInt(4, as.getKecamatan().getIdKecamatan());
            ps.setInt(5, as.getIdSekolah());

            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Asal Sekolah Dengan Id " + as.getIdSekolah() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_sekolah) throws SQLException {
        String sql = "DELETE FROM asal_sekolah WHERE id_sekolah = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_sekolah);
            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Asal Sekolah Dengan Id " + id_sekolah + " Tidak Di Temukan");
            }
        }
    }

    public AsalSekolah buatAsalSekolah(ResultSet rs) throws SQLException {
        Kecamatan kecamatan = new Kecamatan(
                rs.getInt("id_kecamatan"),
                rs.getString("nama_kecamatan"),
                rs.getString("kabupaten_kota"),
                rs.getString("provinsi"));

        return new AsalSekolah(
                rs.getInt("id_sekolah"),
                rs.getString("npsn"),
                rs.getString("nama_sekolah"),
                rs.getString("jenis_sekolah"),
                kecamatan);
    }
}
