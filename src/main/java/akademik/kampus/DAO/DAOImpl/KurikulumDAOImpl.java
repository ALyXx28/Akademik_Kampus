package akademik.kampus.DAO.DAOImpl;

import java.time.Year;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import akademik.kampus.DAO.KurikulumDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.Kurikulum;

public class KurikulumDAOImpl implements KurikulumDAO {
    private static final String SELECT_JOIN =
            "SELECT k.id_kurikulum, k.tahun_kurikulum, k.nama_kurikulum, " +
            "j.id_jurusan, j.kode_jurusan, j.nama_jurusan, j.jenjang " +
            "FROM kurikulum k " +
            "JOIN jurusan j ON k.id_jurusan = j.id_jurusan";

    @Override
    public void insert(Kurikulum kr) throws SQLException {
        String sql = "INSERT INTO kurikulum (tahun_kurikulum, nama_kurikulum, id_jurusan) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, kr.getTahunKurikulum().getValue());
            ps.setString(2, kr.getNamaKurikulum());
            ps.setInt(3, kr.getJurusan().getIdJurusan());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    kr.setIdKurikulum(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Kurikulum> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY k.id_kurikulum";
        List<Kurikulum> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatKurikulum(rs));
            }
        }
        return isiData;
    }

    @Override
    public Kurikulum findById(int id_kurikulum) throws SQLException {
        String sql = SELECT_JOIN + " WHERE k.id_kurikulum = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kurikulum);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatKurikulum(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Kurikulum kr) throws SQLException {
        String sql = "UPDATE kurikulum SET tahun_kurikulum = ?, nama_kurikulum = ?, id_jurusan = ? WHERE id_kurikulum = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kr.getTahunKurikulum().getValue());
            ps.setString(2, kr.getNamaKurikulum());
            ps.setInt(3, kr.getJurusan().getIdJurusan());
            ps.setInt(4, kr.getIdKurikulum());
            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Kurikulum Dengan Id " + kr.getIdKurikulum() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(int id_kurikulum) throws SQLException {
        String sql = "DELETE FROM kurikulum WHERE id_kurikulum = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_kurikulum);

            int baris = ps.executeUpdate();

            if (baris == 0) {
                throw new SQLException("Kurikulum Dengan Id " + id_kurikulum + " Tidak Di Temukan");
            }
        }
    }

    public Kurikulum buatKurikulum(ResultSet rs) throws SQLException {
        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        return new Kurikulum(
                rs.getInt("id_kurikulum"),
                Year.of(rs.getInt("tahun_kurikulum")),
                rs.getString("nama_kurikulum"),
                jurusan);
    }
}
