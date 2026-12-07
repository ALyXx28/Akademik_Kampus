package akademik.kampus.DAO.DAOImpl;

import java.util.List;

import akademik.kampus.DAO.BeasiswaDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Beasiswa;

import java.sql.*;
import java.util.ArrayList;

public class BeasiswaDAOImpl implements BeasiswaDAO {
    @Override
    public void insert(Beasiswa bs) throws SQLException {
        String sql = "INSERT INTO beasiswa (nama_beasiswa, penyelenggara, keterangan) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, bs.getNamaBeasiswa());
            ps.setString(2, bs.getPenyelenggara());
            ps.setString(3, bs.getKeterangan());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    bs.setIdBeasiswa(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Beasiswa> findAll() throws SQLException {
        String sql = "SELECT id_beasiswa, nama_beasiswa, penyelenggara, keterangan FROM beasiswa ORDER BY id_beasiswa";
        List<Beasiswa> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatBeasiswa(rs));
            }
        }
        return isiData;
    }

    @Override
    public Beasiswa findById(int id_beasiswa) throws SQLException {
        String sql = "SELECT id_beasiswa, nama_beasiswa, penyelenggara, keterangan FROM beasiswa where id_beasiswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_beasiswa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatBeasiswa(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Beasiswa bs) throws SQLException {
        String sql = "UPDATE beasiswa SET nama_beasiswa = ?, penyelenggara = ?, keterangan = ? WHERE id_beasiswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bs.getNamaBeasiswa());
            ps.setString(2, bs.getPenyelenggara());
            ps.setString(3, bs.getKeterangan());
            ps.setInt(4, bs.getIdBeasiswa());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Beasiswa Dengan Id " + bs.getIdBeasiswa() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_beasiswa) throws SQLException {
        String sql = "DELETE FROM beasiswa WHERE id_beasiswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_beasiswa);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Beasiswa Dengan Id " + id_beasiswa + " Tidak Di Temukan");
            }
        }
    }

    private Beasiswa buatBeasiswa(ResultSet rs) throws SQLException {
        return new Beasiswa(
                rs.getInt("id_beasiswa"),
                rs.getString("nama_beasiswa"),
                rs.getString("penyelenggara"),
                rs.getString("keterangan"));
    }
}
