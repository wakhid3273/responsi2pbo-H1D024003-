class analisisMesin {
    public static void main(String[] args) {

        // Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] mesinArray = new defaultMesin[5];

        // Isi array dengan objek mesinMotor dan mesinTraktor
        mesinArray[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesinArray[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesinArray[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesinArray[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesinArray[4] = new mesinTraktorListrik("Volta FarmX", 300, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        for (int i = 0; i < mesinArray.length; i++) {
            mesinArray[i].tampilInfo();
            System.out.println("Kategori: " + mesinArray[i].kategoriMesin());
            System.out.println("Performa: " + mesinArray[i].nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof)
        for (int i = 0; i < mesinArray.length; i++) {
            if (mesinArray[i] instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) mesinArray[i]).suaraMesin();
            } else if (mesinArray[i] instanceof mesinTraktor) {
                ((mesinTraktor) mesinArray[i]).suaraMesin();
            } else if (mesinArray[i] instanceof mesinMotor) {
                ((mesinMotor) mesinArray[i]).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi
        defaultMesin mesinTerbaik = mesinArray[0];
        double performaTertinggi = mesinArray[0].nilaiPerforma();

        for (int i = 1; i < mesinArray.length; i++) {
            double performa = mesinArray[i].nilaiPerforma();
            if (performa > performaTertinggi) {
                performaTertinggi = performa;
                mesinTerbaik = mesinArray[i];
            }
        }

        System.out.println(mesinTerbaik.namaMesin + " -> " + performaTertinggi);

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi (bubble sort sederhana)
        defaultMesin[] sortedArray = new defaultMesin[mesinArray.length];
        for (int i = 0; i < mesinArray.length; i++) {
            sortedArray[i] = mesinArray[i];
        }

        // Bubble sort descending
        for (int i = 0; i < sortedArray.length - 1; i++) {
            for (int j = 0; j < sortedArray.length - i - 1; j++) {
                if (sortedArray[j].nilaiPerforma() < sortedArray[j + 1].nilaiPerforma()) {
                    defaultMesin temp = sortedArray[j];
                    sortedArray[j] = sortedArray[j + 1];
                    sortedArray[j + 1] = temp;
                }
            }
        }

        // Tampilkan top 3
        for (int i = 0; i < 3 && i < sortedArray.length; i++) {
            System.out.println((i + 1) + ". " + sortedArray[i].namaMesin + 
                   " -> " + sortedArray[i].nilaiPerforma());
        }
    }
}