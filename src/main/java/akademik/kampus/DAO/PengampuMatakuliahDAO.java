package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.PengampuMatakuliah;

public interface PengampuMatakuliahDAO {
    void insert(PengampuMatakuliah pm) throws SQLException;

    List<PengampuMatakuliah> findAll() throws SQLException;

    PengampuMatakuliah findById(int id_pengampu) throws SQLException;

    public void update(PengampuMatakuliah pm) throws SQLException;

    public void delete(int id_pengampu) throws SQLException;
}
