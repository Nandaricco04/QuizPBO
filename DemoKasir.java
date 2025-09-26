package QuizPBO;

public class DemoKasir {
    public static void main(String[] args) {
        Produk produk1 = new Produk("M001", "Indomie Goreng", 3000);
        Produk produk2 = new Produk("M002", "Es Teh", 5000);
        Produk produk3 = new Produk("M003", "Ayam Goreng", 12000);

        Transaksi tns = new Transaksi("2023-10-01");
        tns.tambahItem(produk1, 2);
        tns.tambahItem(produk2, 3);
        tns.tambahItem(produk3, 1);

        tns.tampilNota();
    }
}
