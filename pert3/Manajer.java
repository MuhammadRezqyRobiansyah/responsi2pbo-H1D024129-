// Gunakan keyword extends untuk mewarisi class Karyawan
class Manajer extends Karyawan {
    // Deklarasi variabel tambahan khusus Manajer
    private double tunjangan;

    // Constructor
    // Menggunakan 'super' untuk memanggil constructor parent
    Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);  // Memanggil constructor parent
        this.tunjangan = tunjangan;
    }

    // Method Override tampilInfo
    // Menampilkan info dasar, ditambah info tunjangan dan total gaji
    @Override
    void tampilInfo() {
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok +
                " | Tunjangan: Rp " + tunjangan);
        double totalPendapatan = gajiPokok + tunjangan;
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
    }
}