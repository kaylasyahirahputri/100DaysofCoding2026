
import java.util.Scanner;

public class latihan2 {
   static void cetakBarang() {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String nama = in.nextLine();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = in.nextInt();

        System.out.print("Masukkan harga satuan: ");
        int harga = in.nextInt();

        System.out.println("\n===== DATA BARANG =====");
        System.out.println("Nama barang   : " + nama);
        System.out.println("Jumlah barang : " + jumlah);
        System.out.println("Harga satuan  : Rp" + harga);
    }

    public static void main(String[] args) {
        cetakBarang();
    }
}
