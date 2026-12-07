
import java.util.Scanner;

public class latihan3 {
    static int jumlah(int angka) {
        if (angka == 1) {
            return 1;
        } else {
            return angka + jumlah(angka - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.println("Hasil penjumlahan = " + jumlah(angka));
    }
}
