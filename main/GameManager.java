package main;

import model.*;
import structure.*;

import java.util.*;

public class GameManager {
    private User user = new User("Player", 10000);
    private Map<String, Kebun> daftarKebun = new HashMap<>();
    private Map<String, Pasar> daftarPasar = new HashMap<>();
    private Stack<Tanaman> riwayatTanam = new Stack<>();
    private Map<String, InfoTanaman> katalogTanaman = new HashMap<>();
    private GraphKota graph = new GraphKota();
    private DisjointSet wilayah;
    private Truk truk = new Truk();
    private Upgrade upgradeRoot;
    private Scanner sc = new Scanner(System.in);
    private Upgrade upgradeAktif;

    public GameManager() {
        initData();
    }

    public void start() {
        int pilihan;
        do {
            System.out.println("\n=== GARDEN TOWN ===");
            System.out.println("Saldo: Rp" + user.getUang());
            System.out.println("1. Lihat Kebun");
            System.out.println("2. Tanam Tanaman");
            System.out.println("3. Update & Panen Otomatis");
            System.out.println("4. Kirim ke Pasar");
            System.out.println("5. Lihat Riwayat Pasar");
            System.out.println("6. Lihat Upgrade Alat");
            System.out.println("7. Lihat Riwayat Tanaman");
            System.out.println("8. Urutkan isi gudang (dari termahal)");
            System.out.println("9. Lihat Permintaan");
            System.out.println("10. Lihat Isi Gudang");
            System.out.println("0. Keluar");
            System.out.print(">> ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1 -> lihatKebun();
                case 2 -> tanam();
                case 3 -> updatePanen();
                case 4 -> kirimPanen();
                case 5 -> riwayatPasar();
                case 6 -> lihatUpgrade(upgradeRoot);
                case 7 -> riwayatTanam();
                case 8 -> truk.sortByHarga();
                case 9 -> lihatPermintaan();
                case 10 -> user.tampilkanGudang();
                case 0 -> {
                    System.out.println("Keluar...");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    private void lihatKebun() {
        for (String kota : daftarKebun.keySet()) {
            System.out.println("Kebun " + kota);
            daftarKebun.get(kota).tampilkanTanaman();
        }
    }

    private void tanam() {
        System.out.print("Kebun kota mana? (A/B/C/D/E): ");
        String kota = sc.nextLine().toUpperCase();
        Kebun kebun = daftarKebun.get(kota);
        if (kebun == null) {
            System.out.println("Kebun tidak ditemukan.");
            return;
        }

        System.out.println("=== Katalog Benih ===");
        for (InfoTanaman info : katalogTanaman.values()) {
            System.out.println("- " + info);
        }

        System.out.print("Pilih tanaman: ");
        String pilihan = sc.nextLine().toLowerCase();
        InfoTanaman info = katalogTanaman.get(pilihan);
        if (info == null) {
            System.out.println("Tanaman tidak tersedia.");
            return;
        }

        System.out.print("Jumlah yang ingin dibeli: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        int menit = info.getWaktuTumbuh();

        if (upgradeAktif != null && upgradeAktif.getNama().equalsIgnoreCase("Paket Irigasi")) {
            menit = Math.max(1, menit / 2);
            System.out.println("Upgrade Irigasi aktif! Waktu tumbuh dipercepat menjadi " + menit + " menit.");
        }

        int totalHarga = info.getHargaBeli() * jumlah;
        if (user.getUang() < totalHarga) {
            System.out.println("Uang tidak cukup. Dibutuhkan: Rp" + totalHarga);
            return;
        }

        user.kurangiUang(totalHarga);
        kebun.tanam(info.getNama(), jumlah, info.getHargaJual(), menit);

        Tanaman baru = new Tanaman(info.getNama(), jumlah, info.getHargaJual(), menit);
        riwayatTanam.push(baru);

        System.out.println(jumlah + " " + info.getNama() + " ditanam di kebun " + kota);
    }

    private void updatePanen() {
        for (Kebun kebun : daftarKebun.values()) {
            List<Panen> hasil = kebun.periksaSiapPanen();
            for (Panen p : hasil) {
                truk.tambahMuat(p);
                user.getGudangPanen().insert(p);
            }
        }
    }

    private void kirimPanen() {
        System.out.println("Daftar Pasar:");
        for (String nama : daftarPasar.keySet()) {
            System.out.println("- " + nama);
        }
        System.out.print("Kota pasar tujuan: ");
        String namaPasar = sc.nextLine().toUpperCase();
        Pasar pasar = daftarPasar.get(namaPasar);

        if (pasar == null) {
            System.out.println("Pasar tidak ditemukan.");
            return;
        }

        System.out.print("Kebun asal (A/B/C/D/E): ");
        String asal = sc.nextLine().toUpperCase();
        int jarak = new Djikstra(graph).getDistance(kotaToInt(asal), kotaToInt(namaPasar));
        int biayaKirim = jarak * 100;

        truk.kirimSemua(pasar, biayaKirim, user, upgradeAktif, asal);
    }

    private void riwayatPasar() {
        for (Pasar p : daftarPasar.values()) {
            p.tampilkanRiwayat();
        }
    }

    private void lihatUpgrade(Upgrade node) {
        if (node == null) return;

        node.tampilkan();
        System.out.print("Pilih arah (Kiri/Kanan/Back/Pilih): ");
        String pilih = sc.nextLine().toLowerCase();
        switch (pilih) {
            case "kiri" -> lihatUpgrade(node.getUpgradeKiri());
            case "kanan" -> lihatUpgrade(node.getUpgradeKanan());
            case "back" -> {}
            case "pilih" -> {
                if (!node.isDibeli()) {
                    System.out.println("Harga: Rp" + node.getHarga());
                    System.out.print("Ingin membeli upgrade ini? (y/n): ");
                    String konfirmasi = sc.nextLine().toLowerCase();
                    if (konfirmasi.equals("y")) {
                        if (user.getUang() >= node.getHarga()) {
                            user.kurangiUang(node.getHarga());
                            node.setDibeli(true);
                            upgradeAktif = node;
                            System.out.println("Upgrade berhasil dibeli dan diaktifkan!");
                        } else {
                            System.out.println("Uang tidak cukup.");
                        }
                    }
                } else {
                    upgradeAktif = node;
                    System.out.println("Upgrade aktif: " + upgradeAktif.getNama());
                }
            }
            default -> System.out.println("Input tidak dikenali.");
        }
    }

    private void initData() {
        katalogTanaman.put("tomat", new InfoTanaman("Tomat", 300, 500, 3));
        katalogTanaman.put("wortel", new InfoTanaman("Wortel", 200, 350, 2));
        katalogTanaman.put("kentang", new InfoTanaman("Kentang", 400, 600, 4));
        katalogTanaman.put("jagung", new InfoTanaman("Jagung", 300, 340, 1));
        katalogTanaman.put("kacang", new InfoTanaman("Kacang", 200, 210, 2));
        katalogTanaman.put("cabai", new InfoTanaman("Cabai", 500, 550, 5));

        for (String kode : List.of("A", "B", "C", "D", "E")) {
            Kebun kebun = new Kebun(kode, kotaToInt(kode));
            daftarKebun.put(kode, kebun);
            user.tambahKebun(kebun);
        }

        String[] namaPasar = {"Avraca", "Ballerina", "Cappucina", "Delmore", "Equistria"};
        String[] kodePasar = {"A", "B", "C", "D", "E"};

        for (int i = 0; i < 5; i++) {
            String kode = kodePasar[i];
            String nama = namaPasar[i];
            daftarPasar.put(kode, new Pasar(nama, kotaToInt(kode)));
        }

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 6);
        graph.addEdge(1, 2, 2);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 4, 3);
        graph.addEdge(0, 4, 10);

        wilayah = new DisjointSet(5);
        wilayah.union(0, 1);
        wilayah.union(1, 2);
        wilayah.union(3, 4);

        upgradeRoot = new Upgrade("Paket Dasar", "alat tanam dasar", 0);
        upgradeRoot.setDibeli(true);

        Upgrade kiri = new Upgrade("Paket Irigasi", "Tanam lebih cepat 2x", 3000);
        Upgrade kanan = new Upgrade("Paket Pemupukan", "Harga jual +20%", 4000);

        upgradeRoot.setUpgradeKiri(kiri);
        upgradeRoot.setUpgradeKanan(kanan);
    }

    private int kotaToInt(String kode) {
        return switch (kode.toUpperCase()) {
            case "A" -> 0;
            case "B" -> 1;
            case "C" -> 2;
            case "D" -> 3;
            case "E" -> 4;
            default -> -1;
        };
    }

    private void riwayatTanam() {
        if (riwayatTanam.isEmpty()) {
            System.out.println("Belum ada riwayat tanam.");
            return;
        }

        System.out.println("Riwayat Tanam (terakhir ke pertama):");
        Stack<Tanaman> temp = new Stack<>();
        while (!riwayatTanam.isEmpty()) {
            Tanaman t = riwayatTanam.pop();
            System.out.println("- " + t);
            temp.push(t);
        }

        while (!temp.isEmpty()) {
            riwayatTanam.push(temp.pop());
        }
    }

    private void lihatPermintaan() {
        randomkanPermintaan();
        System.out.println("\n=== DAFTAR PERMINTAAN PASAR ===");
        System.out.println("Kode | Pasar           | Tanaman yang Diminta");
        System.out.println("---------------------------------------------");

        daftarPasar.forEach((kode, pasar) -> {
            Permintaan permintaan = pasar.getPermintaan();
            String tanamanDiminta = permintaan.isEmpty() ? "Tidak ada" : String.join(", ", permintaan.getDaftarPermintaan());

            System.out.printf("%-4s | %-15s | %s%n",
                kode,
                pasar.getNama(),
                tanamanDiminta);
        });

        System.out.println("\nTips: Tanaman yang diminta pasar akan mendapatkan harga lebih baik!");
    }

    private void randomkanPermintaan() {
        List<String> semuaTanaman = new ArrayList<>(katalogTanaman.keySet());

        for (Pasar pasar : daftarPasar.values()) {
            Permintaan baru = new Permintaan();
            baru.generatePermintaan(semuaTanaman, 2);
            pasar.setPermintaan(baru);
        }

        System.out.println("Permintaan pasar berhasil di-random!");
    }
}
