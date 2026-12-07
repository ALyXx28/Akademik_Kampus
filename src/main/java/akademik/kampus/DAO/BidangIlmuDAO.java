package akademik.kampus.DAO;

import java.sql.*;
import java.util.List;

import akademik.kampus.Model.BidangIlmu;

public interface BidangIlmuDAO {
    void insert(BidangIlmu bi) throws SQLException;

    List<BidangIlmu> findAll() throws SQLException;

    BidangIlmu findById(int id_bidang) throws SQLException;

    void update(BidangIlmu bi) throws SQLException;

    void delete(int id_bidang) throws SQLException;
}
