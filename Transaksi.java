package QuizPBO;
import java.util.ArrayList;
import java.util.Date;

public class Transaksi {
    private String tanggal;
    private ArrayList<ItemTransaksi> daftarItem;
    private double totalHarga;

    public Transaksi(String tanggal) {
        this.tanggal = tanggal;
        this.daftarItem = new ArrayList<>();
        this.totalHarga = 0;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public void tambahItem(Produk produk, int jumlah) {
        ItemTransaksi item = new ItemTransaksi(produk, jumlah);
        daftarItem.add(item);
        hitungTotal();
    }

    public void hitungTotal() {
        totalHarga = 0;
        for (ItemTransaksi item : daftarItem) {
            totalHarga += item.getSubtotal();
        }
        this.totalHarga = totalHarga;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void tampilNota(){
        System.out.println("=== Nota Transaksi ===");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("----------------------");
        System.out.printf("%-10s %-20s %-10s %-10s\n", "Kode", "Nama Produk", "Jumlah", "Subtotal");
        for (ItemTransaksi item : daftarItem) {
            System.out.printf("%-10s %-20s %-10d %-10.2f\n", 
                item.getProduk().getKodeProduk(), 
                item.getProduk().getNamaProduk(), 
                item.getJumlah(), 
                item.getSubtotal());
        }
        System.out.println("----------------------");
        System.out.printf("Total Harga: %.2f\n", totalHarga);
        System.out.println("======================");
    }
}
