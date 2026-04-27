import java.nio.channels.Pipe.SourceChannel;

import base.Elektronik;
import base.Makanan;
import base.Produk;
public class Main {
    public static void main(String[] args) {
        Elektronik laptop = new Elektronik("Laptop Asus", "Asus", 80000000, 10, 2);
        Elektronik hp = new Elektronik("Hp Tecno", "Tecno", 4000000, 30, 1);
        Makanan indomie = new Makanan("Indomie", 3500, 200, 2024);
        Makanan Roti = new Makanan("Roti", 2000, 500, 2025);

        //overloading hitungpajak()
        System.out.println("--- Rincian Pajak Eektronik ---");

        //versi 1 - pajak standar
        double pajakLaptop = laptop.hitungPajak(2);
        double pajakHp = hp.hitungPajak(1);

        System.out.println("Laptop x8 (PPN standar 11%)");
        System.out.println("subtotal:" + laptop.hitungPajak(1))
        System.out.println("Pajak: Rp." + pajakLaptop );
        System.out.println("Pajak: Rp." + pajakHp);

        //versi 2 pajak custom sk
        double pajakCustom = hp.hitungPajak(1);
        System.out.println("Hp Tecno phantom (pajak custom 5%");
        System.out.println("subtotal : Rp" + hp.hitungTotalHarga(2));
        System.out.println("pajak: " + pajakCustom);

        //overloading
        System.out.println("\n----HITUNG DISKON----");
        System.out.println("indomie x10 (diskon otomatis)");
        System.out.println("subtotal:" + indomie.hitungTotalHarga(10));
        System.out.println("Diskon: Rp" + indomie.hitungDiskon(10));
        System.out.println("Total: Rp" + indomie.hitungTotalHarga(10));

        //versi 2
        System.out.println("\n sari roti x20 (diskon custom 10%");
        System.out.println("subtotal: Rp" + Roti.hitungTotalHarga(20));
        System.out.println("Diskon: Rp" + Roti.hitungDiskon(20, 1));
        System.out.println("Total; Rp" + Roti.hitungTotalHarga(1));
        
    }
 

}   