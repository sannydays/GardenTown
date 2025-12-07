package model;

import java.util.*;

public class Kebun {
    private String nama;
    private int kodeKota;
    private List<Tanaman> tanamanTumbuh;

    public Kebun(String nama, int kodeKota) {
        this.nama = nama;
        this.kodeKota = kodeKota;
        this.tanamanTumbuh = new ArrayList<>();
    }

    public void tanam(String nama, int jumlah, int harga, int menitTumbuh) {
        Tanaman t = new Tanaman(nama, jumlah, harga, menitTumbuh);
        tanamanTumbuh.add(t);
        System.out.println("Menanam " + nama + " x" + jumlah + " di kebun " + this.nama);
    }

    public List<Panen> periksaSiapPanen() {
        List<Panen> hasil = new ArrayList<>();

        Iterator<Tanaman> iterator = tanamanTumbuh.iterator();
        while (iterator.hasNext()) {
            Tanaman t = iterator.next();
            if (t.siapPanen()) {
                long waktuTanam = t.getWaktuTanam();
                int waktuPanen = (int) ((System.currentTimeMillis() - waktuTanam) / 1000); // dalam detik

                hasil.add(new Panen(
                    t.getNama(),
                    t.getJumlah(),
                    t.getHargaPerUnit(),
                    waktuPanen,      // waktu panen dalam detik
                    this.nama        // asal kebun/kota
                ));

                iterator.remove(); // hapus dari kebun
            }
        }

        return hasil;
    }

    public void tampilkanTanaman() {
        if (tanamanTumbuh.isEmpty()) {
            System.out.println("Tidak ada tanaman tumbuh di kebun " + nama);
        } else {
            System.out.println("Daftar tanaman tumbuh di kebun " + nama + ":");
            for (Tanaman t : tanamanTumbuh) {
                System.out.println(" - " + t);
            }
        }
    }

    public int getKodeKota() {
        return kodeKota;
    }

    public String getNama() {
        return nama;
    }

    public List<Tanaman> getTanamanAktif() {
        return tanamanTumbuh;
    }

    public void tambahTanamanLangsung(Tanaman t) {
        tanamanTumbuh.add(t);
    }


}