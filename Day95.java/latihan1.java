
import java.util.Scanner;

public class latihan1 {

    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = in.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = in.nextInt();

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Penjumlahan : " + tambah(angka1, angka2));
        System.out.println("Pengurangan : " + kurang(angka1, angka2));
        System.out.println("Perkalian   : " + kali(angka1, angka2));
        System.out.println("Pembagian   : " + bagi(angka1, angka2));
    }
}
