public class UjiGalaksi {
    public static void main(String[] args) {

        // ==========================================================
        // PEMBUATAN OBJEK
        // ==========================================================
        PesawatTempur pesawat = new PesawatTempur("Astra-Fury", 2, 8);
        KapalEksplorasi kapal = new KapalEksplorasi("Voyager X", 10, 4);

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===");
        System.out.println();

        // ==========================================================
        // PENGUJIAN PESAWAT TEMPUR
        // ==========================================================
        System.out.println("--- PESAWAT TEMPUR ---");
        
        // Aktifkan mesin pesawat
        pesawat.aktifkanMesin();
        
        // Pesawat menjelajah 10 km
        pesawat.jelajah(10);
        
        // Pesawat menjelajah 30 km
        pesawat.jelajah(30);
        
        // Pesawat menembak 3 rudal
        pesawat.tembakRudal(3);
        
        // Tampilkan status pesawat
        pesawat.tampilStatus();
        
        System.out.println();

        // ==========================================================
        // PENGUJIAN KAPAL EKSPLORASI
        // ==========================================================
        System.out.println("--- KAPAL EKSPLORASI ---");
        
        // Aktifkan mesin kapal eksplorasi
        kapal.aktifkanMesin();
        
        // Kapal menjelajah 15 km
        kapal.jelajah(15);
        
        // Kapal melakukan scanPlanet
        kapal.scanPlanet("Kepler-442b");
        
        // Tampilkan status kapal
        kapal.tampilStatus();
    }
}