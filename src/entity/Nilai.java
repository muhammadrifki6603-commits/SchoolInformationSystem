package entity;

public class Nilai {

    private int id;
    private int siswaId;
    private int mapelId;
    private double nilai;

    public Nilai() {
    }

    public Nilai(int id, int siswaId, int mapelId, double nilai) {
        this.id = id;
        this.siswaId = siswaId;
        this.mapelId = mapelId;
        this.nilai = nilai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSiswaId() {
        return siswaId;
    }

    public void setSiswaId(int siswaId) {
        this.siswaId = siswaId;
    }

    public int getMapelId() {
        return mapelId;
    }

    public void setMapelId(int mapelId) {
        this.mapelId = mapelId;
    }

    public double getNilai() {
        return nilai;
    }

    public void setNilai(double nilai) {
        this.nilai = nilai;
    }
}

