package base;

public class Produk {
    private String nama;
    private double harga;
    private int stok; 

    public Produk(String nama, double harga, int stok, String kategori) {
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


    // public void tampilkaninfo() {
        // System.out.println("Produk: " + nama);
        // System.out.println("Kategori: " + kategori);
        // System.out.println("Harga: "  + harga);
        // System.out.println("Sok: " + stok);
        // System.out.println("-------------------");
    }     

