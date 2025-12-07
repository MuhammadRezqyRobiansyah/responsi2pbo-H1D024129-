class Karyawan {
    // Deklarasi variabel/state dasar
    // Menggunakan protected agar bisa diakses oleh subclass
    protected String nama;
    protected double gajiPokok;

    // Constructor untuk inisialisasi nama dan gajiPokok
    Karyawan(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // Method untuk menampilkan informasi dasar karyawan
    void tampilInfo() {
        System.out. println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok);
    }
}