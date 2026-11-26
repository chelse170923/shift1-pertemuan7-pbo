// Soal 5: Method rekursif (memanggil dirinya sendiri)
public class Soal5 {
    static void hitungMundur(int angka) {
        if (angka == 0) { // kondisi berhenti (base case)
            System.out.println("Selesai!");
            return;
        }

        System.out.println(angka);
        hitungMundur(angka - 1); // pemanggilan method terhadap dirinya sendiri
    }

    public static void main(String[] args) {
        hitungMundur(5);
    }
}
