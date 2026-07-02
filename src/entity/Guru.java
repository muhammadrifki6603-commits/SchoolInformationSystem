package entity;

public class Guru {

    private int id;
    private String nama;
    private String nip;
    private String alamat;
    private String noHp;

    public Guru() {
    }

    public Guru(int id, String nama, String nip, String alamat, String noHp) {
        this.id = id;
        this.nama = nama;
        this.nip = nip;
        this.alamat = alamat;
        this.noHp = noHp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }
}