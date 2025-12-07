class mesinTraktorListrik extends mesinTraktor {
    // Variabel khusus mesin traktor listrik
    private double kapasitasBaterai;

    // Constructor
    mesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);
        this.kapasitasBaterai = baterai;
    }

    @Override
    void tampilInfo() {
        // Override info mesin traktor listrik
        System.out.println("Mesin Traktor Listrik " + namaMesin + " | Tarik: " + kapasitasTarik +
                " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // Override performa mesin traktor listrik: (tenagaHP x 1.1) + (kapasitasBaterai x 5)
        return (tenagaHP * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    String kategoriMesin() {
        // Override kategori
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        // Suara mesin traktor listrik (override dari mesinTraktor)
        System.out.println("Bzzzzz!  Mesin traktor listrik aktif!");
    }
}