import java.util.Scanner;

public class Latihan2 {

    int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Latihan2 luas = new Latihan2();

        System.out.print("Masukkan panjang: ");
        int panjang = in.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = in.nextInt();

        System.out.println("Luas persegi panjang = " +
                luas.hitungLuas(panjang, lebar));
    }
}
