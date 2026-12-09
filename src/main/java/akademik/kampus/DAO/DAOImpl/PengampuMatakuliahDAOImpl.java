package akademik.kampus.DAO.DAOImpl;

import java.sql.*;
import java.util.List;

import akademik.kampus.DAO.PengampuMatakuliahDAO;
import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.Model.BidangIlmu;
import akademik.kampus.Model.Dosen;
import akademik.kampus.Model.Golongan;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.KategoriMatakuliah;
import akademik.kampus.Model.Kurikulum;
import akademik.kampus.Model.Matakuliah;
import akademik.kampus.Model.PangkatAkademik;
import akademik.kampus.Model.PengampuMatakuliah;

import java.util.ArrayList;
import java.time.Year;

public class PengampuMatakuliahDAOImpl implements PengampuMatakuliahDAO {

        private static final String SELECT_JOIN =
                        "SELECT pm.id_pengampu, pm.tahun_akademik, pm.semester_akademik, " +
                        "d.nidn, d.nama_dosen, d.jenis_kelamin, d.tempat_lahir, d.tanggal_lahir, " +
                        "d.alamat, d.no_hp, d.email, " +
                        "j.id_jurusan AS djrs_id_jurusan, j.kode_jurusan AS djrs_kode_jurusan, " +
                        "j.nama_jurusan AS djrs_nama_jurusan, j.jenjang AS djrs_jenjang, " +
                        "bi.id_bidang, bi.nama_bidang, " +
                        "p.id_pangkat, p.nama_pangkat, " +
                        "g.id_golongan, g.kode_golongan, g.keterangan, " +
                        "mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, " +
                        "km.id_kategori, km.nama_kategori, " +
                        "kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, " +
                        "jk.id_jurusan AS kjrs_id_jurusan, jk.kode_jurusan AS kjrs_kode_jurusan, " +
                        "jk.nama_jurusan AS kjrs_nama_jurusan, jk.jenjang AS kjrs_jenjang " +
                        "FROM pengampu_matakuliah pm " +
                        "JOIN dosen d ON pm.nidn = d.nidn " +
                        "JOIN jurusan j ON d.id_jurusan = j.id_jurusan " +
                        "JOIN bidang_ilmu bi ON d.id_bidang = bi.id_bidang " +
                        "JOIN pangkat_akademik p ON d.id_pangkat = p.id_pangkat " +
                        "JOIN golongan g ON d.id_golongan = g.id_golongan " +
                        "JOIN matakuliah mk ON pm.kode_mk = mk.kode_mk " +
                        "JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori " +
                        "JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum " +
                        "JOIN jurusan jk ON kr.id_jurusan = jk.id_jurusan";

        @Override
        public void insert(PengampuMatakuliah pm) throws SQLException {
                String sql = "INSERT INTO pengampu_matakuliah (id_pengampu, nidn, kode_mk, tahun_akademik, semester_akademik) VALUES (?, ?, ?, ?)";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                        ps.setString(1, pm.getDosen().getNidn());
                        ps.setString(2, pm.getMatakuliah().getKodeMk());
                        ps.setInt(3, pm.getTahunAkademik().getValue());
                        ps.setInt(4, pm.getSemesterAkademik());
                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {
                                if (rs.next()) {
                                        pm.setIdPengampu(rs.getInt(1));
                                }
                        }
                }
        }

        @Override
        public List<PengampuMatakuliah> findAll() throws SQLException {
                String sql = SELECT_JOIN + " ORDER BY pm.id_pengampu";

                List<PengampuMatakuliah> isiData = new ArrayList<>();

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql);
                                ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                                isiData.add(buatPengampuMatakuliah(rs));
                        }
                }

                return isiData;
        }

        @Override
        public PengampuMatakuliah findById(int id_pengampu) throws SQLException {
                String sql = SELECT_JOIN + " WHERE pm.id_pengampu = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setInt(1, id_pengampu);

                        try (ResultSet rs = ps.executeQuery();) {
                                if (rs.next()) {
                                        return buatPengampuMatakuliah(rs);
                                }
                        }
                }

                return null;
        }

        @Override
        public void update(PengampuMatakuliah pm) throws SQLException {
                String sql = "UPDATE pengampu_matakuliah SET nidn = ?, kode_mk = ?, tahun_akademik = ?, semester_akademik = ? WHERE id_pengampu = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, pm.getDosen().getNidn());
                        ps.setString(2, pm.getMatakuliah().getKodeMk());
                        ps.setInt(3, pm.getTahunAkademik().getValue());
                        ps.setInt(4, pm.getSemesterAkademik());
                        ps.setInt(5, pm.getIdPengampu());

                        int baris = ps.executeUpdate();
                        if (baris == 0) {
                                throw new SQLException("Pengampu Matakuliah Dengan " + pm.getIdPengampu()
                                                + " Tidak Di Temukan");
                        }
                }
        }

        @Override
        public void delete(int id_pengampu) throws SQLException {
                String sql = "DELETE FROM pengampu_matakuliah WHERE id_pengampu = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setInt(1, id_pengampu);
                        int baris = ps.executeUpdate();
                        if (baris == 0) {
                                throw new SQLException(
                                                "Pegampu Matakuliah Dengan " + id_pengampu + " Tidak Di Temukan");
                        }
                }
        }

        private Jurusan buatJurusan(ResultSet rs, String alias) throws SQLException {
                return new Jurusan(
                                rs.getInt(alias + "id_jurusan"),
                                rs.getString(alias + "kode_jurusan"),
                                rs.getString(alias + "nama_jurusan"),
                                rs.getString(alias + "jenjang"));
        }

        private PengampuMatakuliah buatPengampuMatakuliah(ResultSet rs) throws SQLException {
                Jurusan jurusanDosen = buatJurusan(rs, "djrs_");
                Jurusan jurusanKurikulum = buatJurusan(rs, "kjrs_");

                String jk = rs.getString("jenis_kelamin");
                if (jk == null || jk.isBlank()) {
                        throw new SQLException("Data Jenis Kelamin Dosen Dengan Nidn " + rs.getString("nidn")
                                        + " Tidak Di Temukan!");
                }
                char jenisKelamin = jk.trim().charAt(0);

                Golongan golongan = new Golongan(
                                rs.getInt("id_golongan"),
                                rs.getString("kode_golongan"),
                                rs.getString("keterangan"));

                BidangIlmu bidangIlmu = new BidangIlmu(
                                rs.getInt("id_bidang"),
                                rs.getString("nama_bidang"));

                PangkatAkademik pangkatAkademik = new PangkatAkademik(
                                rs.getInt("id_pangkat"),
                                rs.getString("nama_pangkat"));

                Dosen dosen = new Dosen(
                                rs.getString("nidn"),
                                rs.getString("nama_dosen"),
                                jenisKelamin,
                                rs.getString("tempat_lahir"),
                                rs.getDate("tanggal_lahir").toLocalDate(),
                                rs.getString("alamat"),
                                rs.getString("no_hp"),
                                rs.getString("email"),
                                jurusanDosen,
                                bidangIlmu,
                                pangkatAkademik,
                                golongan);

                KategoriMatakuliah kategoriMatakuliah = new KategoriMatakuliah(
                                rs.getInt("id_kategori"),
                                rs.getString("nama_kategori"));

                Kurikulum kurikulum = new Kurikulum(
                                rs.getInt("id_kurikulum"),
                                Year.of(rs.getInt("tahun_kurikulum")),
                                rs.getString("nama_kurikulum"),
                                jurusanKurikulum);

                Matakuliah matakuliah = new Matakuliah(
                                rs.getString("kode_mk"),
                                rs.getString("nama_mk"),
                                rs.getInt("sks"),
                                rs.getInt("semester"),
                                kategoriMatakuliah,
                                kurikulum);

                return new PengampuMatakuliah(
                                rs.getInt("id_pengampu"),
                                dosen,
                                matakuliah,
                                Year.of(rs.getInt("tahun_akademik")),
                                rs.getInt("semester_akademik"));
        }
}
