public class PaymentTest {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("   SISTEM PEMBAYARAN E-WALLET");
        System.out.println("===================================\n");

        // Skenario 1: Pembayaran BERHASIL (saldo cukup)
        System.out.println(">>> SKENARIO 1: Saldo Cukup <<<");
        EWalletPayment gopay = new EWalletPayment("Gopay", 500000, 100000);
        
        System.out.println("\n--- Data Sebelum Transaksi ---");
        gopay.tampilkanInfo();
        
        // Proses pembayaran
        gopay.processPayment();
        
        System.out.println("\n--- Data Setelah Transaksi ---");
        System.out.println("Saldo Akhir: Rp " + gopay.getBalance());
        System.out.println("Detail: " + gopay.getPaymentDetails());

        System.out.println("\n\n===================================\n");

        // Skenario 2: Pembayaran GAGAL (saldo tidak cukup)
        System.out.println(">>> SKENARIO 2: Saldo Tidak Cukup <<<");
        EWalletPayment dana = new EWalletPayment("Dana", 50000, 100000);
        
        System.out.println("\n--- Data Sebelum Transaksi ---");
        dana.tampilkanInfo();
        
        // Proses pembayaran
        dana.processPayment();
        
        System.out.println("\n--- Data Setelah Transaksi ---");
        System.out.println("Saldo Akhir: Rp " + dana.getBalance());
        System.out.println("Detail: " + dana.getPaymentDetails());

        System.out.println("\n\n===================================");
        System.out.println("   PENGUJIAN SELESAI");
        System.out.println("===================================");
    }
}