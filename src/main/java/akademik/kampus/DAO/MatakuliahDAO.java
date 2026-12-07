package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Matakuliah;

public interface MatakuliahDAO {
    void inser(Matakuliah mk) throws SQLException;

    List<Matakuliah> findAll() throws SQLException;

    Matakuliah findByKodeMk(String kode_mk) throws SQLException;

    void update(Matakuliah mk) throws SQLException;

    void delete(String kode_mk) throws SQLException;
}
