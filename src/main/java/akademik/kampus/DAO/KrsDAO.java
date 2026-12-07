package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Krs;

public interface KrsDAO {
    void insert(Krs k) throws SQLException;

    List<Krs> findAll() throws SQLException;

    Krs findById(int id_krs) throws SQLException;

    void update(Krs k) throws SQLException;

    void delete(int id_krs) throws SQLException;
}
