
import java.util.Scanner;

public class latihan2 {
   static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan sisi persegi pertama: ");
        int sisi1 = in.nextInt();

        System.out.print("Masukkan sisi persegi kedua: ");
        int sisi2 = in.nextInt();

        int luas1 = hitungLuas(sisi1);
        int luas2 = hitungLuas(sisi2);

        System.out.println("===== HASIL PERHITUNGAN =====");
        System.out.println("Luas Persegi Pertama : " + luas1 + " cm2");
        System.out.println("Luas Persegi Kedua   : " + luas2 + " cm2");
    }
}
