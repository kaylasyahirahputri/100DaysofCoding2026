
import java.util.Scanner;

public class latihan1{
    static void hitung(int angka) {
        if (angka >= 1) {
            System.out.println(angka);
            hitung(angka - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        hitung(angka);
    }
}
