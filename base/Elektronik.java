 package base;

public class Elektronik extends Produk {
    private int masaGaransi;
    private String merk;
    private static final double PPN = 0.11;

    public Elektronik(String nama, String merk, double harga, int stok, int masaGaransi) {
        super(nama, harga, stok);
        this.masaGaransi = masaGaransi;
        this.merk = merk;

    }
    @Override
    public void tampilkaninfo() {
        super.tampilkaninfo();
        System.out.println("masa garansi:" + masaGaransi);

    }

    public double hitungPajak(int jumlahBeli) {
        return hitungTotalHarga(jumlahBeli);
    }

    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }

}