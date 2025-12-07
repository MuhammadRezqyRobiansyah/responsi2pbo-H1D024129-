class Pengguna {
    // State (variabel/atribut)
    int umur;
    double berat;
    double tinggi;
    final double faktorAktivitas = 1.2; // konstanta, tidak bisa diubah

    // Constructor untuk inisialisasi data
    Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // Method untuk menghitung BMI
    double hitungBMI() {
        double tinggiMeter = tinggi / 100; // konversi cm ke meter
        return berat / (tinggiMeter * tinggiMeter);
    }

    // Method untuk menampilkan kategori BMI
    void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out. println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // Method untuk menghitung kebutuhan kalori harian
    double hitungKalori() {
        return berat * faktorAktivitas * 10;
    }

    // Method untuk menampilkan semua informasi
    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out. println("Tinggi: " + tinggi + " cm");
        System.out.printf("BMI: %.2f\n", hitungBMI());
        tampilKategori();
        System.out.printf("Kebutuhan Kalori: %.0f kal/hari\n", hitungKalori());
        System.out.println("====================================");
    }
}