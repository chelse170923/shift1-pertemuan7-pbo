// Soal 2: Menghitung keliling persegi panjang menggunakan method
import java.util.Scanner;

public class Soal2 {
    static int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int panjang = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = input.nextInt();

        int keliling = hitungKeliling(panjang, lebar);
        System.out.println("Keliling persegi panjang = " + keliling);

        input.close();
    }
}
