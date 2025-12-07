public interface KaryawanKontrak {
    
    // ==========================================================
    // METHOD ABSTRAK (WAJIB DIIMPLEMENTASIKAN)
    // ==========================================================
    
    // Method untuk menghitung gaji berdasarkan jam kerja
    double hitungGaji(int jamKerja);
    
    // Method untuk perpanjang kontrak
    void perpanjangKontrak(int durasiBulan);
    
    // ==========================================================
    // DEFAULT METHOD (OPSIONAL DI-OVERRIDE)
    // ==========================================================
    
    // Default method untuk mendapatkan status cuti
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}