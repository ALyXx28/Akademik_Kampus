package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.JurusanDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Jurusan;

public class JurusanDAOImpl implements JurusanDAO {
    @Override
    public void insert(Jurusan j) throws SQLException {
        String sql = "INSERT INTO jurusan (kode_jurusan, nama_jurusan, jenjang) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, j.getKodeJurusan());
            ps.setString(2, j.getNamaJurusan());
            ps.setString(3, j.getJenjang());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    j.setIdJurusan(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Jurusan> findAll() throws SQLException {
        String sql = "SELECT id_jurusan, kode_jurusan, nama_jurusan, jenjang FROM jurusan ORDER BY id_jurusan";
        List<Jurusan> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatJurusan(rs));
            }
        }
        return isiData;
    }

    @Override
    public Jurusan findById(int id_jurusan) throws SQLException {
        String sql = "SELECT id_jurusan, kode_jurusan, nama_jurusan, jenjang FROM jurusan WHERE id_jurusan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_jurusan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatJurusan(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(Jurusan j) throws SQLException {
        String sql = "UPDATE jurusan SET kode_jurusan = ?, nama_jurusan = ?, jenjang = ? WHERE id_jurusan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, j.getKodeJurusan());
            ps.setString(2, j.getNamaJurusan());
            ps.setString(3, j.getJenjang());
            ps.setInt(4, j.getIdJurusan());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Jurusan Dengan Id " + j.getIdJurusan() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_jurusan) throws SQLException {
        String sql = "DELETE FROM jurusan WHERE id_jurusan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_jurusan);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Jurusan Dengan Id " + id_jurusan + " Tidak Di Temukan");
            }
        }
    }

    private Jurusan buatJurusan(ResultSet rs) throws SQLException {
        return new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));
    }
}
