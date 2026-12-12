package akademik.kampus.DAO;

import java.util.List;
import java.sql.*;
import akademik.kampus.Model.PenerimaBeasiswa;

public interface PenerimaBeasiswaDAO {
    void insert(PenerimaBeasiswa pb) throws SQLException;

    List<PenerimaBeasiswa> findAll() throws SQLException;

    PenerimaBeasiswa findById(int id_penerima) throws SQLException;

    void update(PenerimaBeasiswa pb) throws SQLException;

    void delete(int id_penerima) throws SQLException;
}