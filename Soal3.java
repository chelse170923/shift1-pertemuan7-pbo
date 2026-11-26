// Soal 3: Trik menebak bulan dan tanggal lahir
import java.util.Scanner;

public class Soal3 {
    // Rumus: ((((bulan * 5) + 6) * 4 + 9) * 5) + tanggal - 165
    static int tebakTanggalLahir(int bulan, int tanggal) {
        return ((((bulan * 5) + 6) * 4 + 9) * 5) + tanggal - 165;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nomor bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = input.nextInt();

        if (bulan < 1 || bulan > 12 || tanggal < 1 || tanggal > 31) {
            System.out.println("Bulan atau tanggal tidak valid.");
        } else {
            int hasil = tebakTanggalLahir(bulan, tanggal);
            System.out.println("Hasil akhir = " + hasil);
        }

        input.close();
    }
}
