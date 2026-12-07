package akademik.kampus.Model;

import java.time.Year;

public class PengampuMatakuliah {
    private int id_pengampu;
    private Dosen dosen;
    private Matakuliah matakuliah;
    private Year tahun_akademik;
    private int semester_akademik;

    public PengampuMatakuliah(int id_pengampu, Dosen dosen, Matakuliah matakuliah,
            Year tahun_akademik, int semester_akademik) {
        setIdPengampu(id_pengampu);
        setDosen(dosen);
        setMatakuliah(matakuliah);
        setTahunAkademik(tahun_akademik);
        setSemesterAkademik(semester_akademik);
    }

    public int getIdPengampu() {
        return id_pengampu;
    }

    public Dosen getDosen() {
        return dosen;
    }

    public Matakuliah getMatakuliah() {
        return matakuliah;
    }

    public Year getTahunAkademik() {
        return tahun_akademik;
    }

    public int getSemesterAkademik() {
        return semester_akademik;
    }

    public void setIdPengampu(int id_pengampu) {
        if (id_pengampu < 0) {
            throw new IllegalArgumentException("Id Pengampu Tidak Boleh Negatif!");
        }

        this.id_pengampu = id_pengampu;
    }

    public void setDosen(Dosen dosen) {
        if (dosen == null) {
            throw new IllegalArgumentException("Dosen Tidak Boleh Kosong!");
        }

        this.dosen = dosen;
    }

    public void setMatakuliah(Matakuliah matakuliah) {
        if (matakuliah == null) {
            throw new IllegalArgumentException("Matakuliah Tidak Boleh Kosong!");
        }

        this.matakuliah = matakuliah;
    }

    public void setTahunAkademik(Year tahun_akademik) {
        if (tahun_akademik == null) {
            throw new IllegalArgumentException("Tahun Akademik Tidak Boleh Kosong!");
        }

        if (tahun_akademik.isAfter(Year.now())) {
            throw new IllegalArgumentException("Tahun Akademik Tidak Boleh Di Masadepan!");
        }

        this.tahun_akademik = tahun_akademik;
    }

    public void setSemesterAkademik(int semester_akademik) {
        if (semester_akademik <= 0) {
            throw new IllegalArgumentException("Semester Akademik Tidak Boleh Negatif!");
        }

        this.semester_akademik = semester_akademik;
    }
}
