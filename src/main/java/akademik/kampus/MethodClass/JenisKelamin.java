package akademik.kampus.MethodClass;

import java.sql.SQLException;

public class JenisKelamin {
    public static char validasiJenisKelamin(String jk, String identitas, String nilaiIdentitas) throws SQLException {

        if (jk == null || jk.isBlank()) {
            throw new SQLException("Data Jenis Kelamin " + identitas + " " + nilaiIdentitas + " Tidak Di Temukan!");
        }

        return jk.trim().charAt(0);

    }
}
