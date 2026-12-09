package akademik.kampus.DAO.DAOImpl;

// Import library Java
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.time.Year;

//relasi mahasiswa
import akademik.kampus.Model.Mahasiswa;
import akademik.kampus.Model.AsalSekolah;

//relasi antar table mahasiswa/matakuliah/pemgampu_matakuliah/dosen
import akademik.kampus.Model.Kecamatan;
import akademik.kampus.Model.Jurusan;
import akademik.kampus.Model.Matakuliah;
import akademik.kampus.Model.KategoriMatakuliah;
import akademik.kampus.Model.Kurikulum;

//relasi matakuliah
import akademik.kampus.Model.Matakuliah;

//relasi pemgampu matakuliah
import akademik.kampus.Model.PengampuMatakuliah;
import akademik.kampus.Model.Dosen;
import akademik.kampus.Model.BidangIlmu;
import akademik.kampus.Model.PangkatAkademik;
import akademik.kampus.Model.Golongan;

import akademik.kampus.Database.DatabaseConnection;
import akademik.kampus.DAO.NilaiDAO;

public class NilaiDAOImpl implements NilaiDAO {
    private static final String SELECT_JOIN = "SELECT n.id_nilai, n.tahun_akademik, n.semester_akademik, n.nilai_tugas, n.nilai_uts, n.nilai_uas, n.nilai_angka, n.nilai_huruf, n.bobot, m.nim, m.nama_mahasiswa, m.jenis_kelamin, m.tempat_lahir, m.tanggal_lahir, m.alamat, m.tahun_masuk, m.status_mahasiswa, m.no_hp, m.email, k.id_kecamatan AS mhs_id_kecamatan, k.nama_kecamatan AS mhs_nama_kecamatan, k.kabupaten_kota AS mhs_kabupaten_kota, k.provinsi AS mhs_provinsi, j.id_jurusan AS mhs_id_jurusan, j.kode_jurusan AS mhs_kode_jurusan, j.nama_jurusan AS mhs_nama_jurusan, j.jenjang AS mhs_jenjang, s.id_sekolah AS mhs_id_sekolah, s.npsn AS mhs_npsn, s.nama_sekolah AS mhs_nama_sekolah, s.jenis_sekolah AS mhs_jenis_sekolah, sk.id_kecamatan AS sek_id_kecamatan, sk.nama_kecamatan AS sek_nama_kecamatan, sk.kabupaten_kota AS sek_kabupaten_kota, sk.provinsi AS sek_provinsi, mk.kode_mk, mk.nama_mk, mk.sks, mk.semester, km.id_kategori, km.nama_kategori, kr.id_kurikulum, kr.tahun_kurikulum, kr.nama_kurikulum, jk.id_jurusan AS kjrs_id_jurusan, jk.kode_jurusan AS kjrs_kode_jurusan, jk.nama_jurusan AS kjrs_nama_jurusan, jk.jenjang AS kjrs_jenjang, pm.id_pengampu, pm.tahun_akademik, pm.semester_akademik, d.nidn, d.nama_dosen, d.jenis_kelamin, d.tempat_lahir, d.alamat, d.no_hp, d.email, jpm.id_jurusan AS djrs_id_jurusan, jpm.kode_jurusan AS djrs_kode_jurusan, jpm.nama_jurusan AS djrs_nama_jurusan, jpm.jenjang AS djrs_jenjang, bi.id_bidang, p.id_pangkat, p.nama_pangkat, g.id_golongan, g.kode_golongan, g.keterangan FROM nilai n JOIN mahasiswa m ON n.nim = m.nim JOIN kecamatan k ON m.id_kecamatan = k.id_kecamatan JOIN jurusan j ON m.id_jurusan = j.id_jurusan JOIN asal_sekolah s ON m.id_sekolah = s.id_sekolah JOIN kecamatan sk ON s.id_kecamatan = sk.id_kecamatan JOIN pengampu_matakuliah pm ON n.id_pengampu = pm.id_pengampu JOIN dosen d ON pm.nidn = d.nidn JOIN jurusan jpm ON d.id_jurusan = jpm.id_jurusan JOIN bidang_ilmu bi ON d.id_bidang = bi.id_bidang JOIN pangkat_akademik p ON d.id_pangkat = p.id_pangkat JOIN golongan g ON d.id_golongan = g.id_golongan JOIN matakuliah mk ON pm.kode_mk = mk.kode_mk JOIN kategori_matakuliah km ON mk.id_kategori = km.id_kategori JOIN kurikulum kr ON mk.id_kurikulum = kr.id_kurikulum JOIN jurusan jk ON kr.id_jurusan = jk.id_jurusan";

        public void insert() {
        
    }

    public void findAll() {
        
    }

    public void findById() {
        
    }

    public void update() {
        
    }

    public void delete() {
        
    }

    public void buatJurusan() {
        
    }

    public void buatKecamatan() {
        
    }

    public void buatNilai() {
        
    }
}
