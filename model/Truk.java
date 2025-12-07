package model;

import structure.QueuePanen;

public class Truk {
    private QueuePanen antreanKirim = new QueuePanen(100); // kapasitas 100 panen

    public void tambahMuat(Panen panen) {
        antreanKirim.enqueue(panen);
        System.out.println("Panen dimasukkan ke truk: " + panen);
    }

    public void kirimSemua(Pasar pasar, int biayaKirim, User user, Upgrade upgrade, String asalKota) {
        int totalPanen = 0;
        int totalPendapatan = 0;

        QueuePanen antreanBaru = new QueuePanen(100);

        while (!antreanKirim.isEmpty()) {
            Panen p = antreanKirim.dequeue();

            if (p.getAsalKota().equalsIgnoreCase(asalKota)) {
                pasar.jual(p, biayaKirim, user, upgrade);
                user.getGudangPanen().remove(p); // HAPUS DARI GUDANG
                totalPanen += p.getJumlah();
                totalPendapatan += p.getHarga() * p.getJumlah();
            }
            else {
                // kembalikan ke antrean baru
                antreanBaru.enqueue(p);
            }
        }

        antreanKirim = antreanBaru; // ganti antrean lama dengan yang baru

        user.kurangiUang(biayaKirim);

        System.out.println("Biaya pengiriman: Rp" + biayaKirim);
        System.out.println("Total pendapatan (sebelum biaya kirim): Rp" + totalPendapatan);
        System.out.println("Total panen dari " + asalKota + " yang dikirim: " + totalPanen + " unit");
        System.out.println("Saldo akhir: Rp" + user.getUang());
    }

    public void tampilkanMuat() {
        Panen[] isi = antreanKirim.toArray();
        if (isi.length == 0) {
            System.out.println("Truk kosong.");
            return;
        }

        System.out.println("Muatan truk:");
        for (Panen p : isi) {
            System.out.println("- " + p);
        }
    }

    public void sortByHarga() {
        Panen[] array = antreanKirim.toArray();
        int n = array.length;

        // Bubble sort descending berdasarkan harga jual
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j].getHarga() < array[j + 1].getHarga()) {
                    Panen temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("Muatan truk setelah diurutkan berdasarkan harga:");
        for (Panen p : array) {
            System.out.println("- " + p.getTanaman() + " | Harga/unit: " + p.getHarga() + " | Jumlah: " + p.getJumlah());
        }
    }
}
