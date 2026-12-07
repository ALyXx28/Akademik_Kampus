package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.Kurikulum;

public interface KurikulumDAO {
    void insert(Kurikulum kr) throws SQLException;

    List<Kurikulum> findAll() throws SQLException;

    Kurikulum findById(int id_kurikulum) throws SQLException;

    void update(Kurikulum kr) throws SQLException;

    void delete(int id_kurikulum) throws SQLException;
}
