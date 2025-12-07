package model;

public class InfoPermintaan {
    private String tanaman;
    private int jumlah;
    private int bonusHarga;
    private boolean dipenuhi;

    public InfoPermintaan(String tanaman, int jumlah, int bonusHarga) {
        this.tanaman = tanaman;
        this.jumlah = jumlah;
        this.bonusHarga = bonusHarga;
        this.dipenuhi = false;
    }

    public String getTanaman() { 
        return tanaman; 
    }

    public int getJumlah() { 
        return jumlah; 
    }

    public int getBonusHarga() { 
        return bonusHarga;
    }

    public boolean isDipenuhi() { 
        return dipenuhi; 
    }
    
    public void setDipenuhi(boolean dipenuhi) { 
        this.dipenuhi = dipenuhi; 
    }

    @Override
    public String toString() {
        return tanaman + " x" + jumlah + " (bonus Rp" + bonusHarga + "/unit)" +
               (dipenuhi ? " terpenuhi" : "");
    }
}
