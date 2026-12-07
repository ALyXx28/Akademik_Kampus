package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.AsalSekolah;

public interface AsalSekolahDAO {
    void insert(AsalSekolah as) throws SQLException;

    List<AsalSekolah> findAll() throws SQLException;

    AsalSekolah findById(int id_sekolah) throws SQLException;

    void update(AsalSekolah as) throws SQLException;

    void delete(int id_sekolah) throws SQLException;
}
