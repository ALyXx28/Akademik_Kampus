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

}
