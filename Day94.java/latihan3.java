
import java.util.Scanner;

public class Latihan3 {
   static void informasiPembelian(String nama, int jumlah, int harga) {
        int total = jumlah * harga;

        System.out.println("\n===== INFORMASI PEMBELIAN =====");
        System.out.println("Nama Barang : " + nama);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Harga Satuan: Rp" + harga);
        System.out.println("Total Harga : Rp" + total);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String nama = in.nextLine();

        System.out.print("Masukkan jumlah pembelian: ");
        int jumlah = in.nextInt();

        System.out.print("Masukkan harga satuan: ");
        int harga = in.nextInt();

        informasiPembelian(nama, jumlah, harga);
    }
}
