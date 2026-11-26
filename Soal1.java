
// Soal 1: Mekanisme kelas menjadi objek
class MahasiswaSoal1 {
    String nama;
    String npm;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM : " + npm);
    }
}

public class Soal1 {
    public static void main(String[] args) {

        // Membuat object
        MahasiswaSoal1 mhs = new MahasiswaSoal1();

        // Mengisi atribut
        mhs.nama = "Chelsea Wibisana Putri";
        mhs.npm = "5520125011";

        // Memanggil method
        mhs.tampilkanData();
    }
}
