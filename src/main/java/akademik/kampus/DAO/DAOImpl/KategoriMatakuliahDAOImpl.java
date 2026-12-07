package akademik.kampus.DAO.DAOImpl;

import java.util.List;

import akademik.kampus.DAO.KategoriMatakuliahDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.KategoriMatakuliah;

import java.sql.*;
import java.util.ArrayList;

public class KategoriMatakuliahDAOImpl implements KategoriMatakuliahDAO {

    @Override
    public void insert(KategoriMatakuliah km) throws SQLException {
        String sql = "INSERT INTO kategori_matakuliah (nama_kategori) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, km.getNamaKategori());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    km.setIdKategori(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<KategoriMatakuliah> findAll() throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_matakuliah ORDER BY id_kategori";
        List<KategoriMatakuliah> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatKategoriMatakuliah(rs));
            }
        }
        return isiData;
    }

    @Override
    public KategoriMatakuliah findById(int id_kategori) throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_matakuliah WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kategori);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatKategoriMatakuliah(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(KategoriMatakuliah km) throws SQLException {
        String sql = "UPDATE kategori_matakuliah SET nama_kategori = ? WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, km.getNamaKategori());
            ps.setInt(2, km.getIdKategori());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Kategori Matakuliah Dengan Id " + km.getIdKategori() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_kategori) throws SQLException {
        String sql = "DELETE FROM kategori_matakuliah WHERE id_kategori = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kategori);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Kategori Matakuliah Dengan Id " + id_kategori + " Tidak Di Temukan");
            }
        }
    }

    private KategoriMatakuliah buatKategoriMatakuliah(ResultSet rs) throws SQLException {
        return new KategoriMatakuliah(
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"));
    }
}
