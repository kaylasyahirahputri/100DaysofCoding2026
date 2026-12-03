
import java.util.Scanner;

public class latihan1 {
    static void cetakBiodata() {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = in.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = in.nextInt();
        input.nextLine();

        System.out.print("Masukkan alamat: ");
        String alamat = in.nextLine();

        System.out.println("\n===== BIODATA =====");
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur + " tahun");
        System.out.println("Alamat : " + alamat);
    }

    public static void main(String[] args) {
        cetakBiodata();
    }
}
