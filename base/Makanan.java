package base;

public class Makanan extends Produk {
    private int expired;
    private String kategori;
    

    public Makanan(String nama, double harga, int stok, int expired) {
        super(nama, harga, stok);
        this.expired = expired;

    }
    public void tampilData(){
        super.tampilkaninfo();
        System.out.println("expired: + expired");

    }
    public void setExpired(int expired){
        this.expired = expired;
    }

    @Override
    public void tampilkaninfo(){
        System.out.println("[MAKANAN]");
        super.tampilkaninfo();
        System.out.println("tanggal kadaluarsa" + expired);
        System.out.println("kategori:" + kategori);

    }
    //overloading
    //versi1 dgn kategori
    public double hitungDiskon(int jumlahBeli) {
        if (jumlahBeli >= 10) return hitungTotalHarga(jumlahBeli) * 0.05;
        return 0;
    }

    //versi 2 diskon persentase custom
    public double hitungDiskon(int jumlahBeli, double persenDiskon){
        return hitungTotalHarga(jumlahBeli) - hitungDiskon(jumlahBeli);
    }

    
}