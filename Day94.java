
import java.util.Scanner;

public class Latihan1 {

    static void hasilUjian(String nama, int nilai) {
        System.out.println("\n===== HASIL UJIAN =====");
        System.out.println("Nama   : " + nama);
        System.out.println("Nilai  : " + nilai);

        if (nilai >= 75) {
            System.out.println("Status : Lulus");
        } else {
            System.out.println("Status : Tidak Lulus");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = in.nextLine();

        System.out.print("Masukkan nilai ujian: ");
        int nilai = in.nextInt();

        hasilUjian(nama, nilai);
    }
}
