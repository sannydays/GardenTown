package model;

public class Panen{
    private String tanaman;
    private int jumlah;
    private long waktuPanen;
    private int hargaPerUnit;
    private String asalKota; 

    public Panen(String tanaman, int jumlah, int harga, int waktuPanen, String asalKota) {
        this.tanaman = tanaman;
        this.jumlah = jumlah;
        this.hargaPerUnit = harga;
        this.waktuPanen = waktuPanen;
        this.asalKota = asalKota;
    }


    public Panen(String tanaman, int jumlah, int hargaPerUnit) {
        this.tanaman = tanaman;
        this.jumlah = jumlah;
        this.hargaPerUnit = hargaPerUnit;
        this.waktuPanen = System.currentTimeMillis();
    }

    public String getTanaman(){
        return tanaman;
    }

    public String getAsalKota() {
        return asalKota;
    }

    public int getJumlah(){
        return jumlah;
    }

    public long getWaktuPanen(){
        return waktuPanen;
    }

    public int getHarga(){
        return hargaPerUnit;
    }

    public int getTotalHarga(){
        return hargaPerUnit * jumlah;
    }

    @Override
    public String toString(){
        return String.format("%s x%d | Rp%d/unit | Total: Rp%d", 
        tanaman, jumlah, hargaPerUnit, getTotalHarga());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Panen)) return false;
        Panen p = (Panen) obj;
        return tanaman.equalsIgnoreCase(p.tanaman) &&
            jumlah == p.jumlah &&
            hargaPerUnit == p.hargaPerUnit &&
            ((asalKota == null && p.asalKota == null) || (asalKota != null && asalKota.equalsIgnoreCase(p.asalKota)));
    }

}