
import java.util.Scanner;

public class Latihan2 {
   static void kategoriUsia(String nama, int umur) {
        System.out.println("\n===== KATEGORI USIA =====");
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur + " tahun");

        if (umur < 13) {
            System.out.println("Kategori : Anak-anak");
        } else if (umur <= 17) {
            System.out.println("Kategori : Remaja");
        } else if (umur <= 59) {
            System.out.println("Kategori : Dewasa");
        } else {
            System.out.println("Kategori : Lansia");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = in.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = in.nextInt();

        kategoriUsia(nama, umur);
    }
}
