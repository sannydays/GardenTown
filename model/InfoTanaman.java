package model;

public class InfoTanaman {
    private String nama;
    private int hargaBeli;
    private int hargaJual;
    private int waktuTumbuh; // dalam menit

    public InfoTanaman(String nama, int hargaBeli, int hargaJual, int waktuTumbuh) {
        this.nama = nama;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        this.waktuTumbuh = waktuTumbuh;
    }

    public String getNama() {
        return nama;
    }

    public int getHargaBeli() {
        return hargaBeli;
    }

    public int getHargaJual() {
        return hargaJual;
    }

    public int getWaktuTumbuh() {
        return waktuTumbuh;
    }

    @Override
    public String toString() {
        return nama + " | Beli: Rp" + hargaBeli + " | Jual: Rp" + hargaJual + " | Tumbuh: " + waktuTumbuh + " menit";
    }
}
