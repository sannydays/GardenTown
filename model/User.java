package model;

import java.util.*;
import structure.*;

public class User {
    private String username;
    private int uang;
    private List<Kebun> kebunDimiliki;
    private Set<String> namaKebun;
    private BSTPanen gudang; 

    public User(String username, int uangAwal) {
        this.username = username;
        this.uang = uangAwal;
        this.kebunDimiliki = new ArrayList<>();
        this.namaKebun = new HashSet<>();
        this.gudang = new BSTPanen(); 
    }

    public String getUsername() {
        return username;
    }

    public int getUang() {
        return uang;
    }

    public void tambahUang(int jumlah) {
        uang += jumlah;
    }

    public boolean kurangiUang(int jumlah) {
        if (uang >= jumlah) {
            uang -= jumlah;
            return true;
        }
        return false;
    }

    public List<Kebun> getKebunDimiliki() {
        return kebunDimiliki;
    }

    public boolean tambahKebun(Kebun kebun) {
        if (namaKebun.contains(kebun.getNama())) {
            return false; // Sudah ada kebun dengan nama tsb
        }
        kebunDimiliki.add(kebun);
        namaKebun.add(kebun.getNama());
        return true;
    }

    public BSTPanen getGudangPanen() {
        return gudang;
    }

    public void tampilkanGudang() {
        System.out.println("Gudang hasil panen milik " + username + ":");
        gudang.inOrder(); 
    }

    public Kebun getKebun(String namaKota) {
        for (Kebun k : kebunDimiliki) {
            if (k.getNama().equalsIgnoreCase(namaKota)) {
                return k;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "" + username + " | Uang: Rp" + uang + " | Kebun: " + kebunDimiliki.size();
    }
}
