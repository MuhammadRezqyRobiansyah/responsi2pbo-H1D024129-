class mesinTraktor extends defaultMesin {
    // Variabel khusus mesin traktor
    protected double kapasitasTarik;

    // Constructor
    mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        // Override info mesin traktor
        System.out. println("Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // Override performa mesin traktor: (tenagaHP x 0.9) + (kapasitasTarik x 10)
        return (tenagaHP * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        // Override kategori
        return "Mesin Traktor";
    }

    void suaraMesin() {
        // Suara mesin traktor
        System.out.println("GGGRRRR! Hidup Mesinnn!");
    }
}