package model;

import java.util.*;

public class Pasar {
    private String nama;
    private List<Penjualan> riwayatJual;
    private Permintaan permintaan;

    public Pasar(String nama, int jarak) {
        this.nama = nama;
        this.riwayatJual = new ArrayList<>();
        this.permintaan = new Permintaan(); // default kosong
    }

    public String getNama() {
        return nama;
    }

    public void setPermintaan(Permintaan permintaan) {
        this.permintaan = permintaan;
    }

    public Permintaan getPermintaan() {
        return permintaan;
    }

    // Untuk cek apakah panen termasuk permintaan (digunakan di tempat lain kalau perlu)
    public boolean terimaPanen(String nama, int jumlah, int hargaJual) {
        return permintaan != null && permintaan.diterima(nama);
    }

    // Proses penjualan panen
    public void jual(Panen panen, int biayaKirim, User user, Upgrade upgradeAktif) {
        int hargaPerUnit = panen.getHarga();
        int totalBayar = hargaPerUnit * panen.getJumlah();

        // Tambah bonus jika termasuk permintaan pasar
        boolean bonusPermintaan = permintaan != null && permintaan.diterima(panen.getTanaman());
        if (bonusPermintaan) {
            System.out.println("Tanaman ini termasuk permintaan pasar! Bonus +20%!");
            totalBayar += totalBayar * 20 / 100;
        }

        // Tambah bonus jika pakai upgrade pemupukan
        boolean bonusUpgrade = upgradeAktif != null && upgradeAktif.getNama().equalsIgnoreCase("Paket Pemupukan");
        if (bonusUpgrade) {
            System.out.println("Menggunakan upgrade pemupukan! Harga jual naik 20%!");
            totalBayar += totalBayar * 20 / 100;
        }

        // Kurangi biaya pengiriman
        int totalDiterima = totalBayar - biayaKirim;
        user.tambahUang(totalDiterima);

        // Simpan ke riwayat
        riwayatJual.add(new Penjualan(
            panen.getTanaman(),
            panen.getJumlah(),
            hargaPerUnit,
            biayaKirim,
            totalDiterima
        ));
    }

    public void tampilkanRiwayat() {
        if (riwayatJual.isEmpty()) {
            System.out.println("Belum ada penjualan di " + nama);
            return;
        }

        System.out.println("Riwayat penjualan di " + nama + ":");
        for (Penjualan p : riwayatJual) {
            System.out.println(p);
        }
    }
}
