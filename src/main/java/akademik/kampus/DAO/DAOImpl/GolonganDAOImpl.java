package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.GolonganDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Golongan;

public class GolonganDAOImpl implements GolonganDAO {
    @Override
    public void insert(Golongan g) throws SQLException {
        String sql = "INSERT INTO golongan (kode_golongan, keterangan) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, g.getKodeGolongan());
            ps.setString(2, g.getKeterangan());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    g.setIdGolongan(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Golongan> findAll() throws SQLException {
        String sql = "SELECT id_golongan, kode_golongan, keterangan FROM golongan ORDER BY id_golongan";
        List<Golongan> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatGolongan(rs));
            }
        }
        return isiData;
    }

    @Override
    public Golongan findById(int id_golongan) throws SQLException {
        String sql = "SELECT id_golongan, kode_golongan, keterangan FROM golongan WHERE id_golongan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_golongan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatGolongan(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(Golongan g) throws SQLException {
        String sql = "UPDATE golongan SET kode_golongan = ?, keterangan = ? WHERE id_golongan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, g.getKodeGolongan());
            ps.setString(2, g.getKeterangan());
            ps.setInt(3, g.getIdGolongan());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Golongan Dengan Id " + g.getIdGolongan() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_golongan) throws SQLException {
        String sql = "DELETE FROM golongan WHERE id_golongan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_golongan);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Golongan Dengan Id " + id_golongan + " Tidak Di Temukan");
            }
        }
    }

    private Golongan buatGolongan(ResultSet rs) throws SQLException {
        return new Golongan(
                rs.getInt("id_golongan"),
                rs.getString("kode_golongan"),
                rs.getString("keterangan"));
    }
}
