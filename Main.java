import base.Produk;

public class Main {
    public static void main(String[] args) {
        Produk p = new Produk( "Indomie goreng", 1500, 10, "Makanan");

        //System.out.println(p.stok);
        //System.out.println(p.harga);
        //System.out.println(p.kategori);
        //System.out.println(p.nama);

        p.tampilkaninfo();
    }
}