class ModelUmum {
    private String namaModel;
    private int jumlahDataLatih;

    // Constructor menerima nama model dan jumlah data latih
    public ModelUmum(String namaModel, int jumlahDataLatih) {
        this.namaModel = namaModel;
        this.jumlahDataLatih = jumlahDataLatih;
    }

    // Getter untuk atribut private
    public String getNamaModel() {
        return namaModel;
    }

    public int getJumlahDataLatih() {
        return jumlahDataLatih;
    }

    // Method untuk menampilkan informasi
    public void tampilkanInformasi() {
        System.out.println("Model: " + namaModel + " | Data latih: " + jumlahDataLatih);
    }

    // Method menghitung biaya (Overloading - Versi tanpa parameter)
    public int hitungBiaya() {
        return jumlahDataLatih * 2;
    }

    // Method menghitung biaya (Overloading - Versi dengan 1 parameter / epoch)
    public int hitungBiaya(int epoch) {
        return jumlahDataLatih * epoch;
    }
}