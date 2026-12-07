package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Golongan;

public interface GolonganDAO {
    void insert(Golongan g) throws SQLException;

    List<Golongan> findAll() throws SQLException;

    Golongan findById(int id_golongan) throws SQLException;

    void update(Golongan g) throws SQLException;

    void delete(int id_golongan) throws SQLException;
}
