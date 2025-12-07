public class EWalletPayment implements PaymentMethod {

    // Atribut yang diperlukan
    private String namaLayanan;  // nama penyedia layanan (Dana, OVO, Gopay)
    private double saldo;         // jumlah saldo
    private double nominalTransaksi; // nominal transaksi
    private double biayaTransaksi;   // biaya transaksi (opsional, untuk perhitungan)

    // Constructor untuk mengisi nilai atribut
    public EWalletPayment(String namaLayanan, double saldo, double nominalTransaksi) {
        this.namaLayanan = namaLayanan;
        this.saldo = saldo;
        this.nominalTransaksi = nominalTransaksi;
        this.biayaTransaksi = nominalTransaksi * 0.01; // 1% biaya transaksi
    }

    // Implementasi method dari interface PaymentMethod
    
    @Override
    public void processPayment() {
        double totalBayar = nominalTransaksi + biayaTransaksi;
        
        System.out.println("\n=== MEMPROSES PEMBAYARAN ===");
        System.out.println("Nominal Transaksi: Rp " + nominalTransaksi);
        System.out.println("Biaya Transaksi: Rp " + biayaTransaksi);
        System.out.println("Total Pembayaran: Rp " + totalBayar);
        
        // Pengecekan kecukupan saldo
        if (saldo >= totalBayar) {
            // Saldo cukup - kurangi saldo dan tampilkan pesan berhasil
            saldo -= totalBayar;
            System.out.println("\n[BERHASIL] Pembayaran berhasil diproses!");
            System.out.println("Sisa saldo: Rp " + saldo);
        } else {
            // Saldo tidak cukup - tampilkan pesan gagal
            System.out.println("\n[GAGAL] Saldo tidak mencukupi!");
            System.out.println("Saldo Anda: Rp " + saldo);
            System.out.println("Kekurangan: Rp " + (totalBayar - saldo));
        }
    }

    @Override
    public String getPaymentDetails() {
        return "E-Wallet: " + namaLayanan + 
               " | Nominal: Rp " + nominalTransaksi + 
               " | Biaya: Rp " + biayaTransaksi;
    }

    @Override
    public double getTransactionFee() {
        return biayaTransaksi;
    }

    @Override
    public double getBalance() {
        return saldo;
    }
    
    // Method tambahan untuk menampilkan informasi lengkap (opsional)
    public void tampilkanInfo() {
        System.out.println("=== INFORMASI E-WALLET ===");
        System.out.println("Layanan: " + namaLayanan);
        System.out.println("Saldo: Rp " + saldo);
        System.out.println("Nominal Transaksi: Rp " + nominalTransaksi);
        System.out.println("Biaya Transaksi: Rp " + biayaTransaksi);
    }
}