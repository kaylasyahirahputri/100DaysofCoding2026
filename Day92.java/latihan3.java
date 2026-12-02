import java.util.Scanner;

public class latihan3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = in.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = in.nextDouble();

        System.out.print("Masukkan angka ketiga: ");
        double angka3 = in.nextDouble();

        System.out.println("\nAngka " + angka1);
        System.out.println("Ceil  : " + Math.ceil(angka1));
        System.out.println("Floor : " + Math.floor(angka1));
        System.out.println("Round : " + Math.round(angka1));

        System.out.println("\nAngka " + angka2);
        System.out.println("Ceil  : " + Math.ceil(angka2));
        System.out.println("Floor : " + Math.floor(angka2));
        System.out.println("Round : " + Math.round(angka2));

        System.out.println("\nAngka " + angka3);
        System.out.println("Ceil  : " + Math.ceil(angka3));
        System.out.println("Floor : " + Math.floor(angka3));
        System.out.println("Round : " + Math.round(angka3));

    }
}
