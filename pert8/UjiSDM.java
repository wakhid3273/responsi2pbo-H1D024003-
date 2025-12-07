public class UjiSDM {
    public static void main(String[] args) {
        
        System.out.println("=== SISTEM MANAJEMEN SDM ===\n");
        
        // ==========================================================
        // DATA UJI COBA
        // ==========================================================
        
        // 1. BUAT OBJEK ProgrammerMagang
        ProgrammerMagang andi = new ProgrammerMagang("Andi", 50000.0, "1234");
        
        System.out.println("--- PENGUJIAN KARYAWAN: Andi ---\n");
        
        // ==========================================================
        // 2. PENGUJIAN METODE BERURUTAN
        // ==========================================================
        
        // Test: Hitung gaji untuk 160 jam kerja
        System.out.println("1. Menghitung Gaji:");
        andi.hitungGaji(160);
        
        System.out.println("\n2. Status Cuti:");
        System.out.println("Cuti: " + andi.getStatusCuti());
        
        // Test: Login dengan PIN salah
        System.out.println("\n3. Percobaan Login dengan PIN Salah:");
        andi.login("9999");
        
        // Test: Login dengan PIN benar
        System.out.println("\n4. Percobaan Login dengan PIN Benar:");
        andi.login("1234");
        
        // Test: Mendapatkan role akses
        System.out.println("\n5. Role Akses:");
        System.out.println("Role: " + andi.getRoleAkses());
        
        // Test: Perpanjang kontrak
        System.out.println("\n6. Perpanjangan Kontrak:");
        andi.perpanjangKontrak(6);
        
        // Test: Logout
        System.out.println("\n7. Logout dari Sistem:");
        andi.logout();
        
        System.out.println("\n=== PENGUJIAN SELESAI ===");
    }
}