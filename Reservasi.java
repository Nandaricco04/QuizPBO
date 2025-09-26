package QuizPBO;
import java.util.ArrayList;
    
public class Reservasi {
    private String tanggal;
    private int durasi;
    private ArrayList<Mahasiswa> daftarMahasiswa;
    private Ruangan ruangan;

    public Reservasi(String tanggal, int durasi, Ruangan ruangan) {
        this.tanggal = tanggal;
        this.durasi = durasi;
        this.ruangan = ruangan;
        this.daftarMahasiswa = new ArrayList<>();
        this.ruangan.setStatus("Terpakai");
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public Ruangan getRuangan() {
        return ruangan;
    }

    public void setRuangan(Ruangan ruangan) {
        this.ruangan = ruangan;
    }

    public void tambahMahasiswa(Mahasiswa m) {
        this.daftarMahasiswa.add(m);
    }

    public void tampilReservasi() {
    System.out.println("=== Data Reservasi ===");
        System.out.println("Ruangan: " + ruangan.getKodeRuangan() + " - " + ruangan.getNamaRuangan());
        System.out.println("Kapasitas: " + ruangan.getKapasitas());
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Durasi: " + durasi + " jam");
        System.out.println("======================");
        System.out.println("Daftar Mahasiswa:");
        for (Mahasiswa m : daftarMahasiswa) {
            System.out.println("- " + m.getNim() + " | " + m.getNama());
        }
        System.out.println("======================");
    }

    public void hapusReservasi() {
        this.ruangan.setStatus("Tersedia");
        this.daftarMahasiswa.clear();
    }
}
