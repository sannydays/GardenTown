package model;

public class Penjualan{
    private String tanaman;
    private int jumlah;
    private int hargaPerUnit;
    private int biayaKirim;
    private int totalDiterima;

    public Penjualan(String tanaman, int jumlah, int hargaPerUnit, int biayaKirim, int totalDiterima){
        this.tanaman = tanaman;
        this.jumlah = jumlah;
        this.hargaPerUnit = hargaPerUnit;
        this.biayaKirim = biayaKirim;
        this.totalDiterima = totalDiterima;
    }

    @Override
    public String toString(){
        return tanaman + " x" + jumlah + " | Harga: Rp" + hargaPerUnit + "/unit | Kirim: Rp" +
                biayaKirim + " | Diterima: Rp" + totalDiterima;
    }
}
