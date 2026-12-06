
import java.util.Scanner;

public class LuasPersegi {
    static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi: ");
        int sisi = in.nextInt();

        int luas = hitungLuas(sisi);

        System.out.println("===== LUAS PERSEGI =====");
        System.out.println("Panjang Sisi : " + sisi + " cm");
        System.out.println("Luas Persegi : " + luas + " cm2");
    }
}
