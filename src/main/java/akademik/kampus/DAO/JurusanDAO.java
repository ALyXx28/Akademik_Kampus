package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Jurusan;

public interface JurusanDAO {
    void insert(Jurusan j) throws SQLException;

    List<Jurusan> findAll() throws SQLException;

    Jurusan findById(int id_jurusan) throws SQLException;

    void update(Jurusan j) throws SQLException;

    void delete(int id_jurusan) throws SQLException;
}
