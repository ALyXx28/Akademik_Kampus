package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.List;

import akademik.kampus.DAO.MatakuliahDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.KategoriMatakuliah;
import akademik.kampus.Model.Kurikulum;
import akademik.kampus.Model.Matakuliah;

import java.util.ArrayList;
import java.time.Year;

public class MatakuliahDAOImpl implements MatakuliahDAO {
    private static final String SELECT_JOIN =
            "SELECT mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, " +
            "km.id_kategori, km.nama_kategori, " +
            "kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, " +
            "j.id_jurusan, j.kode_jurusan, j.nama_jurusan, j.jenjang " +
            "FROM matakuliah mk " +
            "JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori " +
            "JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum " +
            "JOIN jurusan j ON kr.id_jurusan = j.id_jurusan";

    @Override
    public void inser(Matakuliah mk) throws SQLException {
        String sql = "INSERT INTO matakuliah (kode_mk, nama_mk, sks, semester, id_kategori, id_kurikulum) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mk.getKodeMk());
            ps.setString(2, mk.getNamaMk());
            ps.setInt(3, mk.getSks());
            ps.setInt(4, mk.getSemester());
            ps.setInt(5, mk.getKategoriMatakuliah().getIdKategori());
            ps.setInt(6, mk.getKurikulum().getIdKurikulum());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Matakuliah> findAll() throws SQLException {
        String sql = SELECT_JOIN + " ORDER BY mk.kode_mk";

        List<Matakuliah> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatMatakuliah(rs));
            }
        }

        return isiData;
    }

    @Override
    public Matakuliah findByKodeMk(String kode_mk) throws SQLException {
        String sql = SELECT_JOIN + " WHERE mk.kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode_mk);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatMatakuliah(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Matakuliah mk) throws SQLException {
        String sql = "UPDATE matakuliah SET nama_mk = ?, sks = ?, semester = ?, id_kategori = ?, id_kurikulum = ? WHERE kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mk.getNamaMk());
            ps.setInt(2, mk.getSks());
            ps.setInt(3, mk.getSemester());
            ps.setInt(4, mk.getKategoriMatakuliah().getIdKategori());
            ps.setInt(5, mk.getKurikulum().getIdKurikulum());
            ps.setString(6, mk.getKodeMk());

            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Matakuliah Dengan Kode Matakuliah " + mk.getKodeMk() + " Tidak Di Temukan!");
            }
        }
    }

    @Override
    public void delete(String kode_mk) throws SQLException {
        String sql = "DELETE FROM matakuliah WHERE kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode_mk);

            int baris = ps.executeUpdate();
            if (baris == 0) {
                throw new SQLException("Matakuliah Dengan Kode Matakuliah " + kode_mk + " Tidak Di Temukan!");
            }
        }
    }

    public Matakuliah buatMatakuliah(ResultSet rs) throws SQLException {
        Jurusan jurusan = new Jurusan(
                rs.getInt("id_jurusan"),
                rs.getString("kode_jurusan"),
                rs.getString("nama_jurusan"),
                rs.getString("jenjang"));

        KategoriMatakuliah kategoriMatakuliah = new KategoriMatakuliah(
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"));

        Kurikulum kurikulum = new Kurikulum(
                rs.getInt("id_kurikulum"),
                Year.of(rs.getInt("tahun_kurikulum")),
                rs.getString("nama_kurikulum"),
                jurusan);

        return new Matakuliah(
                rs.getString("kode_mk"),
                rs.getString("nama_mk"),
                rs.getInt("sks"),
                rs.getInt("semester"),
                kategoriMatakuliah,
                kurikulum);
    }
}
