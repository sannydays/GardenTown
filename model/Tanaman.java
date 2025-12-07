package model;

public class Tanaman{
    private String nama;
    private int jumlah;
    private int hargaPerUnit;
    private long waktuTanam;
    private long lamaTumbuhMs;

    public Tanaman(String nama, int jumlah, int hargaPerUnit, int menitTumbuh){
        this.nama = nama;
        this.jumlah = jumlah;
        this.hargaPerUnit = hargaPerUnit;
        this.waktuTanam = System.currentTimeMillis();
        this.lamaTumbuhMs = menitTumbuh * 60L * 1000L; // dari menit → milidetik
    }

    public boolean siapPanen(){
        long now = System.currentTimeMillis();
        return now - waktuTanam >= lamaTumbuhMs;
    }

    public String getNama(){
        return nama;
    }

    public int getJumlah(){
        return jumlah;
    }

    public int getHargaPerUnit(){
        return hargaPerUnit;
    }

    public long getSisaWaktuPanenMs(){
        long now = System.currentTimeMillis();
        long sisa = lamaTumbuhMs - (now - waktuTanam);
        return Math.max(sisa, 0);
    }

    public int getMenitTumbuh() {
        return (int)(lamaTumbuhMs / 60000);
    }

    public long getWaktuTanam() {
        return waktuTanam;
    }
    
    @Override
    public String toString(){
        return nama + " x" + jumlah + " | Harga: Rp" + hargaPerUnit +
               " | Siap panen dalam: " + (getSisaWaktuPanenMs() / 1000) + " detik";
    }
}
