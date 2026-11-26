// Soal 6: Pewarisan (inheritance) class Civitas
class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampilkanData() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class MahasiswaCivitas extends Civitas {
    MahasiswaCivitas(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Civitas dosen = new Dosen("Bapak Andi");
        Civitas mahasiswa = new MahasiswaCivitas("Chelsea Wibisana Putri");
        Civitas staff = new Staff("Ibu Siti");

        dosen.tampilkanData();
        System.out.println();

        mahasiswa.tampilkanData();
        System.out.println();

        staff.tampilkanData();
    }
}
