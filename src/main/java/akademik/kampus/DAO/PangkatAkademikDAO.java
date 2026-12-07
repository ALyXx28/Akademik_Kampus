package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.PangkatAkademik;

public interface PangkatAkademikDAO {
    void insert(PangkatAkademik pk) throws SQLException;

    List<PangkatAkademik> findAll() throws SQLException;

    PangkatAkademik findById(int id_pangkat) throws SQLException;

    void update(PangkatAkademik pk) throws SQLException;

    void delete(int id_pangkat) throws SQLException;

}
