import java.util.Scanner;

public class latihan1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        double angka = in.nextDouble();

        System.out.println("Ceil  : " + Math.ceil(angka));
        System.out.println("Floor : " + Math.floor(angka));
        System.out.println("Round : " + Math.round(angka));

    }
}
