package model;

public class Upgrade {
    private String nama;
    private String deskripsi;
    private int harga;
    private boolean dibeli;
    private Upgrade kiri, kanan;

    public Upgrade(String nama, String deskripsi, int harga) {
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.dibeli = false;
    }

    public String getNama() {
        return nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getHarga() {
        return harga;
    }

    public boolean isDibeli() {
        return dibeli;
    }

    public void setDibeli(boolean dibeli) {
        this.dibeli = dibeli;
    }

    public Upgrade getUpgradeKiri() {
        return kiri;
    }

    public Upgrade getUpgradeKanan() {
        return kanan;
    }

    public void setUpgradeKiri(Upgrade kiri) {
        this.kiri = kiri;
    }

    public void setUpgradeKanan(Upgrade kanan) {
        this.kanan = kanan;
    }

    public void tampilkan() {
        System.out.println("\n--- UPGRADE ---");
        System.out.println("Nama: " + nama);
        System.out.println("Deskripsi: " + deskripsi);
        System.out.println("Harga: Rp" + harga);
        System.out.println("Status: " + (dibeli ? "Sudah dibeli" : "Belum dibeli"));
        if (kiri != null) System.out.println("Kiri : " + kiri.getNama());
        if (kanan != null) System.out.println("Kanan: " + kanan.getNama());
    }
}
