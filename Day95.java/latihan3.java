
import java.util.Scanner;

public class latihan3 {
    static double hitungRataRata(double tugas, double uts, double uas) {
        return (tugas + uts + uas) / 3;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = in.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        double tugas = in.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = in.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = in.nextDouble();

        double rataRata = hitungRataRata(tugas, uts, uas);

        System.out.println("\n===== HASIL NILAI MAHASISWA =====");
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Tugas : " + tugas);
        System.out.println("Nilai UTS   : " + uts);
        System.out.println("Nilai UAS   : " + uas);
        System.out.println("Rata-rata   : " + rataRata);
    }
}
