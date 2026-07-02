package entity;

public class MataPelajaran {

    private int id;
    private String namaMapel;
    private String kodeMapel;

    public MataPelajaran() {
    }

    public MataPelajaran(int id, String namaMapel, String kodeMapel) {
        this.id = id;
        this.namaMapel = namaMapel;
        this.kodeMapel = kodeMapel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaMapel() {
        return namaMapel;
    }

    public void setNamaMapel(String namaMapel) {
        this.namaMapel = namaMapel;
    }

    public String getKodeMapel() {
        return kodeMapel;
    }

    public void setKodeMapel(String kodeMapel) {
        this.kodeMapel = kodeMapel;
    }
}