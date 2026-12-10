import java.util.Scanner;

public class Latihan3 {

    double hitungRataRata(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Latihan3 nilai = new Latihan3();

        System.out.print("Masukkan nilai 1: ");
        double n1 = in.nextDouble();

        System.out.print("Masukkan nilai 2: ");
        double n2 = in.nextDouble();

        System.out.print("Masukkan nilai 3: ");
        double n3 = in.nextDouble();

        System.out.println("Rata-rata nilai = " +
                nilai.hitungRataRata(n1, n2, n3));

    }
}
