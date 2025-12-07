package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Permintaan {
    private Set<String> daftarTanaman;

    public Permintaan() {
        this.daftarTanaman = new HashSet<>();
    }

    // Menambah tanaman yang diminta pasar
    public void tambahPermintaan(String tanaman) {
        daftarTanaman.add(tanaman.toLowerCase());
    }

    // Mengecek apakah tanaman diterima di pasar ini
    public boolean diterima(String tanaman) {
        return daftarTanaman.contains(tanaman.toLowerCase());
    }

    // Menampilkan daftar permintaan
    public void tampilkan() {
        if (daftarTanaman.isEmpty()) {
            System.out.println("Pasar tidak menerima tanaman apapun saat ini.");
            return;
        }

        System.out.println("Pasar menerima tanaman berikut:");
        daftarTanaman.forEach(t -> System.out.println("- " + capitalizeFirstLetter(t)));
    }

    // Getter untuk daftar tanaman (immutable)
    public Set<String> getDaftarPermintaan() {
        return Collections.unmodifiableSet(daftarTanaman);
    }

    // Menghapus semua permintaan (untuk reset)
    public void clear() {
        daftarTanaman.clear();
    }

    // Mengecek apakah permintaan kosong
    public boolean isEmpty() {
        return daftarTanaman.isEmpty();
    }

    // Helper method untuk kapitalisasi huruf pertama
    private String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public void generatePermintaan(List<String> namaTanaman, int jumlahPermintaan) {
        daftarTanaman.clear(); // reset dulu

        Collections.shuffle(namaTanaman); // acak list tanaman
        for (int i = 0; i < jumlahPermintaan && i < namaTanaman.size(); i++) {
            daftarTanaman.add(namaTanaman.get(i).toLowerCase());
        }
    }

}