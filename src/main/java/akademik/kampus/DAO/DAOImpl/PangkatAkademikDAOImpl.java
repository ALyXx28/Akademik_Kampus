package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.PangkatAkademikDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.PangkatAkademik;

public class PangkatAkademikDAOImpl implements PangkatAkademikDAO {
    @Override
    public void insert(PangkatAkademik pk) throws SQLException {
        String sql = "INSERT INTO pangkat_akademik (nama_pangkat) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pk.getNamaPangkat());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    pk.setIdPangkat(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<PangkatAkademik> findAll() throws SQLException {
        String sql = "SELECT id_pangkat, nama_pangkat FROM pangkat_akademik ORDER BY id_pangkat";
        List<PangkatAkademik> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatPangkatAkademik(rs));
            }
        }
        return isiData;
    }

    @Override
    public PangkatAkademik findById(int id_pangkat) throws SQLException {
        String sql = "SELECT id_pangkat, nama_pangkat FROM pangkat_akademik WHERE id_pangkat = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_pangkat);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatPangkatAkademik(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(PangkatAkademik pk) throws SQLException {
        String sql = "UPDATE pangkat_akademik SET nama_pangkat = ? WHERE id_pangkat = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pk.getNamaPangkat());
            ps.setInt(2, pk.getIdPangkat());
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Pangkat Dengan Id " + pk.getIdPangkat() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_pangkat) throws SQLException {
        String sql = "DELETE FROM pangkat_akademik WHERE id_pangkat = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_pangkat);
            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Pangkat Dengan Id " + id_pangkat + " Tidak Di Temukan");
            }
        }
    }

    private PangkatAkademik buatPangkatAkademik(ResultSet rs) throws SQLException {
        return new PangkatAkademik(
                rs.getInt("id_pangkat"),
                rs.getString("nama_pangkat"));
    }
}
