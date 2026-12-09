package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Nilai;

public interface NilaiDAO {
    void insert(Nilai n) throws SQLException;

    List<Nilai> findAll() throws SQLException;

    Nilai findById(int id_nilai) throws SQLException;

    void update(Nilai n) throws SQLException;

    void delete(int id_nilai) throws SQLException;
}
