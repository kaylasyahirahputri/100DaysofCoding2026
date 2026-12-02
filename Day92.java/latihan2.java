import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang: ");
        int jumlahOrang = in.nextInt();

        double jumlahMobil = Math.ceil(jumlahOrang / 4.0);

        System.out.println("Jumlah mobil yang dibutuhkan: " + jumlahMobil);

    }
}
