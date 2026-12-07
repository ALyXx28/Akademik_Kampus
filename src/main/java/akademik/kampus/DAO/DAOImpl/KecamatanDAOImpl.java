package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.KecamatanDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Kecamatan;

public class KecamatanDAOImpl implements KecamatanDAO {
    @Override
    public void insert(Kecamatan kc) throws SQLException {
        String sql = "INSERT INTO kecamatan (nama_kecamatan, kabupaten_kota, provinsi) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, kc.getNamaKecamatan());
            ps.setString(2, kc.getKabupatenKota());
            ps.setString(3, kc.getProvinsi());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    kc.setIdKecamatan(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Kecamatan> findAll() throws SQLException {
        String sql = "SELECT id_kecamatan, nama_kecamatan, kabupaten_kota, provinsi FROM kecamatan ORDER BY id_kecamatan";
        List<Kecamatan> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatKecamatan(rs));
            }
        }
        return isiData;
    }

    @Override
    public Kecamatan findById(int id_kecamatan) throws SQLException {
        String sql = "SELECT id_kecamatan, nama_kecamatan, kabupaten_kota, provinsi FROM kecamatan WHERE id_kecamatan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kecamatan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatKecamatan(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(Kecamatan kc) throws SQLException {
        String sql = "UPDATE kecamatan SET nama_kecamatan = ?, kabupaten_kota = ?, provinsi = ? WHERE id_kecamatan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kc.getNamaKecamatan());
            ps.setString(2, kc.getKabupatenKota());
            ps.setString(3, kc.getProvinsi());
            ps.setInt(4, kc.getIdKecamatan());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Kecamatan Dengan Id " + kc.getIdKecamatan() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_kecamatan) throws SQLException {
        String sql = "DELETE FROM kecamatan WHERE id_kecamatan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kecamatan);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Kecamatan Dengan Id " + id_kecamatan + " Tidak Di Temukan");
            }
        }
    }

    private Kecamatan buatKecamatan(ResultSet rs) throws SQLException {
        return new Kecamatan(
                rs.getInt("id_kecamatan"),
                rs.getString("nama_kecamatan"),
                rs.getString("kabupaten_kota"),
                rs.getString("provinsi"));
    }
}
