package entity;

public class Jadwal {

    private int id;
    private String hari;
    private String jam;
    private String mataPelajaran;
    private String guru;

    public Jadwal() {
    }

    public Jadwal(int id, String hari, String jam, String mataPelajaran, String guru) {
        this.id = id;
        this.hari = hari;
        this.jam = jam;
        this.mataPelajaran = mataPelajaran;
        this.guru = guru;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public String getJam() {
        return jam;
    }

    public void setJam(String jam) {
        this.jam = jam;
    }

    public String getMataPelajaran() {
        return mataPelajaran;
    }

    public void setMataPelajaran(String mataPelajaran) {
        this.mataPelajaran = mataPelajaran;
    }

    public String getGuru() {
        return guru;
    }

    public void setGuru(String guru) {
        this.guru = guru;
    }
}
