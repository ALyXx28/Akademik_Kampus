package akademik.kampus.DAO.DAOImpl;

// Import library Java
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.time.Year;

//relasi mahasiswa
import akademik.kampus.Model.Mahasiswa;
import akademik.kampus.Model.AsalSekolah;

//relasi antar table mahasiswa/matakuliah/pengampu_matakuliah/dosen
import akademik.kampus.Model.Kecamatan;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.Matakuliah;
import akademik.kampus.Model.Nilai;
import akademik.kampus.Model.KategoriMatakuliah;
import akademik.kampus.Model.Kurikulum;

//relasi pengampu matakuliah
import akademik.kampus.Model.PengampuMatakuliah;
import akademik.kampus.Model.Dosen;
import akademik.kampus.Model.BidangIlmu;
import akademik.kampus.Model.PangkatAkademik;
import akademik.kampus.Model.Golongan;

import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.MethodClass.JenisKelamin;
import akademik.kampus.DAO.NilaiDAO;

public class NilaiDAOImpl implements NilaiDAO {
        private static final String SELECT_JOIN = "SELECT n.id_nilai, n.tahun_akademik AS nilai_tahun_akademik, " +
                        "n.semester_akademik AS nilai_semester_akademik, " +
                        "n.nilai_tugas, n.nilai_uts, n.nilai_uas, n.nilai_angka, n.nilai_huruf, n.bobot, " +
                        "m.nim, m.nama_mahasiswa, m.jenis_kelamin AS mhs_jenis_kelamin, " +
                        "m.tempat_lahir AS mhs_tempat_lahir, m.tanggal_lahir AS mhs_tanggal_lahir, " +
                        "m.alamat AS mhs_alamat, m.tahun_masuk, m.status_mahasiswa, " +
                        "m.no_hp AS mhs_no_hp, m.email AS mhs_email, " +
                        "k.id_kecamatan AS mhs_id_kecamatan, k.nama_kecamatan AS mhs_nama_kecamatan, " +
                        "k.kabupaten_kota AS mhs_kabupaten_kota, k.provinsi AS mhs_provinsi, " +
                        "j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, " +
                        "j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, " +
                        "s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, " +
                        "s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, " +
                        "sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, " +
                        "sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi, " +
                        "mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, " +
                        "km.id_kategori, km.nama_kategori, " +
                        "kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, " +
                        "jk.id_jurusan AS kjrs_id_jurusan, jk.kode_jurusan AS kjrs_kode_jurusan, " +
                        "jk.nama_jurusan AS kjrs_nama_jurusan, jk.jenjang AS kjrs_jenjang, " +
                        "pm.id_pengampu, pm.tahun_akademik AS pm_tahun_akademik, " +
                        "pm.semester_akademik AS pm_semester_akademik, " +
                        "d.nidn, d.nama_dosen, d.jenis_kelamin AS dsn_jenis_kelamin, " +
                        "d.tempat_lahir AS dsn_tempat_lahir, d.tanggal_lahir AS dsn_tanggal_lahir, " +
                        "d.alamat AS dsn_alamat, d.no_hp AS dsn_no_hp, d.email AS dsn_email, " +
                        "jpm.id_jurusan AS djrs_id_jurusan, jpm.kode_jurusan AS djrs_kode_jurusan, " +
                        "jpm.nama_jurusan AS djrs_nama_jurusan, jpm.jenjang AS djrs_jenjang, " +
                        "bi.id_bidang, bi.nama_bidang, " +
                        "p.id_pangkat, p.nama_pangkat, " +
                        "g.id_golongan, g.kode_golongan, g.keterangan " +
                        "FROM nilai n " +
                        "JOIN mahasiswa m ON n.nim = m.nim " +
                        "JOIN kecamatan k ON m.id_kecamatan = k.id_kecamatan " +
                        "JOIN jurusan j ON m.id_jurusan = j.id_jurusan " +
                        "JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah " +
                        "JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan " +
                        "JOIN pengampu_matakuliah pm ON n.id_pengampu = pm.id_pengampu " +
                        "JOIN dosen d ON pm.nidn = d.nidn " +
                        "JOIN jurusan jpm ON d.id_jurusan = jpm.id_jurusan " +
                        "JOIN bidang_ilmu bi ON d.id_bidang = bi.id_bidang " +
                        "JOIN pangkat_akademik p ON d.id_pangkat = p.id_pangkat " +
                        "JOIN golongan g ON d.id_golongan = g.id_golongan " +
                        "JOIN matakuliah mk ON pm.kode_mk = mk.kode_mk " +
                        "JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori " +
                        "JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum " +
                        "JOIN jurusan jk ON kr.id_jurusan = jk.id_jurusan";

        @Override
        public void insert(Nilai n) throws SQLException {
                String sql = "INSERT INTO nilai (nim, kode_mk, id_pengampu, tahun_akademik, semester_akademik, nilai_tugas, nilai_uts, nilai_uas, nilai_angka, nilai_huruf, bobot) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                        ps.setString(1, n.getMahasiswa().getNim());
                        ps.setString(2, n.getMataKuliah().getKodeMk());
                        ps.setInt(3, n.getPengampuMatakuliah().getIdPengampu());
                        ps.setInt(4, n.getTahunAkademik().getValue());
                        ps.setInt(5, n.getSemesterAkademik());
                        ps.setBigDecimal(6, n.getNilaiTugas());
                        ps.setBigDecimal(7, n.getNilaiUts());
                        ps.setBigDecimal(8, n.getNilaiUas());
                        ps.setBigDecimal(9, n.getNilaiAngka());
                        ps.setString(10, n.getNilaiHuruf());
                        ps.setBigDecimal(11, n.getBobot());
                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {
                                if (rs.next()) {
                                        n.setIdNilai(rs.getInt(1));
                                }
                        }
                }
        }

        @Override
        public List<Nilai> findAll() throws SQLException {
                String sql = SELECT_JOIN + " ORDER BY n.id_nilai";
                List<Nilai> isiData = new ArrayList<>();

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql);
                                ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                                isiData.add(buatNilai(rs));
                        }
                }

                return isiData;
        }

        @Override
        public Nilai findById(int id_nilai) throws SQLException {
                String sql = SELECT_JOIN + " WHERE n.id_nilai = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setInt(1, id_nilai);

                        try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                        return buatNilai(rs);
                                }
                        }
                }

                return null;
        }

        @Override
        public void update(Nilai n) throws SQLException {
                String sql = "UPDATE nilai SET nim = ?, kode_mk = ?, id_pengampu = ?, tahun_akademik = ?, semester_akademik = ?, nilai_tugas = ?, nilai_uts = ?, nilai_uas = ?, nilai_angka = ?, nilai_huruf = ?, bobot = ? WHERE id_nilai = ?";
                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, n.getMahasiswa().getNim());
                        ps.setString(2, n.getMataKuliah().getKodeMk());
                        ps.setInt(3, n.getPengampuMatakuliah().getIdPengampu());
                        ps.setInt(4, n.getTahunAkademik().getValue());
                        ps.setInt(5, n.getSemesterAkademik());
                        ps.setBigDecimal(6, n.getNilaiTugas());
                        ps.setBigDecimal(7, n.getNilaiUts());
                        ps.setBigDecimal(8, n.getNilaiUas());
                        ps.setBigDecimal(9, n.getNilaiAngka());
                        ps.setString(10, n.getNilaiHuruf());
                        ps.setBigDecimal(11, n.getBobot());
                        ps.setInt(12, n.getIdNilai());
                        int baris = ps.executeUpdate();
                        if (baris == 0) {
                                throw new SQLException("Nilai Dengan Id " + n.getIdNilai() + " Tidak Di Temukan");
                        }
                }
        }

        @Override
        public void delete(int id_nilai) throws SQLException {
                String sql = "DELETE FROM nilai WHERE id_nilai = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                                PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setInt(1, id_nilai);
                        int baris = ps.executeUpdate();
                        if (baris == 0) {
                                throw new SQLException("Nilai Dengan Id " + id_nilai + " Tidak Di Temukan");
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

        private Kecamatan buatKecamatan(ResultSet rs, String alias) throws SQLException {
                return new Kecamatan(
                                rs.getInt(alias + "id_kecamatan"),
                                rs.getString(alias + "nama_kecamatan"),
                                rs.getString(alias + "kabupaten_kota"),
                                rs.getString(alias + "provinsi"));
        }

        private Nilai buatNilai(ResultSet rs) throws SQLException {

                char jenisKelaminMahasiswa = JenisKelamin.validasiJenisKelamin(
                                rs.getString("mhs_jenis_kelamin"), "Mahasiswa Dengan Nim", rs.getString("nim"));
                char jenisKelaminDosen = JenisKelamin.validasiJenisKelamin(
                                rs.getString("dsn_jenis_kelamin"), "Dosen Dengan Nidn", rs.getString("nidn"));

                Jurusan jurusanMahasiswa = buatJurusan(rs, "mhs_");
                Jurusan jurusanDosen = buatJurusan(rs, "djrs_");
                Jurusan jurusanKurikulum = buatJurusan(rs, "kjrs_");

                Kecamatan kecamatanMahasiswa = buatKecamatan(rs, "mhs_");
                Kecamatan kecamatanAsalSekolah = buatKecamatan(rs, "sek_");

                AsalSekolah asalSekolah = new AsalSekolah(
                                rs.getInt("mhs_id_sekolah"),
                                rs.getString("mhs_npsn"),
                                rs.getString("mhs_nama_sekolah"),
                                rs.getString("mhs_jenis_sekolah"),
                                kecamatanAsalSekolah);

                Mahasiswa mahasiswa = new Mahasiswa(
                                rs.getString("nim"),
                                rs.getString("nama_mahasiswa"),
                                jenisKelaminMahasiswa,
                                rs.getString("mhs_tempat_lahir"),
                                rs.getDate("mhs_tanggal_lahir").toLocalDate(),
                                rs.getString("mhs_alamat"),
                                kecamatanMahasiswa,
                                jurusanMahasiswa,
                                asalSekolah,
                                Year.of(rs.getInt("tahun_masuk")),
                                rs.getString("status_mahasiswa"),
                                rs.getString("mhs_no_hp"),
                                rs.getString("mhs_email"));

                BidangIlmu bidangIlmu = new BidangIlmu(
                                rs.getInt("id_bidang"),
                                rs.getString("nama_bidang"));

                PangkatAkademik pangkatAkademik = new PangkatAkademik(
                                rs.getInt("id_pangkat"),
                                rs.getString("nama_pangkat"));

                Golongan golongan = new Golongan(
                                rs.getInt("id_golongan"),
                                rs.getString("kode_golongan"),
                                rs.getString("keterangan"));

                Dosen dosen = new Dosen(
                                rs.getString("nidn"),
                                rs.getString("nama_dosen"),
                                jenisKelaminDosen,
                                rs.getString("dsn_tempat_lahir"),
                                rs.getDate("dsn_tanggal_lahir").toLocalDate(),
                                rs.getString("dsn_alamat"),
                                rs.getString("dsn_no_hp"),
                                rs.getString("dsn_email"),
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

                PengampuMatakuliah pengampuMatakuliah = new PengampuMatakuliah(
                                rs.getInt("id_pengampu"),
                                dosen,
                                matakuliah,
                                Year.of(rs.getInt("pm_tahun_akademik")),
                                rs.getInt("pm_semester_akademik"));

                String huruf = rs.getString("nilai_huruf");
                if (huruf == null || huruf.isBlank()) {
                        throw new SQLException("Nilai Huruf Dengan Id " + rs.getInt("id_nilai") + " Tidak Di Temukan!");
                }
                String nilaiHuruf = huruf.trim();

                return new Nilai(
                                rs.getInt("id_nilai"),
                                mahasiswa,
                                matakuliah,
                                pengampuMatakuliah,
                                Year.of(rs.getInt("nilai_tahun_akademik")),
                                rs.getInt("nilai_semester_akademik"),
                                rs.getBigDecimal("nilai_tugas"),
                                rs.getBigDecimal("nilai_uts"),
                                rs.getBigDecimal("nilai_uas"),
                                rs.getBigDecimal("nilai_angka"),
                                nilaiHuruf,
                                rs.getBigDecimal("bobot"));
        }
}
