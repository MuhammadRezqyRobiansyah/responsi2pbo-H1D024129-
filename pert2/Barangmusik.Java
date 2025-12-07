class BarangMusik {
    // Deklarasikan variabel/state yang diperlukan di sini
    String kode;
    String nama;
    double harga;
    int stok;

    // Constructor 1: Hanya Kode dan Nama (Harga 0, Stok 0)
    BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }

    // Constructor 2: Kode, Nama, dan Harga (Stok 0)
    BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }

    // Constructor 3: Data Lengkap (Kode, Nama, Harga, Stok)
    BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Method mengubah harga
    void ubahHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    // Method menambah stok (akumulasi)
    void tambahStok(int jumlah) {
        this.stok += jumlah;
    }

    // Method menampilkan info sesuai format soal
    void tampilInfo() {
        System.out.println("Alat musik " + this.nama + " | Kode: " + this.kode + " | Harga: Rp " + this.harga + " | Stok: " + this.stok + " unit");
    }
}