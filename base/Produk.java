package base;

public class Produk {
    private String nama;
    private double harga;
    private int stok; 

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public int getStok() {
        return stok;
    }

    public String getNama() {
        return nama;
    }
    public double getHarga() {
        return harga;
    }

    public void setStok (int stok) {
         this.stok = stok;
    }

    public void setHarga (double harga) {
         this.harga = harga;
    }

    public void setNama (String nama) {
         this.nama = nama;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah > stok) {
            System.out.println("melebihi stok!");
        }
        stok = stok - jumlah;

    }

    public double hitungTotalHarga(int jumlah){
        return jumlah * harga;
    }
    
    public void beli(int jumlahBeli) {
        if (jumlahBeli <= 0) {
            System.out.println("jumlah beli harus lebih dari 0");
        }
        if (jumlahBeli > stok) {
            System.out.println("stok" + nama + "tidak cukup! tersisa:" + stok);
            return;
        }
        stok -= jumlahBeli;
    }
    public void tampilkaninfo() {
        System.out.println("Produk: " + nama);
        System.out.println("Harga: "  + harga);
        System.out.println("Sok: " + stok);
        System.out.println("-------------------");
    }     
}

