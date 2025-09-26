package QuizPBO;

public class DemoReservasi {
    public static void main(String[] args) {
        Ruangan r1 = new Ruangan("RM1", "Lab. Komputer", 10, "Tersedia");
        Ruangan r2 = new Ruangan("RM2", "Ruang Kelas 1", 8, "Tersedia");

        Mahasiswa m1 = new Mahasiswa("244107066090", "Nanda");
        Mahasiswa m2 = new Mahasiswa("244107066091", "Ricco");

        Reservasi reservasi1 = new Reservasi("2024-06-15", 2, r1);
        reservasi1.tambahMahasiswa(m1);
        reservasi1.tambahMahasiswa(m2);
        reservasi1.tampilReservasi();
    }
}