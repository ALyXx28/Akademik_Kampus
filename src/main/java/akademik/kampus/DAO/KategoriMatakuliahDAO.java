package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.KategoriMatakuliah;

public interface KategoriMatakuliahDAO {
    void insert(KategoriMatakuliah km) throws SQLException;

    List<KategoriMatakuliah> findAll() throws SQLException;

    KategoriMatakuliah findById(int id_kategori) throws SQLException;

    void update(KategoriMatakuliah km) throws SQLException;

    void delete(int id_kategori) throws SQLException;
}
