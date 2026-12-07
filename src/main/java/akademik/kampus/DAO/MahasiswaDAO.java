package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Mahasiswa;

public interface MahasiswaDAO {
    void insert(Mahasiswa m) throws SQLException;

    List<Mahasiswa> findAll() throws SQLException;

    Mahasiswa findByNim(String nim) throws SQLException;

    void update(Mahasiswa m) throws SQLException;

    void delete(String nim) throws SQLException;
}
