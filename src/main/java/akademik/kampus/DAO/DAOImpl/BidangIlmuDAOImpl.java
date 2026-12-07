package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.BidangIlmuDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.BidangIlmu;

public class BidangIlmuDAOImpl implements BidangIlmuDAO {
    @Override
    public void insert(BidangIlmu bi) throws SQLException {
        String sql = "INSERT INTO bidang_ilmu (nama_bidang) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, bi.getNamaBidang());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    bi.setIdBidang(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<BidangIlmu> findAll() throws SQLException {
        String sql = "SELECT id_bidang, nama_bidang FROM bidang_ilmu ORDER BY id_bidang";
        List<BidangIlmu> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatBidangIlmu(rs));
            }
        }

        return isiData;
    }

    @Override
    public BidangIlmu findById(int id_bidang) throws SQLException {
        String sql = "SELECT id_bidang, nama_bidang FROM bidang_ilmu WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_bidang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatBidangIlmu(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(BidangIlmu bi) throws SQLException {
        String sql = "UPDATE bidang_ilmu SET nama_bidang = ? WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bi.getNamaBidang());
            ps.setInt(2, bi.getIdBidang());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Bidang Ilmu Dengan Id " + bi.getIdBidang() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_bidang) throws SQLException {
        String sql = "DELETE FROM bidang_ilmu WHERE id_bidang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_bidang);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Bidang Ilmu Dengan Id " + id_bidang + " Tidak Di Temukan");
            }
        }
    }

    private BidangIlmu buatBidangIlmu(ResultSet rs) throws SQLException {
        return new BidangIlmu(
                rs.getInt("id_bidang"),
                rs.getString("nama_bidang"));
    }
}
